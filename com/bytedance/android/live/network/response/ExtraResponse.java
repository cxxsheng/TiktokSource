package com.bytedance.android.live.network.response;

import com.bytedance.android.live.base.model.Extra;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes35.dex */
public abstract class ExtraResponse<DATA, EXTRA extends Extra> {
    public int LIZ;

    @SerializedName("data")
    public final DATA LIZJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final EXTRA LIZLLL;
    public final transient String logId = "";
    public String LIZIZ = "";

    public ExtraResponse(DATA data, EXTRA extra) {
        this.LIZJ = data;
        this.LIZLLL = extra;
    }
}
