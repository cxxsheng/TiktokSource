package com.bytedance.android.live.room.api.messagewindow.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class CommonCardInitScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CommonCardInitScene[] $VALUES;
    public static final CommonCardInitScene RELOAD;
    public static final CommonCardInitScene ROOM_ENTER;
    public static final CommonCardInitScene ROOM_MSG;

    public static EnumEntries<CommonCardInitScene> getEntries() {
        return $ENTRIES;
    }

    public static CommonCardInitScene[] values() {
        return (CommonCardInitScene[]) $VALUES.clone();
    }

    static {
        CommonCardInitScene commonCardInitScene = new CommonCardInitScene("ROOM_ENTER", 0);
        ROOM_ENTER = commonCardInitScene;
        CommonCardInitScene commonCardInitScene2 = new CommonCardInitScene("ROOM_MSG", 1);
        ROOM_MSG = commonCardInitScene2;
        CommonCardInitScene commonCardInitScene3 = new CommonCardInitScene("RELOAD", 2);
        RELOAD = commonCardInitScene3;
        CommonCardInitScene[] commonCardInitSceneArr = {commonCardInitScene, commonCardInitScene2, commonCardInitScene3};
        $VALUES = commonCardInitSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(commonCardInitSceneArr);
    }

    public static CommonCardInitScene valueOf(String str) {
        return (CommonCardInitScene) Enum.valueOf(CommonCardInitScene.class, str);
    }

    public CommonCardInitScene(String str, int i) {
    }
}
