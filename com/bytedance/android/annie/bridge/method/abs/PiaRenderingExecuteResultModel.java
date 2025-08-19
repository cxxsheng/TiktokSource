package com.bytedance.android.annie.bridge.method.abs;

import X.C1420930myG;
import com.bytedance.android.annie.bridge.method.abs.IResultModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes25.dex */
public final class PiaRenderingExecuteResultModel implements IResultModel {

    @SerializedName("code")
    public Code LIZ;

    @SerializedName("data")
    public C1420930myG LIZIZ;

    @SerializedName("msg")
    public String LIZJ;

    public enum Code implements IResultCode {
        Success(1),
        Failed(0),
        NOPERMISSION(-1),
        NOTREGISTER(-2);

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

    public final void LIZ(C1420930myG c1420930myG) {
        this.LIZIZ = c1420930myG;
    }
}
