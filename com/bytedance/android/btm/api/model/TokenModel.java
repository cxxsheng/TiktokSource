package com.bytedance.android.btm.api.model;

/* loaded from: classes53.dex */
public final class TokenModel implements IBtmModel {
    public String sourceBtmToken;

    public final String getSourceBtmToken() {
        return this.sourceBtmToken;
    }

    public TokenModel() {
        this(null);
    }

    public final void setSourceBtmToken(String str) {
        this.sourceBtmToken = str;
    }

    public TokenModel(String str) {
        this.sourceBtmToken = str;
    }
}
