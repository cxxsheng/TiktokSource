package com.bytedance.android.accessibilityLib_Core.base.largertoucharea;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class LargeTouchAreaScope {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LargeTouchAreaScope[] $VALUES;
    public static final LargeTouchAreaScope ALL;
    public static final LargeTouchAreaScope Activity;
    public static final LargeTouchAreaScope Fragment;
    public static final LargeTouchAreaScope View;

    public static EnumEntries<LargeTouchAreaScope> getEntries() {
        return $ENTRIES;
    }

    public static LargeTouchAreaScope[] values() {
        return (LargeTouchAreaScope[]) $VALUES.clone();
    }

    static {
        LargeTouchAreaScope largeTouchAreaScope = new LargeTouchAreaScope("ALL", 0);
        ALL = largeTouchAreaScope;
        LargeTouchAreaScope largeTouchAreaScope2 = new LargeTouchAreaScope("Activity", 1);
        Activity = largeTouchAreaScope2;
        LargeTouchAreaScope largeTouchAreaScope3 = new LargeTouchAreaScope("Fragment", 2);
        Fragment = largeTouchAreaScope3;
        LargeTouchAreaScope largeTouchAreaScope4 = new LargeTouchAreaScope("View", 3);
        View = largeTouchAreaScope4;
        LargeTouchAreaScope[] largeTouchAreaScopeArr = {largeTouchAreaScope, largeTouchAreaScope2, largeTouchAreaScope3, largeTouchAreaScope4};
        $VALUES = largeTouchAreaScopeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(largeTouchAreaScopeArr);
    }

    public static LargeTouchAreaScope valueOf(String str) {
        return (LargeTouchAreaScope) Enum.valueOf(LargeTouchAreaScope.class, str);
    }

    public LargeTouchAreaScope(String str, int i) {
    }
}
