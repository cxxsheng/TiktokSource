package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.16hp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20888216hp {
    public static final C20888216hp LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final ReadOnlyProperty LIZJ;
    public static final ReadOnlyProperty LIZLLL;
    public static final ReadOnlyProperty LJ;
    public static final ReadOnlyProperty LJFF;
    public static final ReadOnlyProperty LJI;
    public static final ReadOnlyProperty LJII;
    public static final ReadOnlyProperty LJIIIIZZ;
    public static final ReadOnlyProperty LJIIIZ;

    public final boolean LIZ() {
        return ((Boolean) LJIIIZ.getValue(this, LIZIZ[7])).booleanValue();
    }

    public final boolean LIZIZ() {
        return ((Boolean) LJFF.getValue(this, LIZIZ[3])).booleanValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C20888216hp.class, "multiLoadRevInP0", "getMultiLoadRevInP0()I", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C20888216hp.class, "multiRevenueLinkWrdsBackup", "getMultiRevenueLinkWrdsBackup()Z", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C20888216hp.class, "multiRevenueLinkEnterCheckThreshold", "getMultiRevenueLinkEnterCheckThreshold()J", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C20888216hp.class, "multiRevenueSuperPreload", "getMultiRevenueSuperPreload()Z", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C20888216hp.class, "multiRevenueDoubleEnterRoomCall", "getMultiRevenueDoubleEnterRoomCall()Z", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(C20888216hp.class, "multiRevenuePreloadDataThreshold", "getMultiRevenuePreloadDataThreshold()J", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(C20888216hp.class, "multiRevenuePkDoubleEnterRoomCall", "getMultiRevenuePkDoubleEnterRoomCall()Z", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(C20888216hp.class, "multiInteractModeChangeSetting", "getMultiInteractModeChangeSetting()Z", 0);
        Reflection.property1(propertyReference1Impl8);
        KProperty<?>[] kPropertyArr = {propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8};
        LIZIZ = kPropertyArr;
        LIZ = new C20888216hp();
        C0Q60 c0q60 = new C0Q60("live_multi_load_rev_in_p0", 0, TypesJVMKt.getJavaType(Reflection.typeOf(Integer.TYPE)), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        Boolean bool = Boolean.FALSE;
        Class cls = Boolean.TYPE;
        C0Q60 c0q602 = new C0Q60("multi_revenue_link_wrds_back_up", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZLLL = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
        Class cls2 = Long.TYPE;
        C0Q60 c0q603 = new C0Q60("multi_revenue_link_enter_check_threshold", 500L, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        LJ = UltraSettingsManager.LIZ().LIZ(c0q603.LIZ, c0q603.LIZIZ, c0q603.LIZJ, c0q603.LIZLLL, kPropertyArr[2]);
        C0Q60 c0q604 = new C0Q60("multi_revenue_super_preload", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJFF = UltraSettingsManager.LIZ().LIZ(c0q604.LIZ, c0q604.LIZIZ, c0q604.LIZJ, c0q604.LIZLLL, kPropertyArr[3]);
        Boolean bool2 = Boolean.TRUE;
        C0Q60 c0q605 = new C0Q60("multi_revenue_double_enter_room_call", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJI = UltraSettingsManager.LIZ().LIZ(c0q605.LIZ, c0q605.LIZIZ, c0q605.LIZJ, c0q605.LIZLLL, kPropertyArr[4]);
        C0Q60 c0q606 = new C0Q60("multi_revenue_preload_data_threshold", Long.valueOf(PageSessionHandleDelay.DEFAULT), TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        LJII = UltraSettingsManager.LIZ().LIZ(c0q606.LIZ, c0q606.LIZIZ, c0q606.LIZJ, c0q606.LIZLLL, kPropertyArr[5]);
        C0Q60 c0q607 = new C0Q60("multi_revenue_pk_double_enter_room_call", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJIIIIZZ = UltraSettingsManager.LIZ().LIZ(c0q607.LIZ, c0q607.LIZIZ, c0q607.LIZJ, c0q607.LIZLLL, kPropertyArr[6]);
        C0Q60 c0q608 = new C0Q60("multi_interact_mode_change_settings", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJIIIZ = UltraSettingsManager.LIZ().LIZ(c0q608.LIZ, c0q608.LIZIZ, c0q608.LIZJ, c0q608.LIZLLL, kPropertyArr[7]);
    }
}
