package com.bytedance.android.live.base.model.push;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LivePushViewStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LivePushViewStyle[] $VALUES;
    public static final LivePushViewStyle Custom;
    public static final LivePushViewStyle Normal;

    public static EnumEntries<LivePushViewStyle> getEntries() {
        return $ENTRIES;
    }

    public static LivePushViewStyle[] values() {
        return (LivePushViewStyle[]) $VALUES.clone();
    }

    static {
        LivePushViewStyle livePushViewStyle = new LivePushViewStyle("Normal", 0);
        Normal = livePushViewStyle;
        LivePushViewStyle livePushViewStyle2 = new LivePushViewStyle("Custom", 1);
        Custom = livePushViewStyle2;
        LivePushViewStyle[] livePushViewStyleArr = {livePushViewStyle, livePushViewStyle2};
        $VALUES = livePushViewStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(livePushViewStyleArr);
    }

    public static LivePushViewStyle valueOf(String str) {
        return (LivePushViewStyle) Enum.valueOf(LivePushViewStyle.class, str);
    }

    public LivePushViewStyle(String str, int i) {
    }
}
