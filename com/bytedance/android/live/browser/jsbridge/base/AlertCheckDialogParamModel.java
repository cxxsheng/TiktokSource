package com.bytedance.android.live.browser.jsbridge.base;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes49.dex */
public final class AlertCheckDialogParamModel implements IParamModel {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String LIZIZ;

    @SerializedName("confirmText")
    public String LIZJ;

    @SerializedName("cancelText")
    public String LIZLLL;

    @SerializedName("checkButtonText")
    public String LJ;

    @SerializedName("defaultCheck")
    public Boolean LJFF;

    public final Boolean LIZ() {
        return this.LJFF;
    }

    public final String getCancelText() {
        return this.LIZLLL;
    }

    public final String getCheckButtonText() {
        return this.LJ;
    }

    public final String getConfirmText() {
        return this.LIZJ;
    }

    public final String getContent() {
        return this.LIZIZ;
    }

    public final String getTitle() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
