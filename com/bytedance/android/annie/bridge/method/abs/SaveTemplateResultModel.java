package com.bytedance.android.annie.bridge.method.abs;

import X.C1E6J;
import com.bytedance.android.annie.bridge.method.abs.IResultModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes46.dex */
public final class SaveTemplateResultModel implements IResultModel {

    @SerializedName("code")
    public Code LIZ;

    @SerializedName("data")
    public C1E6J LIZIZ;

    @SerializedName("msg")
    public String LIZJ;

    public enum Code implements IResultCode {
        Success(1),
        Failed(0),
        NO_PERMISSION(-1),
        NOT_REGISTER(-2),
        InvalidParam(-3),
        Timeout(-8);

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

    public final void LIZIZ(C1E6J c1e6j) {
        this.LIZIZ = c1e6j;
    }

    public final void LIZJ(String str) {
        this.LIZJ = str;
    }
}
