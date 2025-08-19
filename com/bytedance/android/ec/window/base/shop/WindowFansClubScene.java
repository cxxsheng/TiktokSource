package com.bytedance.android.ec.window.base.shop;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class WindowFansClubScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WindowFansClubScene[] $VALUES;
    public static final WindowFansClubScene DEFAULT;
    public static final WindowFansClubScene LIVE;
    public static final WindowFansClubScene Shop;
    public static final WindowFansClubScene Window;

    public static EnumEntries<WindowFansClubScene> getEntries() {
        return $ENTRIES;
    }

    public static WindowFansClubScene[] values() {
        return (WindowFansClubScene[]) $VALUES.clone();
    }

    static {
        WindowFansClubScene windowFansClubScene = new WindowFansClubScene("DEFAULT", 0);
        DEFAULT = windowFansClubScene;
        WindowFansClubScene windowFansClubScene2 = new WindowFansClubScene("LIVE", 1);
        LIVE = windowFansClubScene2;
        WindowFansClubScene windowFansClubScene3 = new WindowFansClubScene("Shop", 2);
        Shop = windowFansClubScene3;
        WindowFansClubScene windowFansClubScene4 = new WindowFansClubScene("Window", 3);
        Window = windowFansClubScene4;
        WindowFansClubScene[] windowFansClubSceneArr = {windowFansClubScene, windowFansClubScene2, windowFansClubScene3, windowFansClubScene4};
        $VALUES = windowFansClubSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(windowFansClubSceneArr);
    }

    public static WindowFansClubScene valueOf(String str) {
        return (WindowFansClubScene) Enum.valueOf(WindowFansClubScene.class, str);
    }

    public WindowFansClubScene(String str, int i) {
    }
}
