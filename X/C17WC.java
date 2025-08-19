package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.17WC, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17WC {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final ReadOnlyProperty LIZIZ;
    public static final ReadOnlyProperty LIZJ;
    public static final ReadOnlyProperty LIZLLL;
    public static final ReadOnlyProperty LJ;
    public static final ReadOnlyProperty LJFF;
    public static final ReadOnlyProperty LJI;
    public static final ReadOnlyProperty LJII;
    public static final ReadOnlyProperty LJIIIIZZ;
    public static final ReadOnlyProperty LJIIIZ;
    public static final ReadOnlyProperty LJIIJ;

    static {
        PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(C17WC.class, "LIVE_GIFT_HARMONY_GIFT_PANEL_CONFIG", "getLIVE_GIFT_HARMONY_GIFT_PANEL_CONFIG()Lcom/bytedance/android/livesdk/gift/platform/core/setting/HarmonyGiftPanelSetting;", 1);
        Reflection.property0(propertyReference0Impl);
        PropertyReference0Impl propertyReference0Impl2 = new PropertyReference0Impl(C17WC.class, "LIVE_GIFT_BUFF_PRE_CHECK", "getLIVE_GIFT_BUFF_PRE_CHECK()Z", 1);
        Reflection.property0(propertyReference0Impl2);
        PropertyReference0Impl propertyReference0Impl3 = new PropertyReference0Impl(C17WC.class, "LIVE_GIFT_SUPPORT_GIFT", "getLIVE_GIFT_SUPPORT_GIFT()Ljava/util/List;", 1);
        Reflection.property0(propertyReference0Impl3);
        PropertyReference0Impl propertyReference0Impl4 = new PropertyReference0Impl(C17WC.class, "LIVE_GIFT_SUPPORT_GIFT_BY_ID", "getLIVE_GIFT_SUPPORT_GIFT_BY_ID()Ljava/util/List;", 1);
        Reflection.property0(propertyReference0Impl4);
        PropertyReference0Impl propertyReference0Impl5 = new PropertyReference0Impl(C17WC.class, "LIVE_HARMONY_GIFT_PANEL_NOT_SHOW_NOW_GIFT_ID", "getLIVE_HARMONY_GIFT_PANEL_NOT_SHOW_NOW_GIFT_ID()Ljava/util/List;", 1);
        Reflection.property0(propertyReference0Impl5);
        PropertyReference0Impl propertyReference0Impl6 = new PropertyReference0Impl(C17WC.class, "LIVE_HARMONY_PREFETCH_GIFT_ASSETS_ID_LIST", "getLIVE_HARMONY_PREFETCH_GIFT_ASSETS_ID_LIST()Ljava/util/List;", 1);
        Reflection.property0(propertyReference0Impl6);
        PropertyReference0Impl propertyReference0Impl7 = new PropertyReference0Impl(C17WC.class, "LIVE_HARMONY_SYNC_ALL_ASSETS", "getLIVE_HARMONY_SYNC_ALL_ASSETS()Z", 1);
        Reflection.property0(propertyReference0Impl7);
        PropertyReference0Impl propertyReference0Impl8 = new PropertyReference0Impl(C17WC.class, "SEND_GIFT_NOTFANS_DIALOG_ISOPEN", "getSEND_GIFT_NOTFANS_DIALOG_ISOPEN()Z", 1);
        Reflection.property0(propertyReference0Impl8);
        PropertyReference0Impl propertyReference0Impl9 = new PropertyReference0Impl(C17WC.class, "LIVE_SEND_LYNX_RED_ENVELOPE_URL", "getLIVE_SEND_LYNX_RED_ENVELOPE_URL()Ljava/lang/String;", 1);
        Reflection.property0(propertyReference0Impl9);
        PropertyReference0Impl propertyReference0Impl10 = new PropertyReference0Impl(C17WC.class, "LIVE_GIFT_ENABLE_PROP", "getLIVE_GIFT_ENABLE_PROP()Z", 1);
        Reflection.property0(propertyReference0Impl10);
        KProperty<?>[] kPropertyArr = {propertyReference0Impl, propertyReference0Impl2, propertyReference0Impl3, propertyReference0Impl4, propertyReference0Impl5, propertyReference0Impl6, propertyReference0Impl7, propertyReference0Impl8, propertyReference0Impl9, propertyReference0Impl10};
        LIZ = kPropertyArr;
        C0Q60 c0q60 = new C0Q60("live_gift_harmony_gift_panel_config", C21248617yr.LIZLLL(InterfaceC21218617u1.class), TypesJVMKt.getJavaType(Reflection.typeOf(InterfaceC21218617u1.class)), false);
        LIZIZ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        Boolean bool = Boolean.TRUE;
        Class cls = Boolean.TYPE;
        C0Q60 c0q602 = new C0Q60("live_gift_harmony_buff_pre_check", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{2, 1, 4, 15, 3});
        KTypeProjection.Companion companion = KTypeProjection.Companion;
        Class cls2 = Integer.TYPE;
        C0Q60 c0q603 = new C0Q60("live_gift_harmony_support_gift", listListOf, TypesJVMKt.getJavaType(Reflection.typeOf(List.class, companion.invariant(Reflection.typeOf(cls2)))), false);
        LIZLLL = UltraSettingsManager.LIZ().LIZ(c0q603.LIZ, c0q603.LIZIZ, c0q603.LIZJ, c0q603.LIZLLL, kPropertyArr[2]);
        C0Q60 c0q604 = new C0Q60("live_gift_harmony_support_gift_by_id", CollectionsKt__CollectionsKt.emptyList(), TypesJVMKt.getJavaType(Reflection.typeOf(List.class, companion.invariant(Reflection.typeOf(Long.TYPE)))), false);
        LJ = UltraSettingsManager.LIZ().LIZ(c0q604.LIZ, c0q604.LIZIZ, c0q604.LIZJ, c0q604.LIZLLL, kPropertyArr[3]);
        C0Q60 c0q605 = new C0Q60("live_harmony_gift_panel_not_show_now_gift_id", CollectionsKt__CollectionsJVMKt.listOf(4353), TypesJVMKt.getJavaType(Reflection.typeOf(List.class, companion.invariant(Reflection.typeOf(cls2)))), false);
        LJFF = UltraSettingsManager.LIZ().LIZ(c0q605.LIZ, c0q605.LIZIZ, c0q605.LIZJ, c0q605.LIZLLL, kPropertyArr[4]);
        C0Q60 c0q606 = new C0Q60("live_harmony_prefetch_gift_assets_id_list", CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{2040, 2059, 2060, 2101, 2102, 2104, 2105, 2184, 2213, 4434, 4445, 4735, 4736, 4737, 4738, 4739, 4740, 4741, 5147}), TypesJVMKt.getJavaType(Reflection.typeOf(List.class, companion.invariant(Reflection.typeOf(cls2)))), false);
        LJI = UltraSettingsManager.LIZ().LIZ(c0q606.LIZ, c0q606.LIZIZ, c0q606.LIZJ, c0q606.LIZLLL, kPropertyArr[5]);
        Boolean bool2 = Boolean.FALSE;
        C0Q60 c0q607 = new C0Q60("live_harmony_sync_all_assets", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJII = UltraSettingsManager.LIZ().LIZ(c0q607.LIZ, c0q607.LIZIZ, c0q607.LIZJ, c0q607.LIZLLL, kPropertyArr[6]);
        C0Q60 c0q608 = new C0Q60("send_gift_notfans_dialog_isopen", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJIIIIZZ = UltraSettingsManager.LIZ().LIZ(c0q608.LIZ, c0q608.LIZIZ, c0q608.LIZJ, c0q608.LIZLLL, kPropertyArr[7]);
        C0Q60 c0q609 = new C0Q60("live_send_lynx_red_envelope_url", "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fwebcast%2Fmono%2Flynx%2Frevenue_short_touch_lynx_douyin%2Fpages%2Fsend_lucky_box%2Ftemplate.js&rate_height=532&type=popup&gravity=bottom&horizontal_width=400&radius=8&web_bg_color=ff161823", TypesJVMKt.getJavaType(Reflection.typeOf(String.class)), true);
        LJIIIZ = UltraSettingsManager.LIZ().LIZ(c0q609.LIZ, c0q609.LIZIZ, c0q609.LIZJ, c0q609.LIZLLL, kPropertyArr[8]);
        C0Q60 c0q6010 = new C0Q60("live_gift_harmony_enable_prop", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJIIJ = UltraSettingsManager.LIZ().LIZ(c0q6010.LIZ, c0q6010.LIZIZ, c0q6010.LIZJ, c0q6010.LIZLLL, kPropertyArr[9]);
    }
}
