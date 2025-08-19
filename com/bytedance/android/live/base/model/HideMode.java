package com.bytedance.android.live.base.model;

import X.C0T7Z;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class HideMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ HideMode[] $VALUES;
    public static final C0T7Z Companion;
    public static final HideMode HorizontalHide;
    public static final HideMode UnknownMode;
    public final int value;

    public static EnumEntries<HideMode> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static HideMode[] values() {
        return (HideMode[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0T7Z] */
    static {
        HideMode hideMode = new HideMode("UnknownMode", 0, 0);
        UnknownMode = hideMode;
        HideMode hideMode2 = new HideMode("HorizontalHide", 1, 1);
        HorizontalHide = hideMode2;
        HideMode[] hideModeArr = {hideMode, hideMode2};
        $VALUES = hideModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(hideModeArr);
        Companion = new Object() { // from class: X.0T7Z
        };
    }

    public static HideMode valueOf(String str) {
        return (HideMode) Enum.valueOf(HideMode.class, str);
    }

    public HideMode(String str, int i, int i2) {
        this.value = i2;
    }
}
