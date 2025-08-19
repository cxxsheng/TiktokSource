package com.bytedance.android.livesdk.chatroom.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class AnchorTagType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AnchorTagType[] $VALUES;
    public static final AnchorTagType FollowAnchor;
    public static final AnchorTagType FollowGuest;
    public static final AnchorTagType Last7DayLinked;
    public static final AnchorTagType Last7DayWatched;
    public static final AnchorTagType MutualIsWatching;
    public static final AnchorTagType MutualWatched;
    public static final AnchorTagType MutualWithAnchor;
    public static final AnchorTagType MutualWithGuest;
    public static final AnchorTagType RedPackage;
    public static final AnchorTagType SameCityWithAnchor;
    public static final AnchorTagType Unknown;
    public final int value;

    public static EnumEntries<AnchorTagType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AnchorTagType[] values() {
        return (AnchorTagType[]) $VALUES.clone();
    }

    static {
        AnchorTagType anchorTagType = new AnchorTagType("Unknown", 0, 0);
        Unknown = anchorTagType;
        AnchorTagType anchorTagType2 = new AnchorTagType("RedPackage", 1, 1);
        RedPackage = anchorTagType2;
        AnchorTagType anchorTagType3 = new AnchorTagType("MutualWithAnchor", 2, 2);
        MutualWithAnchor = anchorTagType3;
        AnchorTagType anchorTagType4 = new AnchorTagType("FollowAnchor", 3, 3);
        FollowAnchor = anchorTagType4;
        AnchorTagType anchorTagType5 = new AnchorTagType("MutualWithGuest", 4, 4);
        MutualWithGuest = anchorTagType5;
        AnchorTagType anchorTagType6 = new AnchorTagType("FollowGuest", 5, 5);
        FollowGuest = anchorTagType6;
        AnchorTagType anchorTagType7 = new AnchorTagType("MutualIsWatching", 6, 6);
        MutualIsWatching = anchorTagType7;
        AnchorTagType anchorTagType8 = new AnchorTagType("MutualWatched", 7, 7);
        MutualWatched = anchorTagType8;
        AnchorTagType anchorTagType9 = new AnchorTagType("SameCityWithAnchor", 8, 8);
        SameCityWithAnchor = anchorTagType9;
        AnchorTagType anchorTagType10 = new AnchorTagType("Last7DayLinked", 9, 9);
        Last7DayLinked = anchorTagType10;
        AnchorTagType anchorTagType11 = new AnchorTagType("Last7DayWatched", 10, 10);
        Last7DayWatched = anchorTagType11;
        AnchorTagType[] anchorTagTypeArr = {anchorTagType, anchorTagType2, anchorTagType3, anchorTagType4, anchorTagType5, anchorTagType6, anchorTagType7, anchorTagType8, anchorTagType9, anchorTagType10, anchorTagType11};
        $VALUES = anchorTagTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(anchorTagTypeArr);
    }

    public static AnchorTagType valueOf(String str) {
        return (AnchorTagType) Enum.valueOf(AnchorTagType.class, str);
    }

    public AnchorTagType(String str, int i, int i2) {
        this.value = i2;
    }
}
