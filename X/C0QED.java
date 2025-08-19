package X;

import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.config.KtvSingRankConfig;
import com.bytedance.android.livesdk.config.OtherwiseKt;
import com.bytedance.android.livesdk.config.ThenKt;
import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0QED, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QED {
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
    public static final ReadOnlyProperty LJIIJJI;

    static {
        PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(C0QED.class, "LIVE_USE_VERTICAL_RANK_ENTRANCE", "getLIVE_USE_VERTICAL_RANK_ENTRANCE()Z", 1);
        Reflection.property0(propertyReference0Impl);
        PropertyReference0Impl propertyReference0Impl2 = new PropertyReference0Impl(C0QED.class, "LIVE_HOUR_RANK_ENTRANCE_LYNX_ENABLE", "getLIVE_HOUR_RANK_ENTRANCE_LYNX_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl2);
        PropertyReference0Impl propertyReference0Impl3 = new PropertyReference0Impl(C0QED.class, "LIVE_HOUR_RANK_ENTRANCE_LYNX_SCHEMA", "getLIVE_HOUR_RANK_ENTRANCE_LYNX_SCHEMA()Ljava/lang/String;", 1);
        Reflection.property0(propertyReference0Impl3);
        PropertyReference0Impl propertyReference0Impl4 = new PropertyReference0Impl(C0QED.class, "LIVE_HOUR_RANK_ENTRANCE_AIR_LYNX_SCHEMA", "getLIVE_HOUR_RANK_ENTRANCE_AIR_LYNX_SCHEMA()Ljava/lang/String;", 1);
        Reflection.property0(propertyReference0Impl4);
        PropertyReference0Impl propertyReference0Impl5 = new PropertyReference0Impl(C0QED.class, "LIVE_HOUR_RANK_ENTRANCE_DEGRADE_ENABLE", "getLIVE_HOUR_RANK_ENTRANCE_DEGRADE_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl5);
        PropertyReference0Impl propertyReference0Impl6 = new PropertyReference0Impl(C0QED.class, "LIVE_HOUR_RANK_ENTRANCE_USE_ANNIX", "getLIVE_HOUR_RANK_ENTRANCE_USE_ANNIX()Z", 1);
        Reflection.property0(propertyReference0Impl6);
        PropertyReference0Impl propertyReference0Impl7 = new PropertyReference0Impl(C0QED.class, "LIVE_RANK_SCORE_DEGRADE_CONFIG", "getLIVE_RANK_SCORE_DEGRADE_CONFIG()Lcom/bytedance/android/livesdk/rank/config/RankScoreDegradeConfig;", 1);
        Reflection.property0(propertyReference0Impl7);
        PropertyReference0Impl propertyReference0Impl8 = new PropertyReference0Impl(C0QED.class, "USER_RANK_LYNX_SCHEME", "getUSER_RANK_LYNX_SCHEME()Ljava/lang/String;", 1);
        Reflection.property0(propertyReference0Impl8);
        PropertyReference0Impl propertyReference0Impl9 = new PropertyReference0Impl(C0QED.class, "SAAS_USER_RANK_LYNX_SCHEME", "getSAAS_USER_RANK_LYNX_SCHEME()Ljava/lang/String;", 1);
        Reflection.property0(propertyReference0Impl9);
        PropertyReference0Impl propertyReference0Impl10 = new PropertyReference0Impl(C0QED.class, "LIVE_AUDIENCE_LIST_OPT", "getLIVE_AUDIENCE_LIST_OPT()Lcom/bytedance/android/livesdk/rank/config/LiveAudienceListOptConfig;", 1);
        Reflection.property0(propertyReference0Impl10);
        PropertyReference0Impl propertyReference0Impl11 = new PropertyReference0Impl(C0QED.class, "LIVE_KTV_SINGING_RANK_CONFIG", "getLIVE_KTV_SINGING_RANK_CONFIG()Lcom/bytedance/android/livesdk/config/KtvSingRankConfig;", 1);
        Reflection.property0(propertyReference0Impl11);
        KProperty<?>[] kPropertyArr = {propertyReference0Impl, propertyReference0Impl2, propertyReference0Impl3, propertyReference0Impl4, propertyReference0Impl5, propertyReference0Impl6, propertyReference0Impl7, propertyReference0Impl8, propertyReference0Impl9, propertyReference0Impl10, propertyReference0Impl11};
        LIZ = kPropertyArr;
        Boolean bool = Boolean.TRUE;
        Class cls = Boolean.TYPE;
        C0Q60 c0q60 = new C0Q60("live_use_vertical_rank", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZIZ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        C0Q60 c0q602 = new C0Q60("live_hour_rank_entrance_lynx_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
        boolean z = LiveFlavorUtils.isDouyin;
        C0Q60 c0q603 = new C0Q60("live_hour_rank_entrance_lynx_schema", OtherwiseKt.otherwise(ThenKt.then(Boolean.valueOf(z), "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fwebcast%2Fmono%2Flynx%2Frevenue_rank_list_douyin%2Fpages%2Fhour%2Fentrance%2Ftemplate.js&initialProps=%5B%22setting%3Alive_device_model_overall_score%3Alive_rank_score_degrade_config%22%5D"), "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fwebcast%2Fmono%2Flynx%2Frevenue_rank_list_huoshan%2Fpages%2Fhour%2Fentrance%2Ftemplate.js&initialProps=%5B%22setting%3Alive_device_model_overall_score%3Alive_rank_score_degrade_config%22%5D"), TypesJVMKt.getJavaType(Reflection.typeOf(String.class)), false);
        LIZLLL = UltraSettingsManager.LIZ().LIZ(c0q603.LIZ, c0q603.LIZIZ, c0q603.LIZJ, c0q603.LIZLLL, kPropertyArr[2]);
        C0Q60 c0q604 = new C0Q60("live_hour_rank_entrance_air_lynx_schema", "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fwebcast%2Fmono%2Flynx%2Frevenue_rank_list_douyin%2Fpages%2Fhour%2Fentrance_air%2Ftemplate.js&initialProps=%5B%22setting%3Alive_device_model_overall_score%3Alive_rank_score_degrade_config%22%5D&air_strict_mode=1", TypesJVMKt.getJavaType(Reflection.typeOf(String.class)), false);
        LJ = UltraSettingsManager.LIZ().LIZ(c0q604.LIZ, c0q604.LIZIZ, c0q604.LIZJ, c0q604.LIZLLL, kPropertyArr[3]);
        C0Q60 c0q605 = new C0Q60("live_hour_rank_entrance_degrade_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJFF = UltraSettingsManager.LIZ().LIZ(c0q605.LIZ, c0q605.LIZIZ, c0q605.LIZJ, c0q605.LIZLLL, kPropertyArr[4]);
        Boolean bool2 = Boolean.FALSE;
        C0Q60 c0q606 = new C0Q60("live_hour_rank_entrance_use_annix", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJI = UltraSettingsManager.LIZ().LIZ(c0q606.LIZ, c0q606.LIZIZ, c0q606.LIZJ, c0q606.LIZLLL, kPropertyArr[5]);
        C0Q60 c0q607 = new C0Q60("live_rank_score_degrade_config", new Object() { // from class: X.0QEF

            @SerializedName("enable_high_score_limit")
            public double LIZ = 6.0d;

            @SerializedName("enable_low_score_limit")
            public double LIZIZ;

            @SerializedName("hide_rank_entrance_animation")
            public boolean LIZJ;
        }, TypesJVMKt.getJavaType(Reflection.typeOf(C0QEF.class)), false);
        LJII = UltraSettingsManager.LIZ().LIZ(c0q607.LIZ, c0q607.LIZIZ, c0q607.LIZJ, c0q607.LIZLLL, kPropertyArr[6]);
        C0Q60 c0q608 = new C0Q60("audience_list_lynx_scheme", OtherwiseKt.otherwise(ThenKt.then(Boolean.valueOf(z), "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Fmono%2Flynx%2Fwebcast_native_lynx_douyin%2Fpages%2Faudiencelist%2Ftemplate.js%3FinitialProps%3D%255B%2522current_room%2522%252C%2522current_user%2522%252C%2522linkmic%2522%252C%2522setting%253Alive_audience_list_combine_config%253Alive_audience_list_combine_style%253Alive_anchor_perception_of_fans_badge_enable%253Alive_audience_list_new_rights_config%253Alive_enable_visibility_scope_share%253Alive_anchor_local_badge_enable%2522%255D%26defaultTab%3Dweekrank%26include_offline%3D0&load_taro=0&gravity=bottom&type=popup&lynx_thread=2&window_floating=0&rate_height=450&landscape_custom_width=1&abandon_coordinate=1&enable_lynx_bg=1"), OtherwiseKt.otherwise(ThenKt.then(bool2, "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Fmono%2Flynx%2Fwebcast_native_lynx_huoshan%2Fpages%2Faudiencelist%2Ftemplate.js%3FinitialProps%3D%255B%2522current_room%2522%252C%2522current_user%2522%252C%2522linkmic%2522%252C%2522setting%253Alive_audience_list_combine_config%253Alive_audience_list_combine_style%253Alive_anchor_perception_of_fans_badge_enable%253Alive_audience_list_new_rights_config%253Alive_enable_visibility_scope_share%253Alive_anchor_local_badge_enable%2522%255D%26defaultTab%3Dweekrank%26include_offline%3D0&load_taro=0&gravity=bottom&type=popup&lynx_thread=2&window_floating=0&rate_height=450&landscape_custom_width=1&abandon_coordinate=1&enable_lynx_bg=1"), "")), TypesJVMKt.getJavaType(Reflection.typeOf(String.class)), false);
        LJIIIIZZ = UltraSettingsManager.LIZ().LIZ(c0q608.LIZ, c0q608.LIZIZ, c0q608.LIZJ, c0q608.LIZLLL, kPropertyArr[7]);
        C0Q60 c0q609 = new C0Q60("saas_audience_list_lynx_scheme", "", TypesJVMKt.getJavaType(Reflection.typeOf(String.class)), false);
        LJIIIZ = UltraSettingsManager.LIZ().LIZ(c0q609.LIZ, c0q609.LIZIZ, c0q609.LIZJ, c0q609.LIZLLL, kPropertyArr[8]);
        C0Q60 c0q6010 = new C0Q60("live_audience_list_opt", new C0QEE(), TypesJVMKt.getJavaType(Reflection.typeOf(C0QEE.class)), false);
        LJIIJ = UltraSettingsManager.LIZ().LIZ(c0q6010.LIZ, c0q6010.LIZIZ, c0q6010.LIZJ, c0q6010.LIZLLL, kPropertyArr[9]);
        C0Q60 c0q6011 = new C0Q60("live_ktv_singing_rank_config", new KtvSingRankConfig(), TypesJVMKt.getJavaType(Reflection.typeOf(KtvSingRankConfig.class)), false);
        LJIIJJI = UltraSettingsManager.LIZ().LIZ(c0q6011.LIZ, c0q6011.LIZIZ, c0q6011.LIZJ, c0q6011.LIZLLL, kPropertyArr[10]);
    }
}
