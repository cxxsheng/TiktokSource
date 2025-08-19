package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.1702, reason: invalid class name */
/* loaded from: classes39.dex */
public final class AnonymousClass1702 {
    public static final AnonymousClass1702 LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final ReadOnlyProperty LIZJ;
    public static final ReadOnlyProperty LIZLLL;
    public static final ReadOnlyProperty LJ;
    public static final ReadOnlyProperty LJFF;
    public static final ReadOnlyProperty LJI;
    public static final ReadOnlyProperty LJII;
    public static final ReadOnlyProperty LJIIIIZZ;
    public static final ReadOnlyProperty LJIIIZ;
    public static final ReadOnlyProperty LJIIJ;
    public static final ReadOnlyProperty LJIIJJI;
    public static final ReadOnlyProperty LJIIL;

    public final C171P LIZ() {
        return (C171P) LIZJ.getValue(this, LIZIZ[0]);
    }

    public final boolean LIZIZ() {
        return ((Boolean) LJI.getValue(this, LIZIZ[4])).booleanValue();
    }

    public final boolean LIZJ() {
        return ((Boolean) LJIIIIZZ.getValue(this, LIZIZ[6])).booleanValue();
    }

    public final boolean LIZLLL() {
        return ((Boolean) LJIIJJI.getValue(this, LIZIZ[9])).booleanValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AnonymousClass1702.class, "config", "getConfig()Lcom/bytedance/android/live/revlink/impl/settings/dynamic/MultiDynamicConfig;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AnonymousClass1702.class, "liveMultiDelayWidget", "getLiveMultiDelayWidget()Z", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AnonymousClass1702.class, "liveMultiLoadPVEBar", "getLiveMultiLoadPVEBar()Z", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(AnonymousClass1702.class, "liveMultiDynamicMeasureOpt", "getLiveMultiDynamicMeasureOpt()Z", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(AnonymousClass1702.class, "liveMultiDynamicMeasureOptV2", "getLiveMultiDynamicMeasureOptV2()Z", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(AnonymousClass1702.class, "liveMultiFeedMeasureOpt", "getLiveMultiFeedMeasureOpt()Z", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(AnonymousClass1702.class, "liveMultiEventOpt", "getLiveMultiEventOpt()Z", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(AnonymousClass1702.class, "liveMultiEmptyEventOpt", "getLiveMultiEmptyEventOpt()Z", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(AnonymousClass1702.class, "liveLinkTimeEventOpt", "getLiveLinkTimeEventOpt()I", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(AnonymousClass1702.class, "liveMultiFeedJsbOpt", "getLiveMultiFeedJsbOpt()Z", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(AnonymousClass1702.class, "liveMultiDynamicHarmonyUrl", "getLiveMultiDynamicHarmonyUrl()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl11);
        KProperty<?>[] kPropertyArr = {propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11};
        LIZIZ = kPropertyArr;
        LIZ = new AnonymousClass1702();
        C0Q60 c0q60 = new C0Q60("live_multi_dynamic_config", C21248617yr.LIZLLL(C171P.class), TypesJVMKt.getJavaType(Reflection.typeOf(C171P.class)), true);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        Boolean bool = Boolean.FALSE;
        Class cls = Boolean.TYPE;
        C0Q60 c0q602 = new C0Q60("live_multi_delay_widget", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZLLL = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
        Boolean bool2 = Boolean.TRUE;
        C0Q60 c0q603 = new C0Q60("live_multi_load_pve_bar", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJ = UltraSettingsManager.LIZ().LIZ(c0q603.LIZ, c0q603.LIZIZ, c0q603.LIZJ, c0q603.LIZLLL, kPropertyArr[2]);
        C0Q60 c0q604 = new C0Q60("live_multi_dynamic_measure_opt", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJFF = UltraSettingsManager.LIZ().LIZ(c0q604.LIZ, c0q604.LIZIZ, c0q604.LIZJ, c0q604.LIZLLL, kPropertyArr[3]);
        C0Q60 c0q605 = new C0Q60("live_multi_dynamic_measure_opt_v2", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJI = UltraSettingsManager.LIZ().LIZ(c0q605.LIZ, c0q605.LIZIZ, c0q605.LIZJ, c0q605.LIZLLL, kPropertyArr[4]);
        C0Q60 c0q606 = new C0Q60("live_multi_feed_measure_opt", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJII = UltraSettingsManager.LIZ().LIZ(c0q606.LIZ, c0q606.LIZIZ, c0q606.LIZJ, c0q606.LIZLLL, kPropertyArr[5]);
        C0Q60 c0q607 = new C0Q60("live_multi_event_opt", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJIIIIZZ = UltraSettingsManager.LIZ().LIZ(c0q607.LIZ, c0q607.LIZIZ, c0q607.LIZJ, c0q607.LIZLLL, kPropertyArr[6]);
        C0Q60 c0q608 = new C0Q60("live_multi_empty_event_opt", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJIIIZ = UltraSettingsManager.LIZ().LIZ(c0q608.LIZ, c0q608.LIZIZ, c0q608.LIZJ, c0q608.LIZLLL, kPropertyArr[7]);
        C0Q60 c0q609 = new C0Q60("live_link_time_event_opt", 0, TypesJVMKt.getJavaType(Reflection.typeOf(Integer.TYPE)), false);
        LJIIJ = UltraSettingsManager.LIZ().LIZ(c0q609.LIZ, c0q609.LIZIZ, c0q609.LIZJ, c0q609.LIZLLL, kPropertyArr[8]);
        C0Q60 c0q6010 = new C0Q60("live_multi_feed_event_opt", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJIIJJI = UltraSettingsManager.LIZ().LIZ(c0q6010.LIZ, c0q6010.LIZIZ, c0q6010.LIZJ, c0q6010.LIZLLL, kPropertyArr[9]);
        C0Q60 c0q6011 = new C0Q60("live_multi_dynamic_harmony_url", C170I.LIZJ, TypesJVMKt.getJavaType(Reflection.typeOf(String.class)), false);
        LJIIL = UltraSettingsManager.LIZ().LIZ(c0q6011.LIZ, c0q6011.LIZIZ, c0q6011.LIZJ, c0q6011.LIZLLL, kPropertyArr[10]);
    }
}
