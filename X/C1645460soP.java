package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0soP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1645460soP {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final ReadOnlyProperty LIZIZ;
    public static final ReadOnlyProperty LIZJ;
    public static final ReadOnlyProperty LIZLLL;
    public static final ReadOnlyProperty LJ;
    public static final ReadOnlyProperty LJFF;

    public static final int LIZ() {
        return ((Number) LIZIZ.getValue(null, LIZ[0])).intValue();
    }

    public static final int LIZIZ() {
        return ((Number) LIZJ.getValue(null, LIZ[1])).intValue();
    }

    public static final int LIZJ() {
        return ((Number) LIZLLL.getValue(null, LIZ[2])).intValue();
    }

    public static final boolean LIZLLL() {
        return ((Boolean) LJFF.getValue(null, LIZ[4])).booleanValue();
    }

    static {
        PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(C1645460soP.class, "LIVE_INCENTIVE_EXCHANGE_STRATEGY_V1", "getLIVE_INCENTIVE_EXCHANGE_STRATEGY_V1()I", 1);
        Reflection.property0(propertyReference0Impl);
        PropertyReference0Impl propertyReference0Impl2 = new PropertyReference0Impl(C1645460soP.class, "LIVE_INCENTIVE_EXCHANGE_STRATEGY_V2", "getLIVE_INCENTIVE_EXCHANGE_STRATEGY_V2()I", 1);
        Reflection.property0(propertyReference0Impl2);
        PropertyReference0Impl propertyReference0Impl3 = new PropertyReference0Impl(C1645460soP.class, "LIVE_INCENTIVE_EXCHANGE_STRATEGY_V3", "getLIVE_INCENTIVE_EXCHANGE_STRATEGY_V3()I", 1);
        Reflection.property0(propertyReference0Impl3);
        PropertyReference0Impl propertyReference0Impl4 = new PropertyReference0Impl(C1645460soP.class, "LIVE_SEND_GIFT_REDEEM_OPT", "getLIVE_SEND_GIFT_REDEEM_OPT()Z", 1);
        Reflection.property0(propertyReference0Impl4);
        PropertyReference0Impl propertyReference0Impl5 = new PropertyReference0Impl(C1645460soP.class, "LIVE_SEND_GIFT_JSB_API_REVERT_OPT", "getLIVE_SEND_GIFT_JSB_API_REVERT_OPT()Z", 1);
        Reflection.property0(propertyReference0Impl5);
        KProperty<?>[] kPropertyArr = {propertyReference0Impl, propertyReference0Impl2, propertyReference0Impl3, propertyReference0Impl4, propertyReference0Impl5};
        LIZ = kPropertyArr;
        Class cls = Integer.TYPE;
        C0Q60 c0q60 = new C0Q60("live_incentive_exchange_strategy_v1", 0, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZIZ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        C0Q60 c0q602 = new C0Q60("live_incentive_exchange_strategy_v2", 0, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
        C0Q60 c0q603 = new C0Q60("live_incentive_exchange_strategy_v3", 0, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZLLL = UltraSettingsManager.LIZ().LIZ(c0q603.LIZ, c0q603.LIZIZ, c0q603.LIZJ, c0q603.LIZLLL, kPropertyArr[2]);
        Boolean bool = Boolean.FALSE;
        Class cls2 = Boolean.TYPE;
        C0Q60 c0q604 = new C0Q60("live_send_gift_redeem_opt", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        LJ = UltraSettingsManager.LIZ().LIZ(c0q604.LIZ, c0q604.LIZIZ, c0q604.LIZJ, c0q604.LIZLLL, kPropertyArr[3]);
        C0Q60 c0q605 = new C0Q60("live_send_gift_jsb_api_revert_opt", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        LJFF = UltraSettingsManager.LIZ().LIZ(c0q605.LIZ, c0q605.LIZIZ, c0q605.LIZJ, c0q605.LIZLLL, kPropertyArr[4]);
    }
}
