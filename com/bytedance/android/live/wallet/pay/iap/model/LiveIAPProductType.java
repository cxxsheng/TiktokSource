package com.bytedance.android.live.wallet.pay.iap.model;

import com.coremedia.iso.boxes.SubSampleInformationBox;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class LiveIAPProductType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveIAPProductType[] $VALUES;
    public static final LiveIAPProductType INAPP;
    public static final LiveIAPProductType SUBS;
    public final String value;

    public static EnumEntries<LiveIAPProductType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static LiveIAPProductType[] values() {
        return (LiveIAPProductType[]) $VALUES.clone();
    }

    static {
        LiveIAPProductType liveIAPProductType = new LiveIAPProductType("INAPP", 0, "inapp");
        INAPP = liveIAPProductType;
        LiveIAPProductType liveIAPProductType2 = new LiveIAPProductType("SUBS", 1, SubSampleInformationBox.TYPE);
        SUBS = liveIAPProductType2;
        LiveIAPProductType[] liveIAPProductTypeArr = {liveIAPProductType, liveIAPProductType2};
        $VALUES = liveIAPProductTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveIAPProductTypeArr);
    }

    public static LiveIAPProductType valueOf(String str) {
        return (LiveIAPProductType) Enum.valueOf(LiveIAPProductType.class, str);
    }

    public LiveIAPProductType(String str, int i, String str2) {
        this.value = str2;
    }
}
