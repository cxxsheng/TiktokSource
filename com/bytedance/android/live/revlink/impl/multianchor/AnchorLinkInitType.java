package com.bytedance.android.live.revlink.impl.multianchor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class AnchorLinkInitType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AnchorLinkInitType[] $VALUES;
    public static final AnchorLinkInitType LINK_SWITCH_CHANNEL;
    public static final AnchorLinkInitType NONE;
    public static final AnchorLinkInitType PERMIT_AGREE_MSG;
    public static final AnchorLinkInitType PK_SWITCH_LINK;
    public static final AnchorLinkInitType REPLY_AGREE_API;
    public static final AnchorLinkInitType REPLY_AGREE_MSG;

    public static EnumEntries<AnchorLinkInitType> getEntries() {
        return $ENTRIES;
    }

    public static AnchorLinkInitType[] values() {
        return (AnchorLinkInitType[]) $VALUES.clone();
    }

    static {
        AnchorLinkInitType anchorLinkInitType = new AnchorLinkInitType("NONE", 0);
        NONE = anchorLinkInitType;
        AnchorLinkInitType anchorLinkInitType2 = new AnchorLinkInitType("PK_SWITCH_LINK", 1);
        PK_SWITCH_LINK = anchorLinkInitType2;
        AnchorLinkInitType anchorLinkInitType3 = new AnchorLinkInitType("LINK_SWITCH_CHANNEL", 2);
        LINK_SWITCH_CHANNEL = anchorLinkInitType3;
        AnchorLinkInitType anchorLinkInitType4 = new AnchorLinkInitType("REPLY_AGREE_API", 3);
        REPLY_AGREE_API = anchorLinkInitType4;
        AnchorLinkInitType anchorLinkInitType5 = new AnchorLinkInitType("REPLY_AGREE_MSG", 4);
        REPLY_AGREE_MSG = anchorLinkInitType5;
        AnchorLinkInitType anchorLinkInitType6 = new AnchorLinkInitType("PERMIT_AGREE_MSG", 5);
        PERMIT_AGREE_MSG = anchorLinkInitType6;
        AnchorLinkInitType[] anchorLinkInitTypeArr = {anchorLinkInitType, anchorLinkInitType2, anchorLinkInitType3, anchorLinkInitType4, anchorLinkInitType5, anchorLinkInitType6};
        $VALUES = anchorLinkInitTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(anchorLinkInitTypeArr);
    }

    public static AnchorLinkInitType valueOf(String str) {
        return (AnchorLinkInitType) Enum.valueOf(AnchorLinkInitType.class, str);
    }

    public AnchorLinkInitType(String str, int i) {
    }
}
