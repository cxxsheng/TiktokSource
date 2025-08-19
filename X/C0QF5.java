package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0QF5, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QF5 {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final ReadOnlyProperty LIZIZ;
    public static final ReadOnlyProperty LIZJ;

    public static final InterfaceC1638070scU LIZIZ() {
        return (InterfaceC1638070scU) LIZIZ.getValue(null, LIZ[0]);
    }

    public static final boolean LIZ() {
        return ((Boolean) LIZJ.getValue(null, LIZ[1])).booleanValue();
    }

    static {
        PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(C0QF5.class, "LIVE_GIFT_TRAY_SPECIAL_COMBO_RANGE", "getLIVE_GIFT_TRAY_SPECIAL_COMBO_RANGE()Lcom/bytedance/android/livesdk/gift/configmodel/TraySpecialComboRangeConfig;", 1);
        Reflection.property0(propertyReference0Impl);
        PropertyReference0Impl propertyReference0Impl2 = new PropertyReference0Impl(C0QF5.class, "LIVE_GIFT_TRAY_GROUP_MODE_SERVER_CONTROL", "getLIVE_GIFT_TRAY_GROUP_MODE_SERVER_CONTROL()Z", 1);
        Reflection.property0(propertyReference0Impl2);
        KProperty<?>[] kPropertyArr = {propertyReference0Impl, propertyReference0Impl2};
        LIZ = kPropertyArr;
        C0Q60 c0q60 = new C0Q60("live_gift_new_combo_and_tray_style_config", C21248617yr.LIZLLL(InterfaceC1638070scU.class), TypesJVMKt.getJavaType(Reflection.typeOf(InterfaceC1638070scU.class)), false);
        LIZIZ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        C0Q60 c0q602 = new C0Q60("live_gift_tray_group_mode_server_control", Boolean.FALSE, TypesJVMKt.getJavaType(Reflection.typeOf(Boolean.TYPE)), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
    }
}
