package com.bytedance.android.ec.model.live.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class UILayout {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UILayout[] $VALUES;
    public static final Companion Companion;
    public static final UILayout Enlarge;
    public static final UILayout FullEnlarge;
    public static final UILayout Normal;
    public final int value;

    public static EnumEntries<UILayout> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static UILayout[] values() {
        return (UILayout[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [com.bytedance.android.ec.model.live.model.UILayout$Companion] */
    static {
        UILayout uILayout = new UILayout("Normal", 0, 0);
        Normal = uILayout;
        UILayout uILayout2 = new UILayout("Enlarge", 1, 1);
        Enlarge = uILayout2;
        UILayout uILayout3 = new UILayout("FullEnlarge", 2, 2);
        FullEnlarge = uILayout3;
        UILayout[] uILayoutArr = {uILayout, uILayout2, uILayout3};
        $VALUES = uILayoutArr;
        $ENTRIES = EnumEntriesKt.enumEntries(uILayoutArr);
        Companion = new Object() { // from class: com.bytedance.android.ec.model.live.model.UILayout.Companion
            public final UILayout valueOf(int i) {
                if (i != 1) {
                    if (i != 2) {
                        return UILayout.Normal;
                    }
                    return UILayout.FullEnlarge;
                }
                return UILayout.Enlarge;
            }
        };
    }

    public static UILayout valueOf(String str) {
        return (UILayout) Enum.valueOf(UILayout.class, str);
    }

    public UILayout(String str, int i, int i2) {
        this.value = i2;
    }
}
