package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.17OA, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17OA {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final ReadOnlyProperty LIZIZ;
    public static final ReadOnlyProperty LIZJ;
    public static final ReadOnlyProperty LIZLLL;
    public static final ReadOnlyProperty LJ;

    public static final int LIZ() {
        return ((Number) LIZLLL.getValue(null, LIZ[2])).intValue();
    }

    static {
        PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(C17OA.class, "LIVE_CASH_EXCHANGE_NEW_STYLE", "getLIVE_CASH_EXCHANGE_NEW_STYLE()Z", 1);
        Reflection.property0(propertyReference0Impl);
        PropertyReference0Impl propertyReference0Impl2 = new PropertyReference0Impl(C17OA.class, "LIVE_CASH_EXCHANGE_REBATE_TYPE", "getLIVE_CASH_EXCHANGE_REBATE_TYPE()I", 1);
        Reflection.property0(propertyReference0Impl2);
        PropertyReference0Impl propertyReference0Impl3 = new PropertyReference0Impl(C17OA.class, "LIVE_TRIAL_DIAMOND_EXCHANGE", "getLIVE_TRIAL_DIAMOND_EXCHANGE()I", 1);
        Reflection.property0(propertyReference0Impl3);
        PropertyReference0Impl propertyReference0Impl4 = new PropertyReference0Impl(C17OA.class, "LIVE_LITE_WEALTH_SCHEME", "getLIVE_LITE_WEALTH_SCHEME()Ljava/lang/String;", 1);
        Reflection.property0(propertyReference0Impl4);
        KProperty<?>[] kPropertyArr = {propertyReference0Impl, propertyReference0Impl2, propertyReference0Impl3, propertyReference0Impl4};
        LIZ = kPropertyArr;
        C0Q60 c0q60 = new C0Q60("live_cash_exchange_new_style", Boolean.FALSE, TypesJVMKt.getJavaType(Reflection.typeOf(Boolean.TYPE)), false);
        LIZIZ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        Class cls = Integer.TYPE;
        C0Q60 c0q602 = new C0Q60("live_redeem_rebate_type", 0, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
        C0Q60 c0q603 = new C0Q60("live_trial_diamond_exchange", Integer.valueOf(C1641000shD.LIZIZ() ? 1 : 0), TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZLLL = UltraSettingsManager.LIZ().LIZ(c0q603.LIZ, c0q603.LIZIZ, c0q603.LIZJ, c0q603.LIZLLL, kPropertyArr[2]);
        C0Q60 c0q604 = new C0Q60("live_lite_wealth_scheme", "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Fmono%2Flynx%2Frevenue_exchange_douyin%2Fpages%2Fasset_panel%2Ftemplate.js%3FenterFrom%3Dgift_entrance&initialProps=%5B%22setting%3Alive_incentive_box_with_anniex%3Alive_incentive_box_can_click%22%5D", TypesJVMKt.getJavaType(Reflection.typeOf(String.class)), false);
        LJ = UltraSettingsManager.LIZ().LIZ(c0q604.LIZ, c0q604.LIZIZ, c0q604.LIZJ, c0q604.LIZLLL, kPropertyArr[3]);
    }
}
