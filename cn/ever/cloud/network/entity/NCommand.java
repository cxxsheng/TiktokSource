package cn.ever.cloud.network.entity;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class NCommand {

    @SerializedName(MiPushCommandMessage.KEY_COMMAND)
    public final String command;

    @SerializedName("command_id")
    public final long commandId;

    @SerializedName("created_at")
    public final long createdAt;

    @SerializedName("param")
    public final Object param;

    public final String getCommand() {
        return this.command;
    }

    public final long getCommandId() {
        return this.commandId;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final Object getParam() {
        return this.param;
    }

    public NCommand() {
        this("", 0L, 0L, null);
    }

    public NCommand(String command, long j, long j2, Object obj) {
        Intrinsics.checkNotNullParameter(command, "command");
        this.command = command;
        this.commandId = j;
        this.createdAt = j2;
        this.param = obj;
    }
}
