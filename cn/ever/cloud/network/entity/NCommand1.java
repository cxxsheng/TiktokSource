package cn.ever.cloud.network.entity;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class NCommand1<P> {

    @SerializedName(MiPushCommandMessage.KEY_COMMAND)
    public final String command;

    @SerializedName("command_id")
    public final long commandId;

    @SerializedName("created_at")
    public final long createdAt;

    @SerializedName("param")
    public final P param;

    public final String getCommand() {
        return this.command;
    }

    public final long getCommandId() {
        return this.commandId;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final P getParam() {
        return this.param;
    }

    public NCommand1() {
        this("", 0L, 0L, null);
    }

    public NCommand1(String command, long j, long j2, P p) {
        Intrinsics.checkNotNullParameter(command, "command");
        this.command = command;
        this.commandId = j;
        this.createdAt = j2;
        this.param = p;
    }
}
