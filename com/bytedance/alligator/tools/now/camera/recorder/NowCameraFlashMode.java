package com.bytedance.alligator.tools.now.camera.recorder;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes30.dex */
public final class NowCameraFlashMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NowCameraFlashMode[] $VALUES;
    public static final NowCameraFlashMode Off;
    public static final NowCameraFlashMode On;
    public static final NowCameraFlashMode Torch;
    public static final NowCameraFlashMode Undefine;

    public static EnumEntries<NowCameraFlashMode> getEntries() {
        return $ENTRIES;
    }

    public static NowCameraFlashMode[] values() {
        return (NowCameraFlashMode[]) $VALUES.clone();
    }

    static {
        NowCameraFlashMode nowCameraFlashMode = new NowCameraFlashMode("Undefine", 0);
        Undefine = nowCameraFlashMode;
        NowCameraFlashMode nowCameraFlashMode2 = new NowCameraFlashMode("On", 1);
        On = nowCameraFlashMode2;
        NowCameraFlashMode nowCameraFlashMode3 = new NowCameraFlashMode("Off", 2);
        Off = nowCameraFlashMode3;
        NowCameraFlashMode nowCameraFlashMode4 = new NowCameraFlashMode("Torch", 3);
        Torch = nowCameraFlashMode4;
        NowCameraFlashMode[] nowCameraFlashModeArr = {nowCameraFlashMode, nowCameraFlashMode2, nowCameraFlashMode3, nowCameraFlashMode4};
        $VALUES = nowCameraFlashModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nowCameraFlashModeArr);
    }

    public static NowCameraFlashMode valueOf(String str) {
        return (NowCameraFlashMode) Enum.valueOf(NowCameraFlashMode.class, str);
    }

    public NowCameraFlashMode(String str, int i) {
    }
}
