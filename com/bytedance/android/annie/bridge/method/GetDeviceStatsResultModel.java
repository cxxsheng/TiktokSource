package com.bytedance.android.annie.bridge.method;

import X.C1439950nSw;
import com.bytedance.android.annie.bridge.method.abs.IResultCode;
import com.bytedance.android.annie.bridge.method.abs.IResultModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes25.dex */
public final class GetDeviceStatsResultModel implements IResultModel {

    @SerializedName("code")
    public Code LIZ;

    @SerializedName("data")
    public C1439950nSw LIZIZ;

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

    public final C1439950nSw LIZ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IResultModel
    public final String empty() {
        return IResultModel.DefaultImpls.empty(this);
    }

    public final void LIZIZ(Code code) {
        this.LIZ = code;
    }

    public final void LIZJ(C1439950nSw c1439950nSw) {
        this.LIZIZ = c1439950nSw;
    }
}
