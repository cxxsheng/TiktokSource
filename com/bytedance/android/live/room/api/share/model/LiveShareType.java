package com.bytedance.android.live.room.api.share.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class LiveShareType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveShareType[] $VALUES;
    public static final LiveShareType REPORT_DIALOG;
    public static final LiveShareType SHARE_ACTIVITY;
    public static final LiveShareType SHARE_DIALOG;
    public static final LiveShareType SHARE_DIRECT;
    public static final LiveShareType SHARE_IM;
    public static final LiveShareType SHARE_JSB;
    public static final LiveShareType SHARE_LIVE;
    public static final LiveShareType SHARE_TEXT2FANSGROUP;
    public static final LiveShareType SHARE_THIRD;
    public static final LiveShareType SHARE_VIDEO2FANSGROUP;

    public static EnumEntries<LiveShareType> getEntries() {
        return $ENTRIES;
    }

    public static LiveShareType[] values() {
        return (LiveShareType[]) $VALUES.clone();
    }

    static {
        LiveShareType liveShareType = new LiveShareType("SHARE_IM", 0);
        SHARE_IM = liveShareType;
        LiveShareType liveShareType2 = new LiveShareType("SHARE_THIRD", 1);
        SHARE_THIRD = liveShareType2;
        LiveShareType liveShareType3 = new LiveShareType("SHARE_DIALOG", 2);
        SHARE_DIALOG = liveShareType3;
        LiveShareType liveShareType4 = new LiveShareType("SHARE_LIVE", 3);
        SHARE_LIVE = liveShareType4;
        LiveShareType liveShareType5 = new LiveShareType("SHARE_VIDEO2FANSGROUP", 4);
        SHARE_VIDEO2FANSGROUP = liveShareType5;
        LiveShareType liveShareType6 = new LiveShareType("SHARE_TEXT2FANSGROUP", 5);
        SHARE_TEXT2FANSGROUP = liveShareType6;
        LiveShareType liveShareType7 = new LiveShareType("SHARE_ACTIVITY", 6);
        SHARE_ACTIVITY = liveShareType7;
        LiveShareType liveShareType8 = new LiveShareType("SHARE_DIRECT", 7);
        SHARE_DIRECT = liveShareType8;
        LiveShareType liveShareType9 = new LiveShareType("REPORT_DIALOG", 8);
        REPORT_DIALOG = liveShareType9;
        LiveShareType liveShareType10 = new LiveShareType("SHARE_JSB", 9);
        SHARE_JSB = liveShareType10;
        LiveShareType[] liveShareTypeArr = {liveShareType, liveShareType2, liveShareType3, liveShareType4, liveShareType5, liveShareType6, liveShareType7, liveShareType8, liveShareType9, liveShareType10};
        $VALUES = liveShareTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveShareTypeArr);
    }

    public static LiveShareType valueOf(String str) {
        return (LiveShareType) Enum.valueOf(LiveShareType.class, str);
    }

    public LiveShareType(String str, int i) {
    }
}
