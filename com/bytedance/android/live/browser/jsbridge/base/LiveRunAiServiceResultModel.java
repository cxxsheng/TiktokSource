package com.bytedance.android.live.browser.jsbridge.base;

import com.bytedance.android.annie.bridge.method.abs.IResultModel;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes25.dex */
public final class LiveRunAiServiceResultModel implements com.bytedance.android.annie.bridge.method.abs.IResultModel {

    @SerializedName("code")
    public Code LIZ;

    @SerializedName("result")
    public JsonObject LIZIZ;

    @SerializedName(MiPushCommandMessage.KEY_RESULT_CODE)
    public Number LIZJ;

    @SerializedName("msg")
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

    public final Number LIZ() {
        return this.LIZJ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IResultModel
    public final String empty() {
        return IResultModel.DefaultImpls.empty(this);
    }

    public final void LIZIZ(Code code) {
        this.LIZ = code;
    }

    public final void LIZJ(String str) {
        this.LIZLLL = str;
    }

    public final void LIZLLL(JsonObject jsonObject) {
        this.LIZIZ = jsonObject;
    }

    public final void LJ(Number number) {
        this.LIZJ = number;
    }
}
