package com.bytedance.android.annie.bridge.method.abs;

import com.bytedance.android.annie.bridge.method.abs.IResultModel;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes25.dex */
public final class RequestResultModel implements IResultModel {

    @SerializedName("code")
    public Code LIZ;

    @SerializedName("msg")
    public String LIZIZ;

    @SerializedName("clientCode")
    public Number LIZJ;

    @SerializedName("httpCode")
    public Number LIZLLL;

    @SerializedName("header")
    public JsonObject LJ;

    @SerializedName("response")
    public Object LJFF;

    @SerializedName("responseType")
    public String LJI;

    @SerializedName("cacheCode")
    public Number LJII;

    public enum Code implements IResultCode {
        Success(1),
        Failed(0),
        InvalidParam(-3);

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
        this.LIZJ = number;
    }

    public final void LIZIZ(Code code) {
        this.LIZ = code;
    }

    public final void LIZJ(JsonObject jsonObject) {
        this.LJ = jsonObject;
    }

    public final void LIZLLL(Number number) {
        this.LIZLLL = number;
    }

    public final void LJ(String str) {
        this.LIZIZ = str;
    }

    public final void LJFF(Object obj) {
        this.LJFF = obj;
    }

    public final void LJI(String str) {
        this.LJI = str;
    }
}
