package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.preload;

import X.C0Q60;
import X.C1649970svg;
import X.C1650020svl;
import X.C1650070svq;
import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* loaded from: classes27.dex */
public final class GiftPreloadSettingsKt {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final ReadOnlyProperty LIZIZ;
    public static final Lazy LIZJ;
    public static final ReadOnlyProperty LIZLLL;
    public static final Lazy LJ;
    public static final Lazy LJFF;

    public static final C1650020svl LIZ() {
        return (C1650020svl) LIZLLL.getValue(null, LIZ[1]);
    }

    public static final C1649970svg LIZIZ() {
        return (C1649970svg) LIZJ.getValue();
    }

    static {
        PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(GiftPreloadSettingsKt.class, "panelUIPreloadConfig", "getPanelUIPreloadConfig()Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v3/preload/GiftPanelUIPreloadConfig;", 1);
        Reflection.property0(propertyReference0Impl);
        PropertyReference0Impl propertyReference0Impl2 = new PropertyReference0Impl(GiftPreloadSettingsKt.class, "giftNewPreloaderConfig", "getGiftNewPreloaderConfig()Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v3/preload/GiftPreloaderConfig;", 1);
        Reflection.property0(propertyReference0Impl2);
        KProperty<?>[] kPropertyArr = {propertyReference0Impl, propertyReference0Impl2};
        LIZ = kPropertyArr;
        C0Q60 c0q60 = new C0Q60("gift_panel_ui_preload_config", new C1650070svq(), TypesJVMKt.getJavaType(Reflection.typeOf(C1650070svq.class)), false);
        LIZIZ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(134));
        C0Q60 c0q602 = new C0Q60("gift_new_preloader_config", new C1650020svl(false, false, false, false, false, false, false), TypesJVMKt.getJavaType(Reflection.typeOf(C1650020svl.class)), false);
        LIZLLL = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(133));
        LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(132));
    }
}
