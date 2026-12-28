package nl.rutgerkok.blocklocker.impl.event;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.Test;

import nl.rutgerkok.blocklocker.BlockLockerPlugin;

public class TestBlockLockerCommand {

    private List<String> tabComplete(String... args) {
        BlockLockerCommand command = new BlockLockerCommand(mock(BlockLockerPlugin.class));
        return command.onTabComplete(null, null, "blocklocker", args);
    }

    @Test
    public void testCompletesReload() {
        assertEquals(Arrays.asList("reload"), tabComplete(""));
        assertEquals(Arrays.asList("reload"), tabComplete("REL"));
        assertEquals(Collections.emptyList(), tabComplete("2"));
    }

    @Test
    public void testNoCompletionsAfterFirstArgument() {
        assertEquals(Collections.emptyList(), tabComplete("reload", ""));
        assertEquals(Collections.emptyList(), tabComplete("2", "Bob", ""));
    }
}
