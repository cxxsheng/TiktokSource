package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0sr9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1647160sr9 {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final ReadOnlyProperty LIZIZ;
    public static final ReadOnlyProperty LIZJ;
    public static final ReadOnlyProperty LIZLLL;

    public static final C1647170srA LIZ() {
        return (C1647170srA) LIZLLL.getValue(null, LIZ[2]);
    }

    static {
        PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(C1647160sr9.class, "LIVE_GIFT_SHOW_NOW_URGENT_DOWNLOAD", "getLIVE_GIFT_SHOW_NOW_URGENT_DOWNLOAD()Z", 1);
        Reflection.property0(propertyReference0Impl);
        PropertyReference0Impl propertyReference0Impl2 = new PropertyReference0Impl(C1647160sr9.class, "LIVE_GIFT_BIG_GIFT_ENABLE_LONG_CLICK", "getLIVE_GIFT_BIG_GIFT_ENABLE_LONG_CLICK()Z", 1);
        Reflection.property0(propertyReference0Impl2);
        PropertyReference0Impl propertyReference0Impl3 = new PropertyReference0Impl(C1647160sr9.class, "carnivalComboTrayLynxInfo", "getCarnivalComboTrayLynxInfo()Lcom/bytedance/android/livesdk/gift/biggift/configmodel/GiftCarnivalComboTrayViewConfig;", 1);
        Reflection.property0(propertyReference0Impl3);
        KProperty<?>[] kPropertyArr = {propertyReference0Impl, propertyReference0Impl2, propertyReference0Impl3};
        LIZ = kPropertyArr;
        Boolean bool = Boolean.TRUE;
        Class cls = Boolean.TYPE;
        C0Q60 c0q60 = new C0Q60("live_gift_show_now_urgent_download", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZIZ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        C0Q60 c0q602 = new C0Q60("live_gift_big_gift_enable_long_click", Boolean.FALSE, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
        C0Q60 c0q603 = new C0Q60("live_gift_carnival_combo_tray_lynx_info", new C1647170srA(), TypesJVMKt.getJavaType(Reflection.typeOf(C1647170srA.class)), false);
        LIZLLL = UltraSettingsManager.LIZ().LIZ(c0q603.LIZ, c0q603.LIZIZ, c0q603.LIZJ, c0q603.LIZLLL, kPropertyArr[2]);
    }
}
