package com.alibaba.android.vlayout.settings;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@SettingsKey("enable_linear_layout_card_spacing_fix_on_slide_back_settings")
/* loaded from: classes37.dex */
public final class EnableLinearLayoutCardSpacingFixOnSlideBackSettings {
    public static final EnableLinearLayoutCardSpacingFixOnSlideBackSettings INSTANCE = new EnableLinearLayoutCardSpacingFixOnSlideBackSettings();

    @Group(isDefault = true, value = "默认开启")
    public static final boolean DEFAULT = true;
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(0));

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
