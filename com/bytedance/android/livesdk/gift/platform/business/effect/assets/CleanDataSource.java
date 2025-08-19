package com.bytedance.android.livesdk.gift.platform.business.effect.assets;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class CleanDataSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CleanDataSource[] $VALUES;
    public static final CleanDataSource DEFAULT;
    public static final CleanDataSource LOCAL;
    public static final CleanDataSource NET;
    public final int source;

    public static EnumEntries<CleanDataSource> getEntries() {
        return $ENTRIES;
    }

    public final int getSource() {
        return this.source;
    }

    public static CleanDataSource[] values() {
        return (CleanDataSource[]) $VALUES.clone();
    }

    static {
        CleanDataSource cleanDataSource = new CleanDataSource("DEFAULT", 0, 0);
        DEFAULT = cleanDataSource;
        CleanDataSource cleanDataSource2 = new CleanDataSource("LOCAL", 1, 1);
        LOCAL = cleanDataSource2;
        CleanDataSource cleanDataSource3 = new CleanDataSource("NET", 2, 2);
        NET = cleanDataSource3;
        CleanDataSource[] cleanDataSourceArr = {cleanDataSource, cleanDataSource2, cleanDataSource3};
        $VALUES = cleanDataSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cleanDataSourceArr);
    }

    public static CleanDataSource valueOf(String str) {
        return (CleanDataSource) Enum.valueOf(CleanDataSource.class, str);
    }

    public CleanDataSource(String str, int i, int i2) {
        this.source = i2;
    }
}
