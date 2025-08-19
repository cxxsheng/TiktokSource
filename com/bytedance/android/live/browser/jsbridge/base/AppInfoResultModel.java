package com.bytedance.android.live.browser.jsbridge.base;

import com.bytedance.android.live.browser.jsbridge.base.IResultModel;
import com.google.gson.annotations.SerializedName;
import com.tt.miniapp.change.DdlTimeType;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes25.dex */
public final class AppInfoResultModel implements IResultModel {

    @SerializedName("code")
    public Code LIZ;

    @SerializedName("aid")
    public String LIZIZ;

    @SerializedName("appName")
    public String LIZJ;

    @SerializedName("appVersion")
    public String LIZLLL;

    @SerializedName("device_id")
    public String LJ;

    @SerializedName("netType")
    public String LJFF;

    @SerializedName("user_id")
    public String LJI;

    @SerializedName("sec_user_id")
    public String LJII;

    @SerializedName("orientation")
    public String LJIIIIZZ;

    @SerializedName("screenHeight")
    public Number LJIIIZ;

    @SerializedName("screenWidth")
    public Number LJIIJ;

    @SerializedName("ac")
    public String LJIIJJI;

    @SerializedName("version_code")
    public String LJIIL;

    @SerializedName(DdlTimeType.versionCode)
    public String LJIILIIL;

    @SerializedName("idfa")
    public String LJIILJJIL;

    @SerializedName("updateVersionCode")
    public String LJIILL;

    @SerializedName("webcast_sdk_version")
    public String LJIILLIIL;

    @SerializedName("start_time")
    public Number LJIIZILJ;

    @SerializedName("open_id")
    public String LJIJ = "";

    @SerializedName("device_platform")
    public String LJIJI = "";

    @SerializedName("os_version")
    public String LJIJJ = "";

    @SerializedName("device_type")
    public String LJIJJLI = "";

    @SerializedName("device_brand")
    public String LJIL = "";

    @SerializedName("SDKVersion")
    public String LJJ = "";

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes52.dex */
    public static final class Code implements IResultCode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Code[] $VALUES;
        public static final Code Failed;
        public static final Code Success;
        public final int value;

        public static EnumEntries<Code> getEntries() {
            return $ENTRIES;
        }

        @Override // com.bytedance.android.live.browser.jsbridge.base.IResultCode
        public int getCode() {
            return this.value;
        }

        public final int getValue() {
            return this.value;
        }

        public static Code[] values() {
            return (Code[]) $VALUES.clone();
        }

        static {
            Code code = new Code("Success", 0, 1);
            Success = code;
            Code code2 = new Code("Failed", 1, 0);
            Failed = code2;
            Code[] codeArr = {code, code2};
            $VALUES = codeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(codeArr);
        }

        public static Code valueOf(String str) {
            return (Code) Enum.valueOf(Code.class, str);
        }

        public Code(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public final String LIZ() {
        return this.LJIIIIZZ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IResultModel
    public final String empty() {
        return IResultModel.DefaultImpls.empty(this);
    }

    public final void LIZIZ(String str) {
        this.LIZIZ = str;
    }

    public final void LIZJ(String str) {
        this.LIZJ = str;
    }

    public final void LIZLLL(String str) {
        this.LIZLLL = str;
    }

    public final void LJ(Code code) {
        this.LIZ = code;
    }

    public final void LJFF(String str) {
        this.LJ = str;
    }

    public final void LJI(String str) {
        this.LJFF = str;
    }

    public final void LJII(String str) {
        this.LJIIIIZZ = str;
    }

    public final void LJIIIIZZ(Number number) {
        this.LJIIIZ = number;
    }

    public final void LJIIIZ(Number number) {
        this.LJIIJ = number;
    }

    public final void LJIIJ(String str) {
        this.LJII = str;
    }

    public final void LJIIJJI(Number number) {
        this.LJIIZILJ = number;
    }

    public final void LJIIL(String str) {
        this.LJIILL = str;
    }

    public final void LJIILIIL(String str) {
        this.LJI = str;
    }

    public final void LJIILJJIL(String str) {
        this.LJIILIIL = str;
    }

    public final void LJIILL(String str) {
        this.LJIIL = str;
    }

    public final void LJIILLIIL(String str) {
        this.LJIILLIIL = str;
    }
}
