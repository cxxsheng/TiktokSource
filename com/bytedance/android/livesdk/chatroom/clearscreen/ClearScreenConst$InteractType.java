package com.bytedance.android.livesdk.chatroom.clearscreen;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class ClearScreenConst$InteractType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ClearScreenConst$InteractType[] $VALUES;
    public static final ClearScreenConst$InteractType AUDIENCE_PS_CONFIG_DIALOG_SHOW;
    public static final ClearScreenConst$InteractType FEEDBACK;
    public static final ClearScreenConst$InteractType GAME_PANEL_CLEAR;
    public static final ClearScreenConst$InteractType IMAGE_RECOGNITION_DIALOG_SHOW;
    public static final ClearScreenConst$InteractType INTERACT_SHOW;
    public static final ClearScreenConst$InteractType MERGE_DRAWER;
    public static final ClearScreenConst$InteractType ORIGIN_CLEAR;
    public static final ClearScreenConst$InteractType PINCH_CLEAR;
    public static final ClearScreenConst$InteractType PURE_CLEAR;
    public static final ClearScreenConst$InteractType SCROLL_CLEAR;
    public static final ClearScreenConst$InteractType SIMPLE_CLEAR;
    public static final ClearScreenConst$InteractType VR_MODE;
    public static final ClearScreenConst$InteractType ZOOM_MODE_CLEAR;
    public final boolean canShowClearLayer;
    public final int id;

    public static EnumEntries<ClearScreenConst$InteractType> getEntries() {
        return $ENTRIES;
    }

    public final boolean getCanShowClearLayer() {
        return this.canShowClearLayer;
    }

    public final int getId() {
        return this.id;
    }

    public static ClearScreenConst$InteractType[] values() {
        return (ClearScreenConst$InteractType[]) $VALUES.clone();
    }

    static {
        ClearScreenConst$InteractType clearScreenConst$InteractType = new ClearScreenConst$InteractType("INTERACT_SHOW", 0, 0, false);
        INTERACT_SHOW = clearScreenConst$InteractType;
        ClearScreenConst$InteractType clearScreenConst$InteractType2 = new ClearScreenConst$InteractType("ORIGIN_CLEAR", 1, 1, true);
        ORIGIN_CLEAR = clearScreenConst$InteractType2;
        ClearScreenConst$InteractType clearScreenConst$InteractType3 = new ClearScreenConst$InteractType("PURE_CLEAR", 2, 2, true);
        PURE_CLEAR = clearScreenConst$InteractType3;
        ClearScreenConst$InteractType clearScreenConst$InteractType4 = new ClearScreenConst$InteractType("SIMPLE_CLEAR", 3, 3, true);
        SIMPLE_CLEAR = clearScreenConst$InteractType4;
        ClearScreenConst$InteractType clearScreenConst$InteractType5 = new ClearScreenConst$InteractType("VR_MODE", 4, 4, false);
        VR_MODE = clearScreenConst$InteractType5;
        ClearScreenConst$InteractType clearScreenConst$InteractType6 = new ClearScreenConst$InteractType("FEEDBACK", 5, 5, false);
        FEEDBACK = clearScreenConst$InteractType6;
        ClearScreenConst$InteractType clearScreenConst$InteractType7 = new ClearScreenConst$InteractType("MERGE_DRAWER", 6, 6, false);
        MERGE_DRAWER = clearScreenConst$InteractType7;
        ClearScreenConst$InteractType clearScreenConst$InteractType8 = new ClearScreenConst$InteractType("PINCH_CLEAR", 7, 7, true);
        PINCH_CLEAR = clearScreenConst$InteractType8;
        ClearScreenConst$InteractType clearScreenConst$InteractType9 = new ClearScreenConst$InteractType("AUDIENCE_PS_CONFIG_DIALOG_SHOW", 8, 8, false);
        AUDIENCE_PS_CONFIG_DIALOG_SHOW = clearScreenConst$InteractType9;
        ClearScreenConst$InteractType clearScreenConst$InteractType10 = new ClearScreenConst$InteractType("IMAGE_RECOGNITION_DIALOG_SHOW", 9, 9, false);
        IMAGE_RECOGNITION_DIALOG_SHOW = clearScreenConst$InteractType10;
        ClearScreenConst$InteractType clearScreenConst$InteractType11 = new ClearScreenConst$InteractType("SCROLL_CLEAR", 10, 10, false);
        SCROLL_CLEAR = clearScreenConst$InteractType11;
        ClearScreenConst$InteractType clearScreenConst$InteractType12 = new ClearScreenConst$InteractType("GAME_PANEL_CLEAR", 11, 11, false);
        GAME_PANEL_CLEAR = clearScreenConst$InteractType12;
        ClearScreenConst$InteractType clearScreenConst$InteractType13 = new ClearScreenConst$InteractType("ZOOM_MODE_CLEAR", 12, 12, false);
        ZOOM_MODE_CLEAR = clearScreenConst$InteractType13;
        ClearScreenConst$InteractType[] clearScreenConst$InteractTypeArr = {clearScreenConst$InteractType, clearScreenConst$InteractType2, clearScreenConst$InteractType3, clearScreenConst$InteractType4, clearScreenConst$InteractType5, clearScreenConst$InteractType6, clearScreenConst$InteractType7, clearScreenConst$InteractType8, clearScreenConst$InteractType9, clearScreenConst$InteractType10, clearScreenConst$InteractType11, clearScreenConst$InteractType12, clearScreenConst$InteractType13};
        $VALUES = clearScreenConst$InteractTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(clearScreenConst$InteractTypeArr);
    }

    public static ClearScreenConst$InteractType valueOf(String str) {
        return (ClearScreenConst$InteractType) Enum.valueOf(ClearScreenConst$InteractType.class, str);
    }

    public ClearScreenConst$InteractType(String str, int i, int i2, boolean z) {
        this.id = i2;
        this.canShowClearLayer = z;
    }
}
