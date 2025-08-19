package com.bytedance.android.live.effect.sticker.ui.aigc;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class AigcTaskPanelStatusBundleKey {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AigcTaskPanelStatusBundleKey[] $VALUES;
    public static final AigcTaskPanelStatusBundleKey CanApplyBackgroundImage;
    public static final AigcTaskPanelStatusBundleKey Keyword;
    public static final AigcTaskPanelStatusBundleKey ShowAnimation;
    public final String keyName;

    public static EnumEntries<AigcTaskPanelStatusBundleKey> getEntries() {
        return $ENTRIES;
    }

    public final String getKeyName() {
        return this.keyName;
    }

    public static AigcTaskPanelStatusBundleKey[] values() {
        return (AigcTaskPanelStatusBundleKey[]) $VALUES.clone();
    }

    static {
        AigcTaskPanelStatusBundleKey aigcTaskPanelStatusBundleKey = new AigcTaskPanelStatusBundleKey("Keyword", 0, "keyword");
        Keyword = aigcTaskPanelStatusBundleKey;
        AigcTaskPanelStatusBundleKey aigcTaskPanelStatusBundleKey2 = new AigcTaskPanelStatusBundleKey("ShowAnimation", 1, "show_animation");
        ShowAnimation = aigcTaskPanelStatusBundleKey2;
        AigcTaskPanelStatusBundleKey aigcTaskPanelStatusBundleKey3 = new AigcTaskPanelStatusBundleKey("CanApplyBackgroundImage", 2, "can_apply_background_image");
        CanApplyBackgroundImage = aigcTaskPanelStatusBundleKey3;
        AigcTaskPanelStatusBundleKey[] aigcTaskPanelStatusBundleKeyArr = {aigcTaskPanelStatusBundleKey, aigcTaskPanelStatusBundleKey2, aigcTaskPanelStatusBundleKey3};
        $VALUES = aigcTaskPanelStatusBundleKeyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aigcTaskPanelStatusBundleKeyArr);
    }

    public static AigcTaskPanelStatusBundleKey valueOf(String str) {
        return (AigcTaskPanelStatusBundleKey) Enum.valueOf(AigcTaskPanelStatusBundleKey.class, str);
    }

    public AigcTaskPanelStatusBundleKey(String str, int i, String str2) {
        this.keyName = str2;
    }
}
