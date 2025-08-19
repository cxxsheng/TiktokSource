package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.14wC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20467714wC {
    public static final C20467714wC LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final ReadOnlyProperty LIZJ;
    public static final ReadOnlyProperty LIZLLL;
    public static final ReadOnlyProperty LJ;
    public static final ReadOnlyProperty LJFF;
    public static final ReadOnlyProperty LJI;

    public final String LIZ() {
        return (String) LJ.getValue(this, LIZIZ[2]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C20467714wC.class, "livePkHybridUrl", "getLivePkHybridUrl()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C20467714wC.class, "livePkTeamTaskOptUrl", "getLivePkTeamTaskOptUrl()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C20467714wC.class, "liveBreakThroughTopBarUrl", "getLiveBreakThroughTopBarUrl()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C20467714wC.class, "livePkBrewHybridUrl", "getLivePkBrewHybridUrl()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C20467714wC.class, "livePkBattlePowerUrl", "getLivePkBattlePowerUrl()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl5);
        KProperty<?>[] kPropertyArr = {propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
        LIZIZ = kPropertyArr;
        LIZ = new C20467714wC();
        C0Q60 c0q60 = new C0Q60("live_pk_hybrid_url", "https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/mono/lynx/revenue_pk_hybrid_douyin/pages/hybrid/template.js", TypesJVMKt.getJavaType(Reflection.typeOf(String.class)), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        C0Q60 c0q602 = new C0Q60("live_pk_team_task_opt_url", "https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/mono/lynx/revenue_pk_hybrid_douyin/pages/team_task/template.js", TypesJVMKt.getJavaType(Reflection.typeOf(String.class)), false);
        LIZLLL = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
        C0Q60 c0q603 = new C0Q60("live_breakthrough_topbar_url", C20936316pa.LIZ("https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/mono/lynx/revenue_pk_hybrid_douyin/pages/break_through_bar/template.js", "https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/mono/lynx/revenue_pk_hybrid_douyin/pages/break_through_bar/template.js", "https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/mono/lynx/revenue_pk_hybrid_saas/pages/break_through_bar/template.js"), TypesJVMKt.getJavaType(Reflection.typeOf(String.class)), false);
        LJ = UltraSettingsManager.LIZ().LIZ(c0q603.LIZ, c0q603.LIZIZ, c0q603.LIZJ, c0q603.LIZLLL, kPropertyArr[2]);
        C0Q60 c0q604 = new C0Q60("live_pk_multi_brew_hybrid_url", "https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/mono/lynx/revenue_pk_panel_lynx_douyin/pages/npk_r_quick/template.js", TypesJVMKt.getJavaType(Reflection.typeOf(String.class)), false);
        LJFF = UltraSettingsManager.LIZ().LIZ(c0q604.LIZ, c0q604.LIZIZ, c0q604.LIZJ, c0q604.LIZLLL, kPropertyArr[3]);
        C0Q60 c0q605 = new C0Q60("live_pk_battle_power_url", C20936316pa.LIZ("https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/mono/lynx/revenue_pk_hybrid_douyin/pages/battle_power/template.js", "https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/mono/lynx/revenue_pk_hybrid_douyin/pages/battle_power/template.js", "https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/mono/lynx/revenue_pk_hybrid_saas/pages/battle_power/template.js"), TypesJVMKt.getJavaType(Reflection.typeOf(String.class)), false);
        LJI = UltraSettingsManager.LIZ().LIZ(c0q605.LIZ, c0q605.LIZIZ, c0q605.LIZJ, c0q605.LIZLLL, kPropertyArr[4]);
    }
}
