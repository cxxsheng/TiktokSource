package com.bytedance.android.accessibilityLib_Core.processor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class TraverseFromType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TraverseFromType[] $VALUES;
    public static final TraverseFromType ActivityCreated_PageIn;
    public static final TraverseFromType ActivityGlobalLayoutChange;
    public static final TraverseFromType ActivityPostResumed;
    public static final TraverseFromType FragmentCreated;
    public static final TraverseFromType FragmentGlobalLayoutChange;
    public static final TraverseFromType InternalVisitViewGlobalLayoutChange;
    public static final TraverseFromType None;

    public static EnumEntries<TraverseFromType> getEntries() {
        return $ENTRIES;
    }

    public static TraverseFromType[] values() {
        return (TraverseFromType[]) $VALUES.clone();
    }

    static {
        TraverseFromType traverseFromType = new TraverseFromType("None", 0);
        None = traverseFromType;
        TraverseFromType traverseFromType2 = new TraverseFromType("InternalVisitViewGlobalLayoutChange", 1);
        InternalVisitViewGlobalLayoutChange = traverseFromType2;
        TraverseFromType traverseFromType3 = new TraverseFromType("ActivityCreated_PageIn", 2);
        ActivityCreated_PageIn = traverseFromType3;
        TraverseFromType traverseFromType4 = new TraverseFromType("ActivityPostResumed", 3);
        ActivityPostResumed = traverseFromType4;
        TraverseFromType traverseFromType5 = new TraverseFromType("FragmentCreated", 4);
        FragmentCreated = traverseFromType5;
        TraverseFromType traverseFromType6 = new TraverseFromType("FragmentGlobalLayoutChange", 5);
        FragmentGlobalLayoutChange = traverseFromType6;
        TraverseFromType traverseFromType7 = new TraverseFromType("ActivityGlobalLayoutChange", 6);
        ActivityGlobalLayoutChange = traverseFromType7;
        TraverseFromType[] traverseFromTypeArr = {traverseFromType, traverseFromType2, traverseFromType3, traverseFromType4, traverseFromType5, traverseFromType6, traverseFromType7};
        $VALUES = traverseFromTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(traverseFromTypeArr);
    }

    public static TraverseFromType valueOf(String str) {
        return (TraverseFromType) Enum.valueOf(TraverseFromType.class, str);
    }

    public TraverseFromType(String str, int i) {
    }
}
