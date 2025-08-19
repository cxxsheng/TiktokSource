package com.bytedance.android.livesdk.ktvimpl.base.karaokestation.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class CloseOrderSongDialogSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CloseOrderSongDialogSource[] $VALUES;
    public static final CloseOrderSongDialogSource AUTO;
    public static final CloseOrderSongDialogSource BUSINESS_WIDGET_DESTROY;
    public static final CloseOrderSongDialogSource CLOSE_KTV_COMPONENT;
    public static final CloseOrderSongDialogSource MANUAL;
    public static final CloseOrderSongDialogSource OPEN_KTV_CHALLENGE_SETTING_DIALOG;
    public static final CloseOrderSongDialogSource OPEN_TUNING_DIALOG;
    public static final CloseOrderSongDialogSource OPEN_VIDEO_CHORUS;
    public static final CloseOrderSongDialogSource SWITCH_SCENE;
    public static final CloseOrderSongDialogSource UNKNOWN;
    public final String value;

    public static EnumEntries<CloseOrderSongDialogSource> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static CloseOrderSongDialogSource[] values() {
        return (CloseOrderSongDialogSource[]) $VALUES.clone();
    }

    static {
        CloseOrderSongDialogSource closeOrderSongDialogSource = new CloseOrderSongDialogSource("UNKNOWN", 0, "unknown");
        UNKNOWN = closeOrderSongDialogSource;
        CloseOrderSongDialogSource closeOrderSongDialogSource2 = new CloseOrderSongDialogSource("MANUAL", 1, "manual");
        MANUAL = closeOrderSongDialogSource2;
        CloseOrderSongDialogSource closeOrderSongDialogSource3 = new CloseOrderSongDialogSource("AUTO", 2, "auto");
        AUTO = closeOrderSongDialogSource3;
        CloseOrderSongDialogSource closeOrderSongDialogSource4 = new CloseOrderSongDialogSource("CLOSE_KTV_COMPONENT", 3, "close_ktv_component");
        CLOSE_KTV_COMPONENT = closeOrderSongDialogSource4;
        CloseOrderSongDialogSource closeOrderSongDialogSource5 = new CloseOrderSongDialogSource("OPEN_TUNING_DIALOG", 4, "open_tuning_dialog");
        OPEN_TUNING_DIALOG = closeOrderSongDialogSource5;
        CloseOrderSongDialogSource closeOrderSongDialogSource6 = new CloseOrderSongDialogSource("OPEN_VIDEO_CHORUS", 5, "open_video_chorus");
        OPEN_VIDEO_CHORUS = closeOrderSongDialogSource6;
        CloseOrderSongDialogSource closeOrderSongDialogSource7 = new CloseOrderSongDialogSource("OPEN_KTV_CHALLENGE_SETTING_DIALOG", 6, "open_ktv_challenge_setting_dialog");
        OPEN_KTV_CHALLENGE_SETTING_DIALOG = closeOrderSongDialogSource7;
        CloseOrderSongDialogSource closeOrderSongDialogSource8 = new CloseOrderSongDialogSource("SWITCH_SCENE", 7, "switch_scene");
        SWITCH_SCENE = closeOrderSongDialogSource8;
        CloseOrderSongDialogSource closeOrderSongDialogSource9 = new CloseOrderSongDialogSource("BUSINESS_WIDGET_DESTROY", 8, "business_widget_destroy");
        BUSINESS_WIDGET_DESTROY = closeOrderSongDialogSource9;
        CloseOrderSongDialogSource[] closeOrderSongDialogSourceArr = {closeOrderSongDialogSource, closeOrderSongDialogSource2, closeOrderSongDialogSource3, closeOrderSongDialogSource4, closeOrderSongDialogSource5, closeOrderSongDialogSource6, closeOrderSongDialogSource7, closeOrderSongDialogSource8, closeOrderSongDialogSource9};
        $VALUES = closeOrderSongDialogSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(closeOrderSongDialogSourceArr);
    }

    public static CloseOrderSongDialogSource valueOf(String str) {
        return (CloseOrderSongDialogSource) Enum.valueOf(CloseOrderSongDialogSource.class, str);
    }

    public CloseOrderSongDialogSource(String str, int i, String str2) {
        this.value = str2;
    }
}
