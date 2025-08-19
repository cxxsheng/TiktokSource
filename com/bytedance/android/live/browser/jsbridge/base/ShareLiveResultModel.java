package com.bytedance.android.live.browser.jsbridge.base;

import com.bytedance.android.live.browser.jsbridge.base.IResultModel;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes16.dex */
public final class ShareLiveResultModel implements IResultModel {

    @SerializedName("code")
    public Code LIZ;

    @SerializedName("data")
    public JsonObject LIZIZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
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

    public final Code LIZ() {
        return this.LIZ;
    }

    public final JsonObject LIZIZ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IResultModel
    public final String empty() {
        return IResultModel.DefaultImpls.empty(this);
    }

    public final void LIZJ(Code code) {
        this.LIZ = code;
    }

    public final void LIZLLL(JsonObject jsonObject) {
        this.LIZIZ = jsonObject;
    }
}
