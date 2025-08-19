package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.17QK, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17QK {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final ReadOnlyProperty LIZIZ;
    public static final ReadOnlyProperty LIZJ;
    public static final ReadOnlyProperty LIZLLL;
    public static final ReadOnlyProperty LJ;
    public static final ReadOnlyProperty LJFF;
    public static final ReadOnlyProperty LJI;

    static {
        PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(C17QK.class, "LIVE_TASK_PANEL_DAILY_LIMIT_ENABLE", "getLIVE_TASK_PANEL_DAILY_LIMIT_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl);
        PropertyReference0Impl propertyReference0Impl2 = new PropertyReference0Impl(C17QK.class, "LIVE_TASK_PANEL_LIFETIME_LIMIT_ENABLE", "getLIVE_TASK_PANEL_LIFETIME_LIMIT_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl2);
        PropertyReference0Impl propertyReference0Impl3 = new PropertyReference0Impl(C17QK.class, "LIVE_TASK_API_PRELOAD_CONFIG", "getLIVE_TASK_API_PRELOAD_CONFIG()Lcom/bytedance/android/live/profit/taskcenter/preload/PreloadSettingConfig;", 1);
        Reflection.property0(propertyReference0Impl3);
        PropertyReference0Impl propertyReference0Impl4 = new PropertyReference0Impl(C17QK.class, "LIVE_TASK_PANEL_READY_TIMEOUT", "getLIVE_TASK_PANEL_READY_TIMEOUT()J", 1);
        Reflection.property0(propertyReference0Impl4);
        PropertyReference0Impl propertyReference0Impl5 = new PropertyReference0Impl(C17QK.class, "LIVE_PANEL_FLEXIBLY_LOWER_FREQ", "getLIVE_PANEL_FLEXIBLY_LOWER_FREQ()Lcom/bytedance/android/live/profit/taskcenter/FlexiblyLowerFreqConfig;", 1);
        Reflection.property0(propertyReference0Impl5);
        PropertyReference0Impl propertyReference0Impl6 = new PropertyReference0Impl(C17QK.class, "LIVE_INCENTIVE_PANEL_FEEDBACK_OPT", "getLIVE_INCENTIVE_PANEL_FEEDBACK_OPT()Lcom/bytedance/android/live/profit/taskcenter/IncentivePanelFeedbackOptConfig;", 1);
        Reflection.property0(propertyReference0Impl6);
        KProperty<?>[] kPropertyArr = {propertyReference0Impl, propertyReference0Impl2, propertyReference0Impl3, propertyReference0Impl4, propertyReference0Impl5, propertyReference0Impl6};
        LIZ = kPropertyArr;
        Boolean bool = Boolean.TRUE;
        Class cls = Boolean.TYPE;
        C0Q60 c0q60 = new C0Q60("live_task_panel_daily_limit_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZIZ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        C0Q60 c0q602 = new C0Q60("live_task_panel_lifetime_limit_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
        C0Q60 c0q603 = new C0Q60("live_incentive_panel_access_intelligence", new C17QA(), TypesJVMKt.getJavaType(Reflection.typeOf(C17QA.class)), false);
        LIZLLL = UltraSettingsManager.LIZ().LIZ(c0q603.LIZ, c0q603.LIZIZ, c0q603.LIZJ, c0q603.LIZLLL, kPropertyArr[2]);
        C0Q60 c0q604 = new C0Q60("live_task_panel_ready_timeout", 5L, TypesJVMKt.getJavaType(Reflection.typeOf(Long.TYPE)), false);
        LJ = UltraSettingsManager.LIZ().LIZ(c0q604.LIZ, c0q604.LIZIZ, c0q604.LIZJ, c0q604.LIZLLL, kPropertyArr[3]);
        C0Q60 c0q605 = new C0Q60("live_panel_flexibly_lower_freq", new C17QM(), TypesJVMKt.getJavaType(Reflection.typeOf(C17QM.class)), false);
        LJFF = UltraSettingsManager.LIZ().LIZ(c0q605.LIZ, c0q605.LIZIZ, c0q605.LIZJ, c0q605.LIZLLL, kPropertyArr[4]);
        C0Q60 c0q606 = new C0Q60("live_incentive_panel_feedback_opt", new C17QN(), TypesJVMKt.getJavaType(Reflection.typeOf(C17QN.class)), false);
        LJI = UltraSettingsManager.LIZ().LIZ(c0q606.LIZ, c0q606.LIZIZ, c0q606.LIZJ, c0q606.LIZLLL, kPropertyArr[5]);
    }
}
