package com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.manager;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class GuideTray {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GuideTray[] $VALUES;
    public static final GuideTray BusinessMsg;
    public static final GuideTray ChatCarnival;
    public static final GuideTray Confront;
    public static final GuideTray HotMsgGather;
    public static final GuideTray LikeEgg;
    public static final GuideTray MatchDynamicHotMsg;
    public final int priority;

    public static EnumEntries<GuideTray> getEntries() {
        return $ENTRIES;
    }

    public final int getPriority() {
        return this.priority;
    }

    public static GuideTray[] values() {
        return (GuideTray[]) $VALUES.clone();
    }

    static {
        GuideTray guideTray = new GuideTray("HotMsgGather", 0, 0);
        HotMsgGather = guideTray;
        GuideTray guideTray2 = new GuideTray("BusinessMsg", 1, 0);
        BusinessMsg = guideTray2;
        GuideTray guideTray3 = new GuideTray("ChatCarnival", 2, 0);
        ChatCarnival = guideTray3;
        GuideTray guideTray4 = new GuideTray("LikeEgg", 3, 0);
        LikeEgg = guideTray4;
        GuideTray guideTray5 = new GuideTray("Confront", 4, 100);
        Confront = guideTray5;
        GuideTray guideTray6 = new GuideTray("MatchDynamicHotMsg", 5, 99);
        MatchDynamicHotMsg = guideTray6;
        GuideTray[] guideTrayArr = {guideTray, guideTray2, guideTray3, guideTray4, guideTray5, guideTray6};
        $VALUES = guideTrayArr;
        $ENTRIES = EnumEntriesKt.enumEntries(guideTrayArr);
    }

    public static GuideTray valueOf(String str) {
        return (GuideTray) Enum.valueOf(GuideTray.class, str);
    }

    public GuideTray(String str, int i, int i2) {
        this.priority = i2;
    }
}
