package com.bytedance.android.live.browser.jsbridge.base;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes8.dex */
public final class UpdateLinkmicStatusParamModel implements IParamModel {

    @SerializedName("type")
    public String LIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public JsonObject LIZIZ;

    @SerializedName("biz_id")
    public String LIZJ;

    public final String getBiz_id() {
        return this.LIZJ;
    }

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
