package com.bytedance.android.live.broadcastgame.openplatform.feature_panel.base;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class OpenFeatureIconCallbackType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OpenFeatureIconCallbackType[] $VALUES;
    public static final OpenFeatureIconCallbackType DEBUG_BUTTON;
    public static final OpenFeatureIconCallbackType ITEM_CONTENT;
    public static final OpenFeatureIconCallbackType START_BUTTON;

    public static EnumEntries<OpenFeatureIconCallbackType> getEntries() {
        return $ENTRIES;
    }

    public static OpenFeatureIconCallbackType[] values() {
        return (OpenFeatureIconCallbackType[]) $VALUES.clone();
    }

    static {
        OpenFeatureIconCallbackType openFeatureIconCallbackType = new OpenFeatureIconCallbackType("START_BUTTON", 0);
        START_BUTTON = openFeatureIconCallbackType;
        OpenFeatureIconCallbackType openFeatureIconCallbackType2 = new OpenFeatureIconCallbackType("DEBUG_BUTTON", 1);
        DEBUG_BUTTON = openFeatureIconCallbackType2;
        OpenFeatureIconCallbackType openFeatureIconCallbackType3 = new OpenFeatureIconCallbackType("ITEM_CONTENT", 2);
        ITEM_CONTENT = openFeatureIconCallbackType3;
        OpenFeatureIconCallbackType[] openFeatureIconCallbackTypeArr = {openFeatureIconCallbackType, openFeatureIconCallbackType2, openFeatureIconCallbackType3};
        $VALUES = openFeatureIconCallbackTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(openFeatureIconCallbackTypeArr);
    }

    public static OpenFeatureIconCallbackType valueOf(String str) {
        return (OpenFeatureIconCallbackType) Enum.valueOf(OpenFeatureIconCallbackType.class, str);
    }

    public OpenFeatureIconCallbackType(String str, int i) {
    }
}
