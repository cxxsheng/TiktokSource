package com.bytedance.android.livesdk.jsbridge.methods.subscribe;

import X.C1E6M;
import com.bytedance.android.annie.bridge.method.abs.IResultCode;
import com.bytedance.android.annie.bridge.method.abs.IResultModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes46.dex */
public final class VipRecordResultModel implements IResultModel {

    @SerializedName("code")
    public Code LIZ;

    @SerializedName("data")
    public C1E6M LIZIZ;

    @SerializedName("msg")
    public String LIZJ;

    public enum Code implements IResultCode {
        Success(1),
        Failed(0),
        NO_PERMISSION(-1),
        NOT_REGISTER(-2),
        NO_USER_PERMISSION(-1000),
        REQUESTING_PERMISSION(-1001),
        ILLEGAL_STATE(-1002),
        DURATION_TOO_SHORT(-1003),
        DURATION_TOO_LONG(-1004);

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

    public final void LIZIZ(C1E6M c1e6m) {
        this.LIZIZ = c1e6m;
    }

    public final void LIZJ(String str) {
        this.LIZJ = str;
    }
}
