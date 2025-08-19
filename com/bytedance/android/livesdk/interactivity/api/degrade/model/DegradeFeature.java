package com.bytedance.android.livesdk.interactivity.api.degrade.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class DegradeFeature {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DegradeFeature[] $VALUES;
    public static final DegradeFeature COMMENT_CARNIVAL;
    public static final DegradeFeature ENTER_ANIM;
    public static final DegradeFeature ENTER_ROOM_DURATION;
    public static final DegradeFeature FLOW_LIKE;
    public static final DegradeFeature HOT_COMMENT_TRAY;
    public static final DegradeFeature LIKE;
    public static final DegradeFeature PORARAIT_DANMAKU;
    public static final DegradeFeature PUBLIC_SCREEN;
    public static final DegradeFeature TAP_LIKE;
    public final String scene;

    public static EnumEntries<DegradeFeature> getEntries() {
        return $ENTRIES;
    }

    public final String getScene() {
        return this.scene;
    }

    public static DegradeFeature[] values() {
        return (DegradeFeature[]) $VALUES.clone();
    }

    static {
        DegradeFeature degradeFeature = new DegradeFeature("TAP_LIKE", 0, "tap_like");
        TAP_LIKE = degradeFeature;
        DegradeFeature degradeFeature2 = new DegradeFeature("FLOW_LIKE", 1, "flow_like");
        FLOW_LIKE = degradeFeature2;
        DegradeFeature degradeFeature3 = new DegradeFeature("LIKE", 2, "like");
        LIKE = degradeFeature3;
        DegradeFeature degradeFeature4 = new DegradeFeature("HOT_COMMENT_TRAY", 3, "hot_comment_tray");
        HOT_COMMENT_TRAY = degradeFeature4;
        DegradeFeature degradeFeature5 = new DegradeFeature("ENTER_ANIM", 4, "flow_screen_message");
        ENTER_ANIM = degradeFeature5;
        DegradeFeature degradeFeature6 = new DegradeFeature("COMMENT_CARNIVAL", 5, "comment_carnival");
        COMMENT_CARNIVAL = degradeFeature6;
        DegradeFeature degradeFeature7 = new DegradeFeature("PUBLIC_SCREEN", 6, "public_screen");
        PUBLIC_SCREEN = degradeFeature7;
        DegradeFeature degradeFeature8 = new DegradeFeature("PORARAIT_DANMAKU", 7, "portrait_danmaku");
        PORARAIT_DANMAKU = degradeFeature8;
        DegradeFeature degradeFeature9 = new DegradeFeature("ENTER_ROOM_DURATION", 8, "enter_room_duration");
        ENTER_ROOM_DURATION = degradeFeature9;
        DegradeFeature[] degradeFeatureArr = {degradeFeature, degradeFeature2, degradeFeature3, degradeFeature4, degradeFeature5, degradeFeature6, degradeFeature7, degradeFeature8, degradeFeature9};
        $VALUES = degradeFeatureArr;
        $ENTRIES = EnumEntriesKt.enumEntries(degradeFeatureArr);
    }

    public static DegradeFeature valueOf(String str) {
        return (DegradeFeature) Enum.valueOf(DegradeFeature.class, str);
    }

    public DegradeFeature(String str, int i, String str2) {
        this.scene = str2;
    }
}
