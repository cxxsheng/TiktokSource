package com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class DirectCardDeleteSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DirectCardDeleteSource[] $VALUES;
    public static final DirectCardDeleteSource REFRESH_ALL;
    public static final DirectCardDeleteSource REFRESH_REAR;
    public static final DirectCardDeleteSource SILENT;
    public final int value;

    public static EnumEntries<DirectCardDeleteSource> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static DirectCardDeleteSource[] values() {
        return (DirectCardDeleteSource[]) $VALUES.clone();
    }

    static {
        DirectCardDeleteSource directCardDeleteSource = new DirectCardDeleteSource("SILENT", 0, 1);
        SILENT = directCardDeleteSource;
        DirectCardDeleteSource directCardDeleteSource2 = new DirectCardDeleteSource("REFRESH_REAR", 1, 2);
        REFRESH_REAR = directCardDeleteSource2;
        DirectCardDeleteSource directCardDeleteSource3 = new DirectCardDeleteSource("REFRESH_ALL", 2, 3);
        REFRESH_ALL = directCardDeleteSource3;
        DirectCardDeleteSource[] directCardDeleteSourceArr = {directCardDeleteSource, directCardDeleteSource2, directCardDeleteSource3};
        $VALUES = directCardDeleteSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(directCardDeleteSourceArr);
    }

    public static DirectCardDeleteSource valueOf(String str) {
        return (DirectCardDeleteSource) Enum.valueOf(DirectCardDeleteSource.class, str);
    }

    public DirectCardDeleteSource(String str, int i, int i2) {
        this.value = i2;
    }
}
