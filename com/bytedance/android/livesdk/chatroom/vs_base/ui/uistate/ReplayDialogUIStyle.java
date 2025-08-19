package com.bytedance.android.livesdk.chatroom.vs_base.ui.uistate;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class ReplayDialogUIStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ReplayDialogUIStyle[] $VALUES;
    public static final ReplayDialogUIStyle BottomStyle;
    public static final ReplayDialogUIStyle RightBottomStyle;
    public static final ReplayDialogUIStyle RightStyle;

    public static EnumEntries<ReplayDialogUIStyle> getEntries() {
        return $ENTRIES;
    }

    public static ReplayDialogUIStyle[] values() {
        return (ReplayDialogUIStyle[]) $VALUES.clone();
    }

    static {
        ReplayDialogUIStyle replayDialogUIStyle = new ReplayDialogUIStyle("BottomStyle", 0);
        BottomStyle = replayDialogUIStyle;
        ReplayDialogUIStyle replayDialogUIStyle2 = new ReplayDialogUIStyle("RightStyle", 1);
        RightStyle = replayDialogUIStyle2;
        ReplayDialogUIStyle replayDialogUIStyle3 = new ReplayDialogUIStyle("RightBottomStyle", 2);
        RightBottomStyle = replayDialogUIStyle3;
        ReplayDialogUIStyle[] replayDialogUIStyleArr = {replayDialogUIStyle, replayDialogUIStyle2, replayDialogUIStyle3};
        $VALUES = replayDialogUIStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(replayDialogUIStyleArr);
    }

    public static ReplayDialogUIStyle valueOf(String str) {
        return (ReplayDialogUIStyle) Enum.valueOf(ReplayDialogUIStyle.class, str);
    }

    public ReplayDialogUIStyle(String str, int i) {
    }
}
