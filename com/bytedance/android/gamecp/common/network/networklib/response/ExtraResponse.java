package com.bytedance.android.gamecp.common.network.networklib.response;

import com.bytedance.android.gamecp.host_api.model.network.Extra;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes35.dex */
public abstract class ExtraResponse<DATA, EXTRA extends Extra> {

    @SerializedName("data")
    public final DATA LIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final EXTRA LIZIZ;
    public final transient String logId = "";

    public ExtraResponse(DATA data, EXTRA extra) {
        this.LIZ = data;
        this.LIZIZ = extra;
    }
}
