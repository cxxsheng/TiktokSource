package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class ClearGiftSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ClearGiftSource[] $VALUES;
    public static final ClearGiftSource ChangeTab = new ClearGiftSource("ChangeTab", 0);
    public static final ClearGiftSource SelectGift = new ClearGiftSource("SelectGift", 1);
    public static final ClearGiftSource ChangeReceiver = new ClearGiftSource("ChangeReceiver", 2);
    public static final ClearGiftSource ChangeTopicPage = new ClearGiftSource("ChangeTopicPage", 3);
    public static final ClearGiftSource GroupCancel = new ClearGiftSource("GroupCancel", 4);
    public static final ClearGiftSource SearchUpdate = new ClearGiftSource("SearchUpdate", 5);
    public static final ClearGiftSource RemoveMostlyUsed = new ClearGiftSource("RemoveMostlyUsed", 6);

    public static final /* synthetic */ ClearGiftSource[] $values() {
        return new ClearGiftSource[]{ChangeTab, SelectGift, ChangeReceiver, ChangeTopicPage, GroupCancel, SearchUpdate, RemoveMostlyUsed};
    }

    public static EnumEntries<ClearGiftSource> getEntries() {
        return $ENTRIES;
    }

    public static ClearGiftSource[] values() {
        return (ClearGiftSource[]) $VALUES.clone();
    }

    static {
        ClearGiftSource[] clearGiftSourceArr$values = $values();
        $VALUES = clearGiftSourceArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(clearGiftSourceArr$values);
    }

    public static ClearGiftSource valueOf(String str) {
        return (ClearGiftSource) Enum.valueOf(ClearGiftSource.class, str);
    }

    public ClearGiftSource(String str, int i) {
    }
}
