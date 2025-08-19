package com.bytedance.android.annie.bridge.method.abs;

import X.C1487850oiC;
import com.bytedance.android.annie.bridge.method.abs.IResultModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes25.dex */
public final class GetUserInfoResultModel implements IResultModel {

    @SerializedName("code")
    public Code LIZ;

    @SerializedName("isLogin")
    public Boolean LIZIZ;

    @SerializedName("userInfo")
    public C1487850oiC LIZJ;

    @SerializedName("msg")
    public String LIZLLL;

    public enum Code implements IResultCode {
        Success(1),
        Failed(0);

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
        this.LIZIZ = bool;
    }

    public final void LIZLLL(C1487850oiC c1487850oiC) {
        this.LIZJ = c1487850oiC;
    }

    public final void LIZJ(String str) {
        this.LIZLLL = "Call Success !";
    }
}
