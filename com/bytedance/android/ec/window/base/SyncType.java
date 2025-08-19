package com.bytedance.android.ec.window.base;

import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class SyncType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SyncType[] $VALUES;

    @SerializedName("101")
    public static final SyncType HISTORY_PRODUCT;

    @SerializedName("201")
    public static final SyncType STORE_PRODUCT;
    public final String type;

    public static EnumEntries<SyncType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static SyncType[] values() {
        return (SyncType[]) $VALUES.clone();
    }

    static {
        SyncType syncType = new SyncType("HISTORY_PRODUCT", 0, "101");
        HISTORY_PRODUCT = syncType;
        SyncType syncType2 = new SyncType("STORE_PRODUCT", 1, "201");
        STORE_PRODUCT = syncType2;
        SyncType[] syncTypeArr = {syncType, syncType2};
        $VALUES = syncTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(syncTypeArr);
    }

    public static SyncType valueOf(String str) {
        return (SyncType) Enum.valueOf(SyncType.class, str);
    }

    public SyncType(String str, int i, String str2) {
        this.type = str2;
    }
}
