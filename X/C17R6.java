package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.17R6, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17R6 {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final ReadOnlyProperty LIZIZ;
    public static final ReadOnlyProperty LIZJ;
    public static final ReadOnlyProperty LIZLLL;
    public static final ReadOnlyProperty LJ;
    public static final ReadOnlyProperty LJFF;

    public static final C17R7 LIZ() {
        return (C17R7) LIZLLL.getValue(null, LIZ[2]);
    }

    public static final C17SN LIZJ() {
        return (C17SN) LIZIZ.getValue(null, LIZ[0]);
    }

    public static final boolean LIZIZ() {
        return ((Boolean) LIZJ.getValue(null, LIZ[1])).booleanValue();
    }

    static {
        PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(C17R6.class, "LIVE_OPEN_AUTHORIZE_CONFIG", "getLIVE_OPEN_AUTHORIZE_CONFIG()Lcom/bytedance/android/live/profit/VcdOpenAuthConfig;", 1);
        Reflection.property0(propertyReference0Impl);
        PropertyReference0Impl propertyReference0Impl2 = new PropertyReference0Impl(C17R6.class, "LIVE_INCENTIVE_TASK_ROLL_BACK", "getLIVE_INCENTIVE_TASK_ROLL_BACK()Z", 1);
        Reflection.property0(propertyReference0Impl2);
        PropertyReference0Impl propertyReference0Impl3 = new PropertyReference0Impl(C17R6.class, "LIVE_AI_OHR_GOLD_COIN_LAYOUT", "getLIVE_AI_OHR_GOLD_COIN_LAYOUT()Lcom/bytedance/android/live/profit/LiveOHRGlodCoinConfig;", 1);
        Reflection.property0(propertyReference0Impl3);
        PropertyReference0Impl propertyReference0Impl4 = new PropertyReference0Impl(C17R6.class, "LIVE_INCENTIVE_BOX_WITH_ANNIEX", "getLIVE_INCENTIVE_BOX_WITH_ANNIEX()Z", 1);
        Reflection.property0(propertyReference0Impl4);
        PropertyReference0Impl propertyReference0Impl5 = new PropertyReference0Impl(C17R6.class, "LIVE_INCENTIVE_BOX_CAN_CLICK", "getLIVE_INCENTIVE_BOX_CAN_CLICK()Z", 1);
        Reflection.property0(propertyReference0Impl5);
        KProperty<?>[] kPropertyArr = {propertyReference0Impl, propertyReference0Impl2, propertyReference0Impl3, propertyReference0Impl4, propertyReference0Impl5};
        LIZ = kPropertyArr;
        C0Q60 c0q60 = new C0Q60("live_open_authorize_config", new C17SN(), TypesJVMKt.getJavaType(Reflection.typeOf(C17SN.class)), false);
        LIZIZ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        Boolean bool = Boolean.FALSE;
        Class cls = Boolean.TYPE;
        C0Q60 c0q602 = new C0Q60("live_incentive_task_roll_back", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
        C0Q60 c0q603 = new C0Q60("live_ai_ohr_glod_coin_layout", new C17R7(), TypesJVMKt.getJavaType(Reflection.typeOf(C17R7.class)), false);
        LIZLLL = UltraSettingsManager.LIZ().LIZ(c0q603.LIZ, c0q603.LIZIZ, c0q603.LIZJ, c0q603.LIZLLL, kPropertyArr[2]);
        C0Q60 c0q604 = new C0Q60("live_incentive_box_with_anniex", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJ = UltraSettingsManager.LIZ().LIZ(c0q604.LIZ, c0q604.LIZIZ, c0q604.LIZJ, c0q604.LIZLLL, kPropertyArr[3]);
        C0Q60 c0q605 = new C0Q60("live_incentive_box_can_click", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJFF = UltraSettingsManager.LIZ().LIZ(c0q605.LIZ, c0q605.LIZIZ, c0q605.LIZJ, c0q605.LIZLLL, kPropertyArr[4]);
    }
}
