package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0QDt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C671060QDt {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final ReadOnlyProperty LIZIZ;
    public static final ReadOnlyProperty LIZJ;
    public static final ReadOnlyProperty LIZLLL;
    public static final ReadOnlyProperty LJ;
    public static final ReadOnlyProperty LJFF;
    public static final ReadOnlyProperty LJI;
    public static final ReadOnlyProperty LJII;

    public static final C1651670syQ LIZ() {
        return (C1651670syQ) LJFF.getValue(null, LIZ[4]);
    }

    public static final C09W6 LIZIZ() {
        return (C09W6) LJII.getValue(null, LIZ[6]);
    }

    static {
        PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(C671060QDt.class, "LIVE_MEDIA_SPILT_MODE_ENABLE", "getLIVE_MEDIA_SPILT_MODE_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl);
        PropertyReference0Impl propertyReference0Impl2 = new PropertyReference0Impl(C671060QDt.class, "LOCAL_TEST_USE_ONLINE_GECKO", "getLOCAL_TEST_USE_ONLINE_GECKO()Z", 1);
        Reflection.property0(propertyReference0Impl2);
        PropertyReference0Impl propertyReference0Impl3 = new PropertyReference0Impl(C671060QDt.class, "LIVE_ANCHOR_DEVICE_RECORD_SCORE", "getLIVE_ANCHOR_DEVICE_RECORD_SCORE()F", 1);
        Reflection.property0(propertyReference0Impl3);
        PropertyReference0Impl propertyReference0Impl4 = new PropertyReference0Impl(C671060QDt.class, "LIVE_AUDIENCE_DEVICE_OVERALL_SCORE", "getLIVE_AUDIENCE_DEVICE_OVERALL_SCORE()F", 1);
        Reflection.property0(propertyReference0Impl4);
        PropertyReference0Impl propertyReference0Impl5 = new PropertyReference0Impl(C671060QDt.class, "LIVE_REVENUE_MIGRATE_ANNIEX", "getLIVE_REVENUE_MIGRATE_ANNIEX()Lcom/bytedance/android/live/revenue/common/settings/LiveRevenueAnnieXConfig;", 1);
        Reflection.property0(propertyReference0Impl5);
        PropertyReference0Impl propertyReference0Impl6 = new PropertyReference0Impl(C671060QDt.class, "REVENUE_LUCKY_BOX_SERVICE_SCHEMA", "getREVENUE_LUCKY_BOX_SERVICE_SCHEMA()Ljava/lang/String;", 1);
        Reflection.property0(propertyReference0Impl6);
        PropertyReference0Impl propertyReference0Impl7 = new PropertyReference0Impl(C671060QDt.class, "REVENUE_DYNAMIC_SWITCHES", "getREVENUE_DYNAMIC_SWITCHES()Lcom/bytedance/android/live/revenue/common/settings/RevenueDynamicSwitches;", 1);
        Reflection.property0(propertyReference0Impl7);
        KProperty<?>[] kPropertyArr = {propertyReference0Impl, propertyReference0Impl2, propertyReference0Impl3, propertyReference0Impl4, propertyReference0Impl5, propertyReference0Impl6, propertyReference0Impl7};
        LIZ = kPropertyArr;
        Boolean bool = Boolean.TRUE;
        Class cls = Boolean.TYPE;
        C0Q60 c0q60 = new C0Q60("live_media_spilt_mode_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZIZ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        C0Q60 c0q602 = new C0Q60("local_test_use_online_gecko", Boolean.FALSE, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
        Float fValueOf = Float.valueOf(7.5f);
        Class cls2 = Float.TYPE;
        C0Q60 c0q603 = new C0Q60("live_device_model_record_score", fValueOf, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        LIZLLL = UltraSettingsManager.LIZ().LIZ(c0q603.LIZ, c0q603.LIZIZ, c0q603.LIZJ, c0q603.LIZLLL, kPropertyArr[2]);
        C0Q60 c0q604 = new C0Q60("live_device_model_overall_score", fValueOf, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        LJ = UltraSettingsManager.LIZ().LIZ(c0q604.LIZ, c0q604.LIZIZ, c0q604.LIZJ, c0q604.LIZLLL, kPropertyArr[3]);
        C0Q60 c0q605 = new C0Q60("revenue_migrate_anniex", new C1651670syQ(), TypesJVMKt.getJavaType(Reflection.typeOf(C1651670syQ.class)), false);
        LJFF = UltraSettingsManager.LIZ().LIZ(c0q605.LIZ, c0q605.LIZIZ, c0q605.LIZJ, c0q605.LIZLLL, kPropertyArr[4]);
        C0Q60 c0q606 = new C0Q60("revenue_lucky_box_service_schema", "https://10.79.163.16:8787/services/main.js", TypesJVMKt.getJavaType(Reflection.typeOf(String.class)), false);
        LJI = UltraSettingsManager.LIZ().LIZ(c0q606.LIZ, c0q606.LIZIZ, c0q606.LIZJ, c0q606.LIZLLL, kPropertyArr[5]);
        C0Q60 c0q607 = new C0Q60("revenue_dynamic_switches", C21248617yr.LIZLLL(C09W6.class), TypesJVMKt.getJavaType(Reflection.typeOf(C09W6.class)), false);
        LJII = UltraSettingsManager.LIZ().LIZ(c0q607.LIZ, c0q607.LIZIZ, c0q607.LIZJ, c0q607.LIZLLL, kPropertyArr[6]);
    }
}
