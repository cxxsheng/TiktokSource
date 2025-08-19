package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.1704, reason: invalid class name */
/* loaded from: classes39.dex */
public final class AnonymousClass1704 {
    public static final AnonymousClass1704 LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final ReadOnlyProperty LIZJ;
    public static final ReadOnlyProperty LIZLLL;
    public static final ReadOnlyProperty LJ;
    public static final ReadOnlyProperty LJFF;
    public static final ReadOnlyProperty LJI;
    public static final ReadOnlyProperty LJII;

    public final boolean LIZ() {
        return ((Boolean) LJI.getValue(this, LIZIZ[4])).booleanValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AnonymousClass1704.class, "livePkPeakPeriodBeginTime", "getLivePkPeakPeriodBeginTime()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AnonymousClass1704.class, "livePkPeakPeriodEndTime", "getLivePkPeakPeriodEndTime()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AnonymousClass1704.class, "livePkPeakPeriodAdjustDurationTopTip", "getLivePkPeakPeriodAdjustDurationTopTip()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(AnonymousClass1704.class, "livePkPeakPeriodAutoAdjustDurationEnable", "getLivePkPeakPeriodAutoAdjustDurationEnable()Z", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(AnonymousClass1704.class, "livePkPeakPeriodAutoAdjustDurationOnceForAll", "getLivePkPeakPeriodAutoAdjustDurationOnceForAll()Z", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(AnonymousClass1704.class, "livePkDisconnectToastCountControl", "getLivePkDisconnectToastCountControl()I", 0);
        Reflection.property1(propertyReference1Impl6);
        KProperty<?>[] kPropertyArr = {propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
        LIZIZ = kPropertyArr;
        LIZ = new AnonymousClass1704();
        C0Q60 c0q60 = new C0Q60("live_pk_peak_period_begin_time", "20:00:00", TypesJVMKt.getJavaType(Reflection.typeOf(String.class)), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        C0Q60 c0q602 = new C0Q60("live_pk_peak_period_end_time", "22:00:00", TypesJVMKt.getJavaType(Reflection.typeOf(String.class)), false);
        LIZLLL = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
        C0Q60 c0q603 = new C0Q60("live_pk_peak_period_adjust_duration_top_tip", "20~22点仅可PK2次，默认10分钟，可手动改回", TypesJVMKt.getJavaType(Reflection.typeOf(String.class)), false);
        LJ = UltraSettingsManager.LIZ().LIZ(c0q603.LIZ, c0q603.LIZIZ, c0q603.LIZJ, c0q603.LIZLLL, kPropertyArr[2]);
        Boolean bool = Boolean.TRUE;
        Class cls = Boolean.TYPE;
        C0Q60 c0q604 = new C0Q60("live_pk_peak_period_auto_adjust_duration_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJFF = UltraSettingsManager.LIZ().LIZ(c0q604.LIZ, c0q604.LIZIZ, c0q604.LIZJ, c0q604.LIZLLL, kPropertyArr[3]);
        C0Q60 c0q605 = new C0Q60("live_pk_peak_period_auto_adjust_duration_once_for_all", Boolean.FALSE, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJI = UltraSettingsManager.LIZ().LIZ(c0q605.LIZ, c0q605.LIZIZ, c0q605.LIZJ, c0q605.LIZLLL, kPropertyArr[4]);
        C0Q60 c0q606 = new C0Q60("live_pk_disconnect_toast_count_control", 3, TypesJVMKt.getJavaType(Reflection.typeOf(Integer.TYPE)), false);
        LJII = UltraSettingsManager.LIZ().LIZ(c0q606.LIZ, c0q606.LIZIZ, c0q606.LIZJ, c0q606.LIZLLL, kPropertyArr[5]);
    }
}
