package com.bytedance.android.annie.bridge.method.abs;

import com.bytedance.android.annie.bridge.method.abs.IResultModel;
import com.google.gson.annotations.SerializedName;
import com.tt.miniapp.change.DdlTimeType;

/* loaded from: classes25.dex */
public final class AppInfoResultModel implements IResultModel {

    @SerializedName("container_version")
    public String LIZ;

    @SerializedName("code")
    public Code LIZIZ;

    @SerializedName("aid")
    public String LIZJ;

    @SerializedName("appName")
    public String LIZLLL;

    @SerializedName("appVersion")
    public String LJ;

    @SerializedName("device_id")
    public String LJFF;

    @SerializedName("netType")
    public String LJI;

    @SerializedName("user_id")
    public String LJII;

    @SerializedName("sec_user_id")
    public String LJIIIIZZ;

    @SerializedName("orientation")
    public String LJIIIZ;

    @SerializedName("screenHeight")
    public Number LJIIJ;

    @SerializedName("screenWidth")
    public Number LJIIJJI;

    @SerializedName("ac")
    public String LJIIL;

    @SerializedName("version_code")
    public String LJIILIIL;

    @SerializedName(DdlTimeType.versionCode)
    public String LJIILJJIL;

    @SerializedName("idfa")
    public String LJIILL;

    @SerializedName("updateVersionCode")
    public String LJIILLIIL;

    @SerializedName("webcast_sdk_version")
    public String LJIIZILJ;

    @SerializedName("start_time")
    public Number LJIJ;

    /* loaded from: classes8.dex */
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

    public final void LIZ(String str) {
        this.LIZJ = str;
    }

    public final void LIZIZ(String str) {
        this.LJ = str;
    }

    public final void LIZJ(Code code) {
        this.LIZIZ = code;
    }

    public final void LIZLLL(String str) {
        this.LIZ = str;
    }

    public final void LJ(String str) {
        this.LJI = str;
    }

    public final void LJFF(Number number) {
        this.LJIIJ = number;
    }

    public final void LJI(Number number) {
        this.LJIIJJI = number;
    }

    public final void LJII(String str) {
        this.LJIILJJIL = str;
    }

    public final void LJIIIIZZ(String str) {
        this.LJIILIIL = str;
    }

    public final void LJIIIZ(String str) {
        this.LJIIZILJ = str;
    }
}
