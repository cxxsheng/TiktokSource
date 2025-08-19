package com.bd.im.model.group.dispatch;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class ShareLinkType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShareLinkType[] $VALUES;
    public static final ShareLinkType ShareLinkTypeGroupNumber;
    public static final ShareLinkType ShareLinkTypeRandomLink;
    public static final ShareLinkType ShareLinkTypeRandomLinkWihDesc;
    public static final ShareLinkType ShareLinkTypeUnknown;
    public final int value;

    public static EnumEntries<ShareLinkType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ShareLinkType[] values() {
        return (ShareLinkType[]) $VALUES.clone();
    }

    static {
        ShareLinkType shareLinkType = new ShareLinkType("ShareLinkTypeUnknown", 0, 0);
        ShareLinkTypeUnknown = shareLinkType;
        ShareLinkType shareLinkType2 = new ShareLinkType("ShareLinkTypeRandomLink", 1, 1);
        ShareLinkTypeRandomLink = shareLinkType2;
        ShareLinkType shareLinkType3 = new ShareLinkType("ShareLinkTypeRandomLinkWihDesc", 2, 2);
        ShareLinkTypeRandomLinkWihDesc = shareLinkType3;
        ShareLinkType shareLinkType4 = new ShareLinkType("ShareLinkTypeGroupNumber", 3, 3);
        ShareLinkTypeGroupNumber = shareLinkType4;
        ShareLinkType[] shareLinkTypeArr = {shareLinkType, shareLinkType2, shareLinkType3, shareLinkType4};
        $VALUES = shareLinkTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(shareLinkTypeArr);
    }

    public static ShareLinkType valueOf(String str) {
        return (ShareLinkType) Enum.valueOf(ShareLinkType.class, str);
    }

    public ShareLinkType(String str, int i, int i2) {
        this.value = i2;
    }
}
