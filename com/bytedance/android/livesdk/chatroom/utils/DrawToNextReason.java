package com.bytedance.android.livesdk.chatroom.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class DrawToNextReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DrawToNextReason[] $VALUES;
    public static final DrawToNextReason DISLIKE;
    public static final DrawToNextReason FEEDBACK;
    public static final DrawToNextReason OTHERS;
    public final String reason;

    public static EnumEntries<DrawToNextReason> getEntries() {
        return $ENTRIES;
    }

    public final String getReason() {
        return this.reason;
    }

    public static DrawToNextReason[] values() {
        return (DrawToNextReason[]) $VALUES.clone();
    }

    static {
        DrawToNextReason drawToNextReason = new DrawToNextReason("DISLIKE", 0, "dislike");
        DISLIKE = drawToNextReason;
        DrawToNextReason drawToNextReason2 = new DrawToNextReason("FEEDBACK", 1, "feedback");
        FEEDBACK = drawToNextReason2;
        DrawToNextReason drawToNextReason3 = new DrawToNextReason("OTHERS", 2, "others");
        OTHERS = drawToNextReason3;
        DrawToNextReason[] drawToNextReasonArr = {drawToNextReason, drawToNextReason2, drawToNextReason3};
        $VALUES = drawToNextReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(drawToNextReasonArr);
    }

    public static DrawToNextReason valueOf(String str) {
        return (DrawToNextReason) Enum.valueOf(DrawToNextReason.class, str);
    }

    public DrawToNextReason(String str, int i, String str2) {
        this.reason = str2;
    }
}
