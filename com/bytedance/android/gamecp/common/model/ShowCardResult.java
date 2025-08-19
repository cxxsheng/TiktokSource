package com.bytedance.android.gamecp.common.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ShowCardResult {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShowCardResult[] $VALUES;
    public static final ShowCardResult DATA_ERROR;
    public static final ShowCardResult PAID_LIVE_RIGHT;
    public static final ShowCardResult PROP_DISABLE;
    public static final ShowCardResult SETTGING_DISABLE;
    public static final ShowCardResult SUCCESS;
    public final int code;
    public final String msg;

    public static EnumEntries<ShowCardResult> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public final String getMsg() {
        return this.msg;
    }

    public static ShowCardResult[] values() {
        return (ShowCardResult[]) $VALUES.clone();
    }

    static {
        ShowCardResult showCardResult = new ShowCardResult("SUCCESS", 0, 0, "success");
        SUCCESS = showCardResult;
        ShowCardResult showCardResult2 = new ShowCardResult("SETTGING_DISABLE", 1, -1, "setting disable");
        SETTGING_DISABLE = showCardResult2;
        ShowCardResult showCardResult3 = new ShowCardResult("PAID_LIVE_RIGHT", 2, -2, "do not has full watch right in paid live");
        PAID_LIVE_RIGHT = showCardResult3;
        ShowCardResult showCardResult4 = new ShowCardResult("PROP_DISABLE", 3, -3, "prop card disable prop");
        PROP_DISABLE = showCardResult4;
        ShowCardResult showCardResult5 = new ShowCardResult("DATA_ERROR", 4, -4, "data has error");
        DATA_ERROR = showCardResult5;
        ShowCardResult[] showCardResultArr = {showCardResult, showCardResult2, showCardResult3, showCardResult4, showCardResult5};
        $VALUES = showCardResultArr;
        $ENTRIES = EnumEntriesKt.enumEntries(showCardResultArr);
    }

    public static ShowCardResult valueOf(String str) {
        return (ShowCardResult) Enum.valueOf(ShowCardResult.class, str);
    }

    public ShowCardResult(String str, int i, int i2, String str2) {
        this.code = i2;
        this.msg = str2;
    }
}
