package com.bytedance.android.live.broadcast.xplay;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class XplayMessageBody {

    @SerializedName("type")
    public final String LIZ;

    @SerializedName("data")
    public final BaseMessageData LIZIZ;

    public final BaseMessageData getData() {
        return this.LIZIZ;
    }

    public final String getType() {
        return this.LIZ;
    }

    public XplayMessageBody() {
        this("", null);
    }

    public XplayMessageBody(String type, BaseMessageData baseMessageData) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = baseMessageData;
    }
}
