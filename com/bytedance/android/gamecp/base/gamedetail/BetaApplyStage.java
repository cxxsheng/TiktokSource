package com.bytedance.android.gamecp.base.gamedetail;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class BetaApplyStage {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BetaApplyStage[] $VALUES;
    public static final BetaApplyStage NOT_SIGNED_UP;
    public static final BetaApplyStage SIGN_UP_FINISH;
    public static final BetaApplyStage UN_SUPPORT;

    public static EnumEntries<BetaApplyStage> getEntries() {
        return $ENTRIES;
    }

    public static BetaApplyStage[] values() {
        return (BetaApplyStage[]) $VALUES.clone();
    }

    static {
        BetaApplyStage betaApplyStage = new BetaApplyStage("NOT_SIGNED_UP", 0);
        NOT_SIGNED_UP = betaApplyStage;
        BetaApplyStage betaApplyStage2 = new BetaApplyStage("SIGN_UP_FINISH", 1);
        SIGN_UP_FINISH = betaApplyStage2;
        BetaApplyStage betaApplyStage3 = new BetaApplyStage("UN_SUPPORT", 2);
        UN_SUPPORT = betaApplyStage3;
        BetaApplyStage[] betaApplyStageArr = {betaApplyStage, betaApplyStage2, betaApplyStage3};
        $VALUES = betaApplyStageArr;
        $ENTRIES = EnumEntriesKt.enumEntries(betaApplyStageArr);
    }

    public static BetaApplyStage valueOf(String str) {
        return (BetaApplyStage) Enum.valueOf(BetaApplyStage.class, str);
    }

    public BetaApplyStage(String str, int i) {
    }
}
