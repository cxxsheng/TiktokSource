package com.bytedance.android.livesdk.jsbridge.methods.account;

import com.bytedance.android.annie.bridge.method.abs.IResultCode;
import com.bytedance.android.annie.bridge.method.abs.IResultModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes8.dex */
public final class LiveCanSwitchAccountResultModel implements IResultModel {

    @SerializedName("code")
    public Code LIZ;

    @SerializedName("msg")
    public String LIZIZ;

    @SerializedName("enable")
    public Boolean LIZJ;

    public enum Code implements IResultCode {
        Success(1),
        Failed(0),
        NO_PERMISSION(-1),
        NOT_REGISTER(-2);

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

    public final void LIZIZ(Boolean bool) {
        this.LIZJ = bool;
    }
}
