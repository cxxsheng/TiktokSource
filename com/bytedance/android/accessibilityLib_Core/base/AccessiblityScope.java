package com.bytedance.android.accessibilityLib_Core.base;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class AccessiblityScope {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AccessiblityScope[] $VALUES;
    public static final AccessiblityScope Activity;
    public static final AccessiblityScope Fragment;
    public static final AccessiblityScope View;
    public static final AccessiblityScope ViewGroup;

    public static EnumEntries<AccessiblityScope> getEntries() {
        return $ENTRIES;
    }

    public static AccessiblityScope[] values() {
        return (AccessiblityScope[]) $VALUES.clone();
    }

    static {
        AccessiblityScope accessiblityScope = new AccessiblityScope("View", 0);
        View = accessiblityScope;
        AccessiblityScope accessiblityScope2 = new AccessiblityScope("ViewGroup", 1);
        ViewGroup = accessiblityScope2;
        AccessiblityScope accessiblityScope3 = new AccessiblityScope("Fragment", 2);
        Fragment = accessiblityScope3;
        AccessiblityScope accessiblityScope4 = new AccessiblityScope("Activity", 3);
        Activity = accessiblityScope4;
        AccessiblityScope[] accessiblityScopeArr = {accessiblityScope, accessiblityScope2, accessiblityScope3, accessiblityScope4};
        $VALUES = accessiblityScopeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(accessiblityScopeArr);
    }

    public static AccessiblityScope valueOf(String str) {
        return (AccessiblityScope) Enum.valueOf(AccessiblityScope.class, str);
    }

    public AccessiblityScope(String str, int i) {
    }
}
