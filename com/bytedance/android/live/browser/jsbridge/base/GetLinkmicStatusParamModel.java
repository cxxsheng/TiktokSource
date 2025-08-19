package com.bytedance.android.live.browser.jsbridge.base;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes52.dex */
public final class GetLinkmicStatusParamModel implements IParamModel {

    @SerializedName("type")
    public String LIZ;

    @SerializedName("biz_id")
    public String LIZIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public JsonObject LIZJ;

    public final String getBiz_id() {
        return this.LIZIZ;
    }

    public final JsonObject getExtra() {
        return this.LIZJ;
    }

    public final String getType() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
