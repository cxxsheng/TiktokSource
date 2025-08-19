package com.bytedance.android.livehostapi.foundation.depend;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class SwitchAccountSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SwitchAccountSource[] $VALUES;
    public static final SwitchAccountSource SOURCE_MORE_PANEL;
    public static final SwitchAccountSource SOURCE_PERSONAL_CENTER;

    public static EnumEntries<SwitchAccountSource> getEntries() {
        return $ENTRIES;
    }

    public static SwitchAccountSource[] values() {
        return (SwitchAccountSource[]) $VALUES.clone();
    }

    static {
        SwitchAccountSource switchAccountSource = new SwitchAccountSource("SOURCE_MORE_PANEL", 0);
        SOURCE_MORE_PANEL = switchAccountSource;
        SwitchAccountSource switchAccountSource2 = new SwitchAccountSource("SOURCE_PERSONAL_CENTER", 1);
        SOURCE_PERSONAL_CENTER = switchAccountSource2;
        SwitchAccountSource[] switchAccountSourceArr = {switchAccountSource, switchAccountSource2};
        $VALUES = switchAccountSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(switchAccountSourceArr);
    }

    public static SwitchAccountSource valueOf(String str) {
        return (SwitchAccountSource) Enum.valueOf(SwitchAccountSource.class, str);
    }

    public SwitchAccountSource(String str, int i) {
    }
}
