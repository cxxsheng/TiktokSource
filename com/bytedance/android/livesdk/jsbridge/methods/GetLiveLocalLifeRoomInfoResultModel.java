package com.bytedance.android.livesdk.jsbridge.methods;

import X.C1420440mxT;
import com.bytedance.android.live.browser.jsbridge.base.IResultCode;
import com.bytedance.android.live.browser.jsbridge.base.IResultModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes25.dex */
public final class GetLiveLocalLifeRoomInfoResultModel implements IResultModel {

    @SerializedName("code")
    public Code LIZ;

    @SerializedName("data")
    public C1420440mxT LIZIZ;

    public enum Code implements IResultCode {
        Success(1),
        Failed(0);

        public final int value;

        @Override // com.bytedance.android.live.browser.jsbridge.base.IResultCode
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

    @Override // com.bytedance.android.live.browser.jsbridge.base.IResultModel
    public final String empty() {
        return IResultModel.DefaultImpls.empty(this);
    }

    public final void LIZ(Code code) {
        this.LIZ = code;
    }

    public final void LIZIZ(C1420440mxT c1420440mxT) {
        this.LIZIZ = c1420440mxT;
    }
}
