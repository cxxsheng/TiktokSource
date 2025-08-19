package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class EffectSwitchStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EffectSwitchStatus[] $VALUES;
    public static final EffectSwitchStatus CLOSE;
    public static final EffectSwitchStatus OPEN;

    public static EnumEntries<EffectSwitchStatus> getEntries() {
        return $ENTRIES;
    }

    public static EffectSwitchStatus[] values() {
        return (EffectSwitchStatus[]) $VALUES.clone();
    }

    static {
        EffectSwitchStatus effectSwitchStatus = new EffectSwitchStatus("OPEN", 0);
        OPEN = effectSwitchStatus;
        EffectSwitchStatus effectSwitchStatus2 = new EffectSwitchStatus("CLOSE", 1);
        CLOSE = effectSwitchStatus2;
        EffectSwitchStatus[] effectSwitchStatusArr = {effectSwitchStatus, effectSwitchStatus2};
        $VALUES = effectSwitchStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(effectSwitchStatusArr);
    }

    public static EffectSwitchStatus valueOf(String str) {
        return (EffectSwitchStatus) Enum.valueOf(EffectSwitchStatus.class, str);
    }

    public EffectSwitchStatus(String str, int i) {
    }
}
