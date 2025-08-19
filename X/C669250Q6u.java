package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0Q6u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C669250Q6u {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final ReadOnlyProperty LIZIZ;
    public static final ReadOnlyProperty LIZJ;
    public static final ReadOnlyProperty LIZLLL;
    public static final ReadOnlyProperty LJ;
    public static final ReadOnlyProperty LJFF;
    public static final ReadOnlyProperty LJI;

    static {
        PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(C669250Q6u.class, "LOCAL_TEST_USE_ONLINE_GECKO", "getLOCAL_TEST_USE_ONLINE_GECKO()Z", 1);
        Reflection.property0(propertyReference0Impl);
        PropertyReference0Impl propertyReference0Impl2 = new PropertyReference0Impl(C669250Q6u.class, "PK_TRACE_LOG_ENABLE", "getPK_TRACE_LOG_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl2);
        PropertyReference0Impl propertyReference0Impl3 = new PropertyReference0Impl(C669250Q6u.class, "LIVE_MONITOR_RTC_RESOLUTIO_REDUNDANCY_THRESHOLD", "getLIVE_MONITOR_RTC_RESOLUTIO_REDUNDANCY_THRESHOLD()F", 1);
        Reflection.property0(propertyReference0Impl3);
        PropertyReference0Impl propertyReference0Impl4 = new PropertyReference0Impl(C669250Q6u.class, "MULTI_ANCHOR_CROSS_CHANNEL_CHECK_ENABLE", "getMULTI_ANCHOR_CROSS_CHANNEL_CHECK_ENABLE()I", 1);
        Reflection.property0(propertyReference0Impl4);
        PropertyReference0Impl propertyReference0Impl5 = new PropertyReference0Impl(C669250Q6u.class, "MULTI_ANCHOR_CHANNEL_TIMER", "getMULTI_ANCHOR_CHANNEL_TIMER()I", 1);
        Reflection.property0(propertyReference0Impl5);
        PropertyReference0Impl propertyReference0Impl6 = new PropertyReference0Impl(C669250Q6u.class, "LIVE_PROCESS_YUV_OPT_ENABLE", "getLIVE_PROCESS_YUV_OPT_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl6);
        KProperty<?>[] kPropertyArr = {propertyReference0Impl, propertyReference0Impl2, propertyReference0Impl3, propertyReference0Impl4, propertyReference0Impl5, propertyReference0Impl6};
        LIZ = kPropertyArr;
        Boolean bool = Boolean.FALSE;
        Class cls = Boolean.TYPE;
        C0Q60 c0q60 = new C0Q60("local_test_use_online_gecko", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZIZ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        C0Q60 c0q602 = new C0Q60("pk_trance_log_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
        C0Q60 c0q603 = new C0Q60("live_monitor_rtc_resolutio_redundancy_threshold", Float.valueOf(0.1f), TypesJVMKt.getJavaType(Reflection.typeOf(Float.TYPE)), false);
        LIZLLL = UltraSettingsManager.LIZ().LIZ(c0q603.LIZ, c0q603.LIZIZ, c0q603.LIZJ, c0q603.LIZLLL, kPropertyArr[2]);
        Class cls2 = Integer.TYPE;
        C0Q60 c0q604 = new C0Q60("multi_anchor_cross_channel_check_enable", 0, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        LJ = UltraSettingsManager.LIZ().LIZ(c0q604.LIZ, c0q604.LIZIZ, c0q604.LIZJ, c0q604.LIZLLL, kPropertyArr[3]);
        C0Q60 c0q605 = new C0Q60("multi_anchor_cross_channel_backup_timer_duration", 0, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        LJFF = UltraSettingsManager.LIZ().LIZ(c0q605.LIZ, c0q605.LIZIZ, c0q605.LIZJ, c0q605.LIZLLL, kPropertyArr[4]);
        C0Q60 c0q606 = new C0Q60("live_process_yuv_opt_enable", Boolean.TRUE, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJI = UltraSettingsManager.LIZ().LIZ(c0q606.LIZ, c0q606.LIZIZ, c0q606.LIZJ, c0q606.LIZLLL, kPropertyArr[5]);
    }
}
