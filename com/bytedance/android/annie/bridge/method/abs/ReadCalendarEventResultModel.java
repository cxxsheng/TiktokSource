package com.bytedance.android.annie.bridge.method.abs;

import com.bytedance.android.annie.bridge.method.abs.IResultModel;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes40.dex */
public final class ReadCalendarEventResultModel implements IResultModel {

    @SerializedName("code")
    public Code LIZ;

    @SerializedName("startDate")
    public Number LIZIZ;

    @SerializedName("endDate")
    public Number LIZJ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZLLL;

    @SerializedName("notes")
    public String LJ;

    @SerializedName("url")
    public String LJFF;

    @SerializedName("location")
    public String LJI;

    @SerializedName("alarmOffset")
    public Number LJII;

    @SerializedName("allDay")
    public Boolean LJIIIIZZ;

    @SerializedName("repeatFrequency")
    public String LJIIIZ;

    @SerializedName("repeatInterval")
    public Number LJIIJ;

    @SerializedName("repeatCount")
    public Number LJIIJJI;

    @SerializedName("msg")
    public String LJIIL;

    public enum Code implements IResultCode {
        Success(1),
        Failed(0),
        NoPermission(2),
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
        this.LJII = number;
    }

    public final void LIZIZ(Code code) {
        this.LIZ = code;
    }

    public final void LIZJ(Number number) {
        this.LIZJ = number;
    }

    public final void LIZLLL(String str) {
        this.LJI = str;
    }

    public final void LJ(String str) {
        this.LJIIL = str;
    }

    public final void LJFF(String str) {
        this.LJ = str;
    }

    public final void LJI(Number number) {
        this.LIZIZ = number;
    }

    public final void LJII(String str) {
        this.LIZLLL = str;
    }

    public final void LJIIIIZZ(String str) {
        this.LJFF = str;
    }
}
