package com.bytedance.android.live.browser.jsbridge.base;

import com.bytedance.android.live.browser.jsbridge.base.IResultModel;
import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes25.dex */
public final class UserInfoResultModel implements IResultModel {

    @SerializedName("code")
    public Code LIZ;

    @SerializedName("is_login")
    public Number LIZIZ;

    @SerializedName("user_id")
    public String LIZJ;

    @SerializedName("short_id")
    public String LIZLLL;

    @SerializedName("sec_user_id")
    public String LJ;

    @SerializedName("nickname")
    public String LJFF;

    @SerializedName("is_silent")
    public Number LJI;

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

    @Override // com.bytedance.android.live.browser.jsbridge.base.IResultModel
    public final String empty() {
        return IResultModel.DefaultImpls.empty(this);
    }

    public final void LIZ(Code code) {
        this.LIZ = code;
    }

    public final void LIZIZ(String str) {
        this.LJFF = str;
    }

    public final void LIZJ(String str) {
        this.LJ = str;
    }

    public final void LIZLLL(String str) {
        this.LIZLLL = str;
    }

    public final void LJ(String str) {
        this.LIZJ = str;
    }

    public final void LJFF(Number number) {
        this.LIZIZ = number;
    }

    public final void LJI(Number number) {
        this.LJI = number;
    }
}
