package com.bytedance.android.live.link.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes39.dex */
public final class RevPkResult {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RevPkResult[] $VALUES;
    public static final RevPkResult EVEN;
    public static final RevPkResult LEFT_WON;
    public static final RevPkResult RIGHT_WON;
    public static final RevPkResult UNFINISHED;

    public static EnumEntries<RevPkResult> getEntries() {
        return $ENTRIES;
    }

    public static RevPkResult[] values() {
        return (RevPkResult[]) $VALUES.clone();
    }

    static {
        RevPkResult revPkResult = new RevPkResult("UNFINISHED", 0);
        UNFINISHED = revPkResult;
        RevPkResult revPkResult2 = new RevPkResult("LEFT_WON", 1);
        LEFT_WON = revPkResult2;
        RevPkResult revPkResult3 = new RevPkResult("RIGHT_WON", 2);
        RIGHT_WON = revPkResult3;
        RevPkResult revPkResult4 = new RevPkResult("EVEN", 3);
        EVEN = revPkResult4;
        RevPkResult[] revPkResultArr = {revPkResult, revPkResult2, revPkResult3, revPkResult4};
        $VALUES = revPkResultArr;
        $ENTRIES = EnumEntriesKt.enumEntries(revPkResultArr);
    }

    public static RevPkResult valueOf(String str) {
        return (RevPkResult) Enum.valueOf(RevPkResult.class, str);
    }

    public RevPkResult(String str, int i) {
    }
}
