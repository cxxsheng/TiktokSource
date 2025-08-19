package com.bytedance.android.live.browser.jsbridge.base;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes52.dex */
public final class SendInteractEffectEventParamModel implements IParamModel {

    @SerializedName("type")
    public String LIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public JsonObject LIZIZ;

    public final JsonObject getExtra() {
        return this.LIZIZ;
    }

    public final String getType() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
