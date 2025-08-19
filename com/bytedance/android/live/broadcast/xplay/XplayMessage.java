package com.bytedance.android.live.broadcast.xplay;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(XplayMessageDeserializer.class)
/* loaded from: classes25.dex */
public final class XplayMessage {

    @SerializedName("action")
    public final String LIZ;

    @SerializedName("ts")
    public long LIZIZ;

    @SerializedName("body")
    public final XplayMessageBody LIZJ;

    public final String getAction() {
        return this.LIZ;
    }

    public final XplayMessageBody getBody() {
        return this.LIZJ;
    }

    public XplayMessage() {
        this("", 0L, null);
    }

    public XplayMessage(String action, long j, XplayMessageBody xplayMessageBody) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.LIZ = action;
        this.LIZIZ = j;
        this.LIZJ = xplayMessageBody;
    }
}
