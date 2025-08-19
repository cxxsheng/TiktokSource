package cn.ever.cloud.utils.monitor;

import java.util.Arrays;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public abstract class ModuleConfig {
    public final HashMap<String, EventEntry> entry;
    public final boolean isForSdk;
    public final String name;

    public static final class EventEntry {
        public final String[] args;
        public final String name;

        public final String[] getArgs() {
            return this.args;
        }

        public final String getName() {
            return this.name;
        }

        public EventEntry(String name, String... args) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(args, "args");
            this.name = name;
            this.args = args;
        }
    }

    public final HashMap<String, EventEntry> getEntry() {
        return this.entry;
    }

    public final String getName() {
        return this.name;
    }

    public final boolean isForSdk() {
        return this.isForSdk;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ModuleConfig(String name) {
        this(name, false);
        Intrinsics.checkNotNullParameter(name, "name");
    }

    public ModuleConfig(String name, boolean z) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.isForSdk = z;
        this.entry = new HashMap<>();
    }

    public void register(String eventName, String... args) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(args, "args");
        this.entry.put(eventName, new EventEntry(this.name, (String[]) Arrays.copyOf(args, args.length)));
    }
}
