package com.bytedance.android.annie.bridge;

import com.bytedance.android.annie.bridge.method.abs.IResultCode;
import com.bytedance.android.annie.bridge.method.abs.IResultModel;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

/* loaded from: classes25.dex */
public final class ChooseAndUploadResultModel implements IResultModel {

    @SerializedName("code")
    public Code LIZ;

    @SerializedName("clientCode")
    public Integer LIZIZ;

    @SerializedName("httpCode")
    public Integer LIZJ;

    @SerializedName("msg")
    public String LIZLLL;

    @SerializedName("header")
    public Map<String, ? extends Object> LJ;

    @SerializedName("response")
    public Map<String, Object> LJFF;

    @SerializedName("tempFiles")
    public List<Object> LJI;

    public enum Code implements IResultCode {
        Success(1),
        Failed(0),
        InvalidParam(-3),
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
        this.LIZLLL = str;
    }
}
