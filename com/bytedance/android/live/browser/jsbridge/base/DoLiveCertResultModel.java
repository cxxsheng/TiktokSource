package com.bytedance.android.live.browser.jsbridge.base;

import com.bytedance.android.live.browser.jsbridge.base.IResultModel;
import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class DoLiveCertResultModel implements IResultModel {

    @SerializedName("code")
    public Code LIZ;

    @SerializedName("msg")
    public String LIZIZ;

    @SerializedName("cert_status")
    public Integer LIZJ;

    @SerializedName("manual_status")
    public Integer LIZLLL;

    @SerializedName("age_range")
    public Integer LJ;

    @SerializedName("error_code")
    public Integer LJFF;

    @SerializedName("error_msg")
    public String LJI;

    @SerializedName("ticket")
    public String LJII;

    @SerializedName("ext_data")
    public JSONObject LJIIIIZZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes52.dex */
    public static final class Code implements IResultCode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Code[] $VALUES;
        public static final Code Failed;
        public static final Code NOT_REGISTER;
        public static final Code NO_PERMISSION;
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
            Code code3 = new Code("NO_PERMISSION", 2, -1);
            NO_PERMISSION = code3;
            Code code4 = new Code("NOT_REGISTER", 3, -2);
            NOT_REGISTER = code4;
            Code[] codeArr = {code, code2, code3, code4};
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

    @Override // com.bytedance.android.live.browser.jsbridge.base.IResultModel
    public final String empty() {
        return IResultModel.DefaultImpls.empty(this);
    }

    public final void LIZ(Integer num) {
        this.LJ = num;
    }

    public final void LIZIZ(Integer num) {
        this.LIZJ = num;
    }

    public final void LIZJ(Code code) {
        this.LIZ = code;
    }

    public final void LIZLLL(Integer num) {
        this.LJFF = num;
    }

    public final void LJ(String str) {
        this.LJI = str;
    }

    public final void LJFF(JSONObject jSONObject) {
        this.LJIIIIZZ = jSONObject;
    }

    public final void LJI(Integer num) {
        this.LIZLLL = num;
    }

    public final void LJIIIIZZ(String str) {
        this.LJII = str;
    }

    public final void LJII(String str) {
        this.LIZIZ = "";
    }
}
