package com.bytedance.android.live.broadcastgame.openplatform.feature_panel.base;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class OpenFeatureIconCallbackFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OpenFeatureIconCallbackFrom[] $VALUES;
    public static final OpenFeatureIconCallbackFrom RECENT_USE;
    public static final OpenFeatureIconCallbackFrom SEARCH;
    public static final OpenFeatureIconCallbackFrom TAB_LIST;
    public final String value;

    public static EnumEntries<OpenFeatureIconCallbackFrom> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static OpenFeatureIconCallbackFrom[] values() {
        return (OpenFeatureIconCallbackFrom[]) $VALUES.clone();
    }

    static {
        OpenFeatureIconCallbackFrom openFeatureIconCallbackFrom = new OpenFeatureIconCallbackFrom("RECENT_USE", 0, "use_recently");
        RECENT_USE = openFeatureIconCallbackFrom;
        OpenFeatureIconCallbackFrom openFeatureIconCallbackFrom2 = new OpenFeatureIconCallbackFrom("TAB_LIST", 1, "tab");
        TAB_LIST = openFeatureIconCallbackFrom2;
        OpenFeatureIconCallbackFrom openFeatureIconCallbackFrom3 = new OpenFeatureIconCallbackFrom("SEARCH", 2, "search");
        SEARCH = openFeatureIconCallbackFrom3;
        OpenFeatureIconCallbackFrom[] openFeatureIconCallbackFromArr = {openFeatureIconCallbackFrom, openFeatureIconCallbackFrom2, openFeatureIconCallbackFrom3};
        $VALUES = openFeatureIconCallbackFromArr;
        $ENTRIES = EnumEntriesKt.enumEntries(openFeatureIconCallbackFromArr);
    }

    public static OpenFeatureIconCallbackFrom valueOf(String str) {
        return (OpenFeatureIconCallbackFrom) Enum.valueOf(OpenFeatureIconCallbackFrom.class, str);
    }

    public OpenFeatureIconCallbackFrom(String str, int i, String str2) {
        this.value = str2;
    }
}
