package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.14wd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20470414wd {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final ReadOnlyProperty LIZIZ;
    public static final ReadOnlyProperty LIZJ;
    public static final ReadOnlyProperty LIZLLL;
    public static final ReadOnlyProperty LJ;

    public static final boolean LIZ() {
        return ((Boolean) LIZJ.getValue(null, LIZ[1])).booleanValue();
    }

    static {
        PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(C20470414wd.class, "LIVE_CASH_EXCHANGE_PROMPT_OPT_ENABLE", "getLIVE_CASH_EXCHANGE_PROMPT_OPT_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl);
        PropertyReference0Impl propertyReference0Impl2 = new PropertyReference0Impl(C20470414wd.class, "AUTO_EXCHANGE_SWITCH_ON_SERVER", "getAUTO_EXCHANGE_SWITCH_ON_SERVER()Z", 1);
        Reflection.property0(propertyReference0Impl2);
        PropertyReference0Impl propertyReference0Impl3 = new PropertyReference0Impl(C20470414wd.class, "LIVE_CASH_EXCHANGE_ENABLE", "getLIVE_CASH_EXCHANGE_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl3);
        PropertyReference0Impl propertyReference0Impl4 = new PropertyReference0Impl(C20470414wd.class, "LIVE_FLAME_EXCHANGE_ENABLE", "getLIVE_FLAME_EXCHANGE_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl4);
        KProperty<?>[] kPropertyArr = {propertyReference0Impl, propertyReference0Impl2, propertyReference0Impl3, propertyReference0Impl4};
        LIZ = kPropertyArr;
        Boolean bool = Boolean.FALSE;
        Class cls = Boolean.TYPE;
        C0Q60 c0q60 = new C0Q60("live_show_income_exchange_reminder", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZIZ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        C0Q60 c0q602 = new C0Q60("auto_exchange_switch_on_server", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
        C0Q60 c0q603 = new C0Q60("live_cash_exchange_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZLLL = UltraSettingsManager.LIZ().LIZ(c0q603.LIZ, c0q603.LIZIZ, c0q603.LIZJ, c0q603.LIZLLL, kPropertyArr[2]);
        C0Q60 c0q604 = new C0Q60("live_flame_redeem_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJ = UltraSettingsManager.LIZ().LIZ(c0q604.LIZ, c0q604.LIZIZ, c0q604.LIZJ, c0q604.LIZLLL, kPropertyArr[3]);
    }
}
