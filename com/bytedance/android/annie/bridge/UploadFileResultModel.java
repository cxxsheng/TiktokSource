package com.bytedance.android.annie.bridge;

import com.bytedance.android.annie.bridge.method.abs.IResultCode;
import com.bytedance.android.annie.bridge.method.abs.IResultModel;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* loaded from: classes25.dex */
public final class UploadFileResultModel implements IResultModel {

    @SerializedName("code")
    public Code LIZ;

    @SerializedName("clientCode")
    public Number LIZIZ;

    @SerializedName("httpCode")
    public Number LIZJ;

    @SerializedName("msg")
    public String LIZLLL;

    @SerializedName("header")
    public Map<String, ? extends Object> LJ;

    @SerializedName("response")
    public Map<String, Object> LJFF;

    @SerializedName("url")
    public String LJI;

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

    public final void LIZ(Number number) {
        this.LIZIZ = number;
    }

    public final void LIZIZ(Code code) {
        this.LIZ = code;
    }

    public final void LIZJ(Number number) {
        this.LIZJ = number;
    }

    public final void LIZLLL(String str) {
        this.LIZLLL = str;
    }

    public final void LJ(Map<String, Object> map) {
        this.LJFF = map;
    }

    public final void LJFF(String str) {
        this.LJI = str;
    }
}
