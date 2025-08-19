package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.17bj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21105217bj {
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

    public static final C19911212od LIZ() {
        return (C19911212od) LIZIZ.getValue(null, LIZ[0]);
    }

    static {
        PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(C21105217bj.class, "LIVE_WALLET_OPEN_CJ_COUNTER_OPT_CONFIG", "getLIVE_WALLET_OPEN_CJ_COUNTER_OPT_CONFIG()Lcom/bytedance/android/live/recharge/util/RechargeCounterOptConfig;", 1);
        Reflection.property0(propertyReference0Impl);
        PropertyReference0Impl propertyReference0Impl2 = new PropertyReference0Impl(C21105217bj.class, "LIVE_RECHARGE_RECOMMEND_DIALOG_URL", "getLIVE_RECHARGE_RECOMMEND_DIALOG_URL()Ljava/lang/String;", 1);
        Reflection.property0(propertyReference0Impl2);
        PropertyReference0Impl propertyReference0Impl3 = new PropertyReference0Impl(C21105217bj.class, "H5_DIALOG_EXCHANGE", "getH5_DIALOG_EXCHANGE()Ljava/lang/String;", 1);
        Reflection.property0(propertyReference0Impl3);
        PropertyReference0Impl propertyReference0Impl4 = new PropertyReference0Impl(C21105217bj.class, "LIVE_DISABLE_OLD_CONTAINER_RECHARGE", "getLIVE_DISABLE_OLD_CONTAINER_RECHARGE()Z", 1);
        Reflection.property0(propertyReference0Impl4);
        PropertyReference0Impl propertyReference0Impl5 = new PropertyReference0Impl(C21105217bj.class, "RECHARGE_PANEL_ADAPT_FOLD_SCREEN", "getRECHARGE_PANEL_ADAPT_FOLD_SCREEN()Z", 1);
        Reflection.property0(propertyReference0Impl5);
        PropertyReference0Impl propertyReference0Impl6 = new PropertyReference0Impl(C21105217bj.class, "LIVE_DIAMOND_NOTICE_CONFIG", "getLIVE_DIAMOND_NOTICE_CONFIG()Lcom/bytedance/android/live/recharge/model/RechargeNoticeConfig;", 1);
        Reflection.property0(propertyReference0Impl6);
        PropertyReference0Impl propertyReference0Impl7 = new PropertyReference0Impl(C21105217bj.class, "LIVE_COUPON_LIST_SCHEMA", "getLIVE_COUPON_LIST_SCHEMA()Ljava/lang/String;", 1);
        Reflection.property0(propertyReference0Impl7);
        PropertyReference0Impl propertyReference0Impl8 = new PropertyReference0Impl(C21105217bj.class, "LIVE_RECHARGE_FAIL_SERVER_EXCEPTION_CODE_LIST", "getLIVE_RECHARGE_FAIL_SERVER_EXCEPTION_CODE_LIST()Ljava/util/List;", 1);
        Reflection.property0(propertyReference0Impl8);
        PropertyReference0Impl propertyReference0Impl9 = new PropertyReference0Impl(C21105217bj.class, "LIVE_RECHARGE_SECURITY_CONFIRM_RETRY_BEHAVIOR", "getLIVE_RECHARGE_SECURITY_CONFIRM_RETRY_BEHAVIOR()I", 1);
        Reflection.property0(propertyReference0Impl9);
        KProperty<?>[] kPropertyArr = {propertyReference0Impl, propertyReference0Impl2, propertyReference0Impl3, propertyReference0Impl4, propertyReference0Impl5, propertyReference0Impl6, propertyReference0Impl7, propertyReference0Impl8, propertyReference0Impl9};
        LIZ = kPropertyArr;
        C0Q60 c0q60 = new C0Q60("live_wallet_open_cj_counter_opt", new C19911212od(false, 0), TypesJVMKt.getJavaType(Reflection.typeOf(C19911212od.class)), false);
        LIZIZ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        String str = "";
        C0Q60 c0q602 = new C0Q60("live_recharge_recommend_dialog_url", "", TypesJVMKt.getJavaType(Reflection.typeOf(String.class)), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
        if (C1641000shD.LIZ()) {
            str = "sslocal://webcast_webview?type=popup&gravity=bottom&height=260&status_bar_color=white&url=https%3A%2F%2Fwebcast.amemv.com%2Ffalcon%2Fwebcast_douyin%2Fpage%2Fwallet%2Fincome_2_diamond%2Findex.html%3Fhalf_screen%3D1%26request_page%3Dlive_detail";
        }
        C0Q60 c0q603 = new C0Q60("h5_dialog_exchange", str, TypesJVMKt.getJavaType(Reflection.typeOf(String.class)), false);
        LIZLLL = UltraSettingsManager.LIZ().LIZ(c0q603.LIZ, c0q603.LIZIZ, c0q603.LIZJ, c0q603.LIZLLL, kPropertyArr[2]);
        Boolean bool = Boolean.TRUE;
        Class cls = Boolean.TYPE;
        C0Q60 c0q604 = new C0Q60("live_disable_old_container_recharge", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJ = UltraSettingsManager.LIZ().LIZ(c0q604.LIZ, c0q604.LIZIZ, c0q604.LIZJ, c0q604.LIZLLL, kPropertyArr[3]);
        C0Q60 c0q605 = new C0Q60("live_recharge_panel_adapt_fold_screen", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJFF = UltraSettingsManager.LIZ().LIZ(c0q605.LIZ, c0q605.LIZIZ, c0q605.LIZJ, c0q605.LIZLLL, kPropertyArr[4]);
        C0Q60 c0q606 = new C0Q60("live_diamond_notice_config", new C21103017bN(), TypesJVMKt.getJavaType(Reflection.typeOf(C21103017bN.class)), false);
        LJI = UltraSettingsManager.LIZ().LIZ(c0q606.LIZ, c0q606.LIZIZ, c0q606.LIZJ, c0q606.LIZLLL, kPropertyArr[5]);
        C0Q60 c0q607 = new C0Q60("live_coupon_list_schema", "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Fmono%2Flynx%2Fwebcast_native_lynx_wallet_douyin%2Fpages%2Fcoupon_list%2Ftemplate.js&type=popup&gravity=bottom&rate_height=480", TypesJVMKt.getJavaType(Reflection.typeOf(String.class)), false);
        LJII = UltraSettingsManager.LIZ().LIZ(c0q607.LIZ, c0q607.LIZIZ, c0q607.LIZJ, c0q607.LIZLLL, kPropertyArr[6]);
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(4005198);
        KTypeProjection.Companion companion = KTypeProjection.Companion;
        Class cls2 = Integer.TYPE;
        C0Q60 c0q608 = new C0Q60("live_recharge_fail_server_exception_code_list", listListOf, TypesJVMKt.getJavaType(Reflection.typeOf(List.class, companion.invariant(Reflection.typeOf(cls2)))), false);
        LJIIIIZZ = UltraSettingsManager.LIZ().LIZ(c0q608.LIZ, c0q608.LIZIZ, c0q608.LIZJ, c0q608.LIZLLL, kPropertyArr[7]);
        C0Q60 c0q609 = new C0Q60("live_recharge_security_confirm_retry_behavior", 1, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        LJIIIZ = UltraSettingsManager.LIZ().LIZ(c0q609.LIZ, c0q609.LIZIZ, c0q609.LIZJ, c0q609.LIZLLL, kPropertyArr[8]);
    }
}
