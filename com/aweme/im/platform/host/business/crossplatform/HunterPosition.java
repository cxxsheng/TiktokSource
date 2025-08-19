package com.aweme.im.platform.host.business.crossplatform;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class HunterPosition {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ HunterPosition[] $VALUES;
    public static final HunterPosition GROUP_CHAINS;

    public static EnumEntries<HunterPosition> getEntries() {
        return $ENTRIES;
    }

    public static HunterPosition[] values() {
        return (HunterPosition[]) $VALUES.clone();
    }

    static {
        HunterPosition hunterPosition = new HunterPosition();
        GROUP_CHAINS = hunterPosition;
        HunterPosition[] hunterPositionArr = {hunterPosition};
        $VALUES = hunterPositionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(hunterPositionArr);
    }

    public static HunterPosition valueOf(String str) {
        return (HunterPosition) Enum.valueOf(HunterPosition.class, str);
    }
}
