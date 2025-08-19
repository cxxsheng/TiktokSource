package com.bytedance.android.live.browser.jsbridge.base;

import X.C1457220nun;
import com.bytedance.android.annie.bridge.method.abs.IResultModel;
import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes25.dex */
public final class LiveAnchorContractAVRecordResultModel implements com.bytedance.android.annie.bridge.method.abs.IResultModel {

    @SerializedName("code")
    public Code LIZ;

    @SerializedName("data")
    public C1457220nun LIZIZ;

    @SerializedName("status")
    public Number LIZJ;

    @SerializedName("statusMsg")
    public String LIZLLL;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes8.dex */
    public static final class Code implements com.bytedance.android.annie.bridge.method.abs.IResultCode {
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

        @Override // com.bytedance.android.annie.bridge.method.abs.IResultCode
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

    @Override // com.bytedance.android.annie.bridge.method.abs.IResultModel
    public final String empty() {
        return IResultModel.DefaultImpls.empty(this);
    }

    public final void LIZ(Code code) {
        this.LIZ = code;
    }

    public final void LIZIZ(C1457220nun c1457220nun) {
        this.LIZIZ = c1457220nun;
    }

    public final void LIZJ(Number number) {
        this.LIZJ = number;
    }

    public final void LIZLLL(String str) {
        this.LIZLLL = str;
    }
}
