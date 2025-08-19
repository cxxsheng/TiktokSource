package com.alibaba.android.vlayout.settings;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@SettingsKey("sticky_layout_measure_opt_settings")
/* loaded from: classes13.dex */
public final class StickyLayoutMeasureOptSettings {
    public static final StickyLayoutMeasureOptSettings INSTANCE = new StickyLayoutMeasureOptSettings();

    @Group(isDefault = true, value = "默认开启")
    public static final boolean DEFAULT = true;
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(3));

    public final boolean getDEFAULT() {
        return DEFAULT;
    }

    @JvmStatic
    public static final boolean isOpen() {
        return INSTANCE.getValue();
    }

    private final boolean getValue() {
        return ((Boolean) value$delegate.getValue()).booleanValue();
    }
}
