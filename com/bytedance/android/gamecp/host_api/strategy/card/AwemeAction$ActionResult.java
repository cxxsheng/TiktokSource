package com.bytedance.android.gamecp.host_api.strategy.card;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class AwemeAction$ActionResult {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AwemeAction$ActionResult[] $VALUES;
    public static final AwemeAction$ActionResult FAILED;
    public static final AwemeAction$ActionResult SUCCESS;
    public static final AwemeAction$ActionResult UNDEFINED;
    public final int type;

    public static EnumEntries<AwemeAction$ActionResult> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static AwemeAction$ActionResult[] values() {
        return (AwemeAction$ActionResult[]) $VALUES.clone();
    }

    static {
        AwemeAction$ActionResult awemeAction$ActionResult = new AwemeAction$ActionResult("SUCCESS", 0, 1);
        SUCCESS = awemeAction$ActionResult;
        AwemeAction$ActionResult awemeAction$ActionResult2 = new AwemeAction$ActionResult("FAILED", 1, -1);
        FAILED = awemeAction$ActionResult2;
        AwemeAction$ActionResult awemeAction$ActionResult3 = new AwemeAction$ActionResult("UNDEFINED", 2, 0);
        UNDEFINED = awemeAction$ActionResult3;
        AwemeAction$ActionResult[] awemeAction$ActionResultArr = {awemeAction$ActionResult, awemeAction$ActionResult2, awemeAction$ActionResult3};
        $VALUES = awemeAction$ActionResultArr;
        $ENTRIES = EnumEntriesKt.enumEntries(awemeAction$ActionResultArr);
    }

    public static AwemeAction$ActionResult valueOf(String str) {
        return (AwemeAction$ActionResult) Enum.valueOf(AwemeAction$ActionResult.class, str);
    }

    public AwemeAction$ActionResult(String str, int i, int i2) {
        this.type = i2;
    }
}
