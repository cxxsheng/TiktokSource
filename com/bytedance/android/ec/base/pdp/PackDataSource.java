package com.bytedance.android.ec.base.pdp;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class PackDataSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PackDataSource[] $VALUES;
    public static final PackDataSource FORCE_NET;
    public static final PackDataSource STANDARD;

    public static EnumEntries<PackDataSource> getEntries() {
        return $ENTRIES;
    }

    public static PackDataSource[] values() {
        return (PackDataSource[]) $VALUES.clone();
    }

    static {
        PackDataSource packDataSource = new PackDataSource("STANDARD", 0);
        STANDARD = packDataSource;
        PackDataSource packDataSource2 = new PackDataSource("FORCE_NET", 1);
        FORCE_NET = packDataSource2;
        PackDataSource[] packDataSourceArr = {packDataSource, packDataSource2};
        $VALUES = packDataSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(packDataSourceArr);
    }

    public static PackDataSource valueOf(String str) {
        return (PackDataSource) Enum.valueOf(PackDataSource.class, str);
    }

    public PackDataSource(String str, int i) {
    }
}
