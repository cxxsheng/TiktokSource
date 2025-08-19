package com.bytedance.android.live.revlink.link.domain.anchorimpl;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class AlertBizType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AlertBizType[] $VALUES;
    public static final AlertBizType BattleInvite;
    public static final AlertBizType Default;
    public static final AlertBizType KickOut;

    public static EnumEntries<AlertBizType> getEntries() {
        return $ENTRIES;
    }

    public static AlertBizType[] values() {
        return (AlertBizType[]) $VALUES.clone();
    }

    static {
        AlertBizType alertBizType = new AlertBizType("Default", 0);
        Default = alertBizType;
        AlertBizType alertBizType2 = new AlertBizType("BattleInvite", 1);
        BattleInvite = alertBizType2;
        AlertBizType alertBizType3 = new AlertBizType("KickOut", 2);
        KickOut = alertBizType3;
        AlertBizType[] alertBizTypeArr = {alertBizType, alertBizType2, alertBizType3};
        $VALUES = alertBizTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(alertBizTypeArr);
    }

    public static AlertBizType valueOf(String str) {
        return (AlertBizType) Enum.valueOf(AlertBizType.class, str);
    }

    public AlertBizType(String str, int i) {
    }
}
