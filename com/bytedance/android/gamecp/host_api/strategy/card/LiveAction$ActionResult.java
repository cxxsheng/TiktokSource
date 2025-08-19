package com.bytedance.android.gamecp.host_api.strategy.card;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class LiveAction$ActionResult {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveAction$ActionResult[] $VALUES;
    public static final LiveAction$ActionResult FAILED;
    public static final LiveAction$ActionResult SUCCESS;
    public static final LiveAction$ActionResult UNDEFINED;
    public final int type;

    public static EnumEntries<LiveAction$ActionResult> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static LiveAction$ActionResult[] values() {
        return (LiveAction$ActionResult[]) $VALUES.clone();
    }

    static {
        LiveAction$ActionResult liveAction$ActionResult = new LiveAction$ActionResult("SUCCESS", 0, 1);
        SUCCESS = liveAction$ActionResult;
        LiveAction$ActionResult liveAction$ActionResult2 = new LiveAction$ActionResult("FAILED", 1, -1);
        FAILED = liveAction$ActionResult2;
        LiveAction$ActionResult liveAction$ActionResult3 = new LiveAction$ActionResult("UNDEFINED", 2, 0);
        UNDEFINED = liveAction$ActionResult3;
        LiveAction$ActionResult[] liveAction$ActionResultArr = {liveAction$ActionResult, liveAction$ActionResult2, liveAction$ActionResult3};
        $VALUES = liveAction$ActionResultArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveAction$ActionResultArr);
    }

    public static LiveAction$ActionResult valueOf(String str) {
        return (LiveAction$ActionResult) Enum.valueOf(LiveAction$ActionResult.class, str);
    }

    public LiveAction$ActionResult(String str, int i, int i2) {
        this.type = i2;
    }
}
