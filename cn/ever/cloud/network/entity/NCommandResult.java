package cn.ever.cloud.network.entity;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class NCommandResult {

    @SerializedName("code")
    public final long code;

    @SerializedName("command_id")
    public final long commandId;

    @SerializedName("data")
    public final NCommandResultData data;

    @SerializedName("msg")
    public final String msg;

    public final long getCode() {
        return this.code;
    }

    public final long getCommandId() {
        return this.commandId;
    }

    public final NCommandResultData getData() {
        return this.data;
    }

    public final String getMsg() {
        return this.msg;
    }

    public NCommandResult(long j, long j2, String msg, NCommandResultData nCommandResultData) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.commandId = j;
        this.code = j2;
        this.msg = msg;
        this.data = nCommandResultData;
    }
}
