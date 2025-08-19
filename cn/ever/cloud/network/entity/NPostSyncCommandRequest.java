package cn.ever.cloud.network.entity;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class NPostSyncCommandRequest {
    public static final Companion Companion = new Companion();

    @SerializedName("commands")
    public final List<NCommand> commands;

    public static final class Companion {
    }

    public final List<NCommand> getCommands() {
        return this.commands;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NPostSyncCommandRequest(List<? extends NCommand> commands) {
        Intrinsics.checkNotNullParameter(commands, "commands");
        this.commands = commands;
    }
}
