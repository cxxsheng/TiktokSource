package com.bytedance.android.live.revlink.impl.mergepk.pkbase.subdatacontext;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes39.dex */
public final class PkBaseResult {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PkBaseResult[] $VALUES;
    public static final PkBaseResult EVEN;
    public static final PkBaseResult LOSE;
    public static final PkBaseResult NOT_FINISH;
    public static final PkBaseResult WIN;
    public final String type;

    public static EnumEntries<PkBaseResult> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static PkBaseResult[] values() {
        return (PkBaseResult[]) $VALUES.clone();
    }

    static {
        PkBaseResult pkBaseResult = new PkBaseResult("NOT_FINISH", 0, "not_finish");
        NOT_FINISH = pkBaseResult;
        PkBaseResult pkBaseResult2 = new PkBaseResult("WIN", 1, "win");
        WIN = pkBaseResult2;
        PkBaseResult pkBaseResult3 = new PkBaseResult("LOSE", 2, "lose");
        LOSE = pkBaseResult3;
        PkBaseResult pkBaseResult4 = new PkBaseResult("EVEN", 3, "even");
        EVEN = pkBaseResult4;
        PkBaseResult[] pkBaseResultArr = {pkBaseResult, pkBaseResult2, pkBaseResult3, pkBaseResult4};
        $VALUES = pkBaseResultArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pkBaseResultArr);
    }

    public static PkBaseResult valueOf(String str) {
        return (PkBaseResult) Enum.valueOf(PkBaseResult.class, str);
    }

    public PkBaseResult(String str, int i, String str2) {
        this.type = str2;
    }
}
