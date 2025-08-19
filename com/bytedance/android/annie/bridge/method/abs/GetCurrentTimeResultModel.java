package com.bytedance.android.annie.bridge.method.abs;

import X.C646140PFx;
import com.bytedance.android.annie.bridge.method.abs.IResultModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes8.dex */
public final class GetCurrentTimeResultModel implements IResultModel {

    @SerializedName("code")
    public Code LIZ;

    @SerializedName("data")
    public C646140PFx LIZIZ;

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

    public final void LIZIZ(C646140PFx c646140PFx) {
        this.LIZIZ = c646140PFx;
    }
}
