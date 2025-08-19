package com.bytedance.android.live.browser.jsbridge.base;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes52.dex */
public final class SendQuickInteractParamModel implements IParamModel {

    @SerializedName("toUserID")
    public String LIZ;

    @SerializedName("emojiID")
    public String LIZIZ;

    @SerializedName("requestPage")
    public String LIZJ;

    public final String getEmojiID() {
        return this.LIZIZ;
    }

    public final String getRequestPage() {
        return this.LIZJ;
    }

    public final String getToUserID() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
