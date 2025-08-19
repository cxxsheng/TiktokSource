package com.bytedance.android.live.profile.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class CompareOperation {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CompareOperation[] $VALUES;
    public static final CompareOperation Create;
    public static final CompareOperation Nothing;
    public static final CompareOperation Remove;
    public static final CompareOperation Update;
    public final String desc;

    public static EnumEntries<CompareOperation> getEntries() {
        return $ENTRIES;
    }

    public final String getDesc() {
        return this.desc;
    }

    public static CompareOperation[] values() {
        return (CompareOperation[]) $VALUES.clone();
    }

    static {
        CompareOperation compareOperation = new CompareOperation("Nothing", 0, "Nothing");
        Nothing = compareOperation;
        CompareOperation compareOperation2 = new CompareOperation("Create", 1, "Create");
        Create = compareOperation2;
        CompareOperation compareOperation3 = new CompareOperation("Update", 2, "Update");
        Update = compareOperation3;
        CompareOperation compareOperation4 = new CompareOperation("Remove", 3, "Remove");
        Remove = compareOperation4;
        CompareOperation[] compareOperationArr = {compareOperation, compareOperation2, compareOperation3, compareOperation4};
        $VALUES = compareOperationArr;
        $ENTRIES = EnumEntriesKt.enumEntries(compareOperationArr);
    }

    public static CompareOperation valueOf(String str) {
        return (CompareOperation) Enum.valueOf(CompareOperation.class, str);
    }

    public CompareOperation(String str, int i, String str2) {
        this.desc = str2;
    }
}
