package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.16x1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20982416x1 {
    public static final C20982416x1 LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final ReadOnlyProperty LIZJ;
    public static final ReadOnlyProperty LIZLLL;
    public static final ReadOnlyProperty LJ;
    public static final ReadOnlyProperty LJFF;
    public static final ReadOnlyProperty LJI;
    public static final ReadOnlyProperty LJII;
    public static final ReadOnlyProperty LJIIIIZZ;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C20982416x1.class, "livePkSpeedMatchWaitTime", "getLivePkSpeedMatchWaitTime()I", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C20982416x1.class, "liveRandomPkTitleConfig", "getLiveRandomPkTitleConfig()Lcom/bytedance/android/live/revlink/impl/config/LiveRandomPkTitleConfig;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C20982416x1.class, "liveRandomPkRankPopConfig", "getLiveRandomPkRankPopConfig()Ljava/util/Map;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C20982416x1.class, "liveBrawlPkMatchInterval", "getLiveBrawlPkMatchInterval()J", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C20982416x1.class, "liveBrawlPkInviteInterval", "getLiveBrawlPkInviteInterval()J", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(C20982416x1.class, "liveRandomCheckBackground", "getLiveRandomCheckBackground()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(C20982416x1.class, "linkAutoMatchInviteOpt", "getLinkAutoMatchInviteOpt()Z", 0);
        Reflection.property1(propertyReference1Impl7);
        KProperty<?>[] kPropertyArr = {propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
        LIZIZ = kPropertyArr;
        LIZ = new C20982416x1();
        C0Q60 c0q60 = new C0Q60("live_pk_speed_match_wait_time", 5, TypesJVMKt.getJavaType(Reflection.typeOf(Integer.TYPE)), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        C0Q60 c0q602 = new C0Q60("live_pk_automatch_cancel_panel_paperwriter", C21248617yr.LIZLLL(InterfaceC20983816xF.class), TypesJVMKt.getJavaType(Reflection.typeOf(InterfaceC20983816xF.class)), false);
        LIZLLL = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
        Map mapEmptyMap = MapsKt__MapsKt.emptyMap();
        KTypeProjection.Companion companion = KTypeProjection.Companion;
        C0Q60 c0q603 = new C0Q60("live_pk_random_rank_pop_config", mapEmptyMap, TypesJVMKt.getJavaType(Reflection.typeOf(Map.class, companion.invariant(Reflection.typeOf(Float.TYPE)), companion.invariant(Reflection.typeOf(String.class)))), false);
        LJ = UltraSettingsManager.LIZ().LIZ(c0q603.LIZ, c0q603.LIZIZ, c0q603.LIZJ, c0q603.LIZLLL, kPropertyArr[2]);
        Class cls = Long.TYPE;
        C0Q60 c0q604 = new C0Q60("live_multi_brawl_auto_match_time_interval", 5L, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJFF = UltraSettingsManager.LIZ().LIZ(c0q604.LIZ, c0q604.LIZIZ, c0q604.LIZJ, c0q604.LIZLLL, kPropertyArr[3]);
        C0Q60 c0q605 = new C0Q60("live_multi_brawl_auto_match_invite_time_interval", 1L, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJI = UltraSettingsManager.LIZ().LIZ(c0q605.LIZ, c0q605.LIZIZ, c0q605.LIZJ, c0q605.LIZLLL, kPropertyArr[4]);
        C0Q60 c0q606 = new C0Q60("live_random_check_background", "https://lf9-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_img_dialog_plugin_douyin.png", TypesJVMKt.getJavaType(Reflection.typeOf(String.class)), false);
        LJII = UltraSettingsManager.LIZ().LIZ(c0q606.LIZ, c0q606.LIZIZ, c0q606.LIZJ, c0q606.LIZLLL, kPropertyArr[5]);
        C0Q60 c0q607 = new C0Q60("link_auto_match_invite_opt", Boolean.TRUE, TypesJVMKt.getJavaType(Reflection.typeOf(Boolean.TYPE)), true);
        LJIIIIZZ = UltraSettingsManager.LIZ().LIZ(c0q607.LIZ, c0q607.LIZIZ, c0q607.LIZJ, c0q607.LIZLLL, kPropertyArr[6]);
    }
}
