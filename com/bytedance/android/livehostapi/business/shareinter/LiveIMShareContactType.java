package com.bytedance.android.livehostapi.business.shareinter;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class LiveIMShareContactType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveIMShareContactType[] $VALUES;
    public static final LiveIMShareContactType CONTACT;
    public static final LiveIMShareContactType MORE;
    public static final LiveIMShareContactType RECENT;
    public static final LiveIMShareContactType WECHAT;
    public final String key;

    public static EnumEntries<LiveIMShareContactType> getEntries() {
        return $ENTRIES;
    }

    public final String getKey() {
        return this.key;
    }

    public static LiveIMShareContactType[] values() {
        return (LiveIMShareContactType[]) $VALUES.clone();
    }

    static {
        LiveIMShareContactType liveIMShareContactType = new LiveIMShareContactType("RECENT", 0, "im_recent_friend");
        RECENT = liveIMShareContactType;
        LiveIMShareContactType liveIMShareContactType2 = new LiveIMShareContactType("WECHAT", 1, "add_wechat_friends");
        WECHAT = liveIMShareContactType2;
        LiveIMShareContactType liveIMShareContactType3 = new LiveIMShareContactType("MORE", 2, "more_contact");
        MORE = liveIMShareContactType3;
        LiveIMShareContactType liveIMShareContactType4 = new LiveIMShareContactType("CONTACT", 3, "im_friend");
        CONTACT = liveIMShareContactType4;
        LiveIMShareContactType[] liveIMShareContactTypeArr = {liveIMShareContactType, liveIMShareContactType2, liveIMShareContactType3, liveIMShareContactType4};
        $VALUES = liveIMShareContactTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveIMShareContactTypeArr);
    }

    public static LiveIMShareContactType valueOf(String str) {
        return (LiveIMShareContactType) Enum.valueOf(LiveIMShareContactType.class, str);
    }

    public LiveIMShareContactType(String str, int i, String str2) {
        this.key = str2;
    }
}
