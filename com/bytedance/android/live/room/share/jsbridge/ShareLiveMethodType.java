package com.bytedance.android.live.room.share.jsbridge;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class ShareLiveMethodType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShareLiveMethodType[] $VALUES;
    public static final ShareLiveMethodType CHAT_DIALOG;
    public static final ShareLiveMethodType SHARE_DIALOG;
    public static final ShareLiveMethodType THIRD_DIALOG;
    public final int value;

    public static EnumEntries<ShareLiveMethodType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ShareLiveMethodType[] values() {
        return (ShareLiveMethodType[]) $VALUES.clone();
    }

    static {
        ShareLiveMethodType shareLiveMethodType = new ShareLiveMethodType("SHARE_DIALOG", 0, 0);
        SHARE_DIALOG = shareLiveMethodType;
        ShareLiveMethodType shareLiveMethodType2 = new ShareLiveMethodType("CHAT_DIALOG", 1, 1);
        CHAT_DIALOG = shareLiveMethodType2;
        ShareLiveMethodType shareLiveMethodType3 = new ShareLiveMethodType("THIRD_DIALOG", 2, 2);
        THIRD_DIALOG = shareLiveMethodType3;
        ShareLiveMethodType[] shareLiveMethodTypeArr = {shareLiveMethodType, shareLiveMethodType2, shareLiveMethodType3};
        $VALUES = shareLiveMethodTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(shareLiveMethodTypeArr);
    }

    public static ShareLiveMethodType valueOf(String str) {
        return (ShareLiveMethodType) Enum.valueOf(ShareLiveMethodType.class, str);
    }

    public ShareLiveMethodType(String str, int i, int i2) {
        this.value = i2;
    }
}
