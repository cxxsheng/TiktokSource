package com.bytedance.android.live.browser.jsbridge.base;

import com.bytedance.android.annie.bridge.method.abs.IResultModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes40.dex */
public final class StartSpeechRecognitionResultModel implements com.bytedance.android.annie.bridge.method.abs.IResultModel {

    @SerializedName("code")
    public Code LIZ;

    @SerializedName("msg")
    public String LIZIZ;

    public enum Code implements com.bytedance.android.annie.bridge.method.abs.IResultCode {
        Success(1),
        Failed(0),
        UnauthorizedInvocation(-1),
        UnregisteredMethod(-2),
        UnauthorizedAccess(-6),
        InvalidParameter(-3),
        NetworkUnreachable(-1001);

        public final int value;

        @Override // com.bytedance.android.annie.bridge.method.abs.IResultCode
        public int getCode() {
            return this.value;
        }

        public final int getValue() {
            return this.value;
        }

        Code(int i) {
            this.value = i;
        }
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IResultModel
    public final String empty() {
        return IResultModel.DefaultImpls.empty(this);
    }

    public final void LIZ(Code code) {
        this.LIZ = code;
    }

    public final void LIZIZ(String str) {
        this.LIZIZ = str;
    }
}
