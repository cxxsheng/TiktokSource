package com.bytedance.android.livesdk.chatroom.vs_inject_api.model.share;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class VsLiveShareType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VsLiveShareType[] $VALUES;
    public static final VsLiveShareType REPORT_DIALOG;
    public static final VsLiveShareType SHARE_ACTIVITY;
    public static final VsLiveShareType SHARE_DIALOG;
    public static final VsLiveShareType SHARE_IM;
    public static final VsLiveShareType SHARE_TEXT2FANSGROUP;
    public static final VsLiveShareType SHARE_THIRD;
    public static final VsLiveShareType SHARE_VIDEO2FANSGROUP;

    public static EnumEntries<VsLiveShareType> getEntries() {
        return $ENTRIES;
    }

    public static VsLiveShareType[] values() {
        return (VsLiveShareType[]) $VALUES.clone();
    }

    static {
        VsLiveShareType vsLiveShareType = new VsLiveShareType("SHARE_IM", 0);
        SHARE_IM = vsLiveShareType;
        VsLiveShareType vsLiveShareType2 = new VsLiveShareType("SHARE_THIRD", 1);
        SHARE_THIRD = vsLiveShareType2;
        VsLiveShareType vsLiveShareType3 = new VsLiveShareType("SHARE_DIALOG", 2);
        SHARE_DIALOG = vsLiveShareType3;
        VsLiveShareType vsLiveShareType4 = new VsLiveShareType("SHARE_VIDEO2FANSGROUP", 3);
        SHARE_VIDEO2FANSGROUP = vsLiveShareType4;
        VsLiveShareType vsLiveShareType5 = new VsLiveShareType("SHARE_TEXT2FANSGROUP", 4);
        SHARE_TEXT2FANSGROUP = vsLiveShareType5;
        VsLiveShareType vsLiveShareType6 = new VsLiveShareType("SHARE_ACTIVITY", 5);
        SHARE_ACTIVITY = vsLiveShareType6;
        VsLiveShareType vsLiveShareType7 = new VsLiveShareType("REPORT_DIALOG", 6);
        REPORT_DIALOG = vsLiveShareType7;
        VsLiveShareType[] vsLiveShareTypeArr = {vsLiveShareType, vsLiveShareType2, vsLiveShareType3, vsLiveShareType4, vsLiveShareType5, vsLiveShareType6, vsLiveShareType7};
        $VALUES = vsLiveShareTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(vsLiveShareTypeArr);
    }

    public static VsLiveShareType valueOf(String str) {
        return (VsLiveShareType) Enum.valueOf(VsLiveShareType.class, str);
    }

    public VsLiveShareType(String str, int i) {
    }
}
