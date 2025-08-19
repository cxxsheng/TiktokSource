package com.bytedance.android.live.broadcast.xplay.cohost;

import com.bytedance.android.live.broadcast.xplay.BaseMessageData;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class CoHostChangeScreenMessage extends BaseMessageData {

    @SerializedName("to")
    public String LIZ = "0";

    public final String getToScreenTye() {
        return this.LIZ;
    }

    public final void setToScreenTye(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZ = str;
    }
}
