package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import java.util.HashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0QEb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C671140QEb {
    public static final C671140QEb LIZ;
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

    public final float LIZ() {
        return ((Number) LJFF.getValue(this, LIZIZ[3])).floatValue();
    }

    public final float LIZIZ() {
        return ((Number) LIZJ.getValue(this, LIZIZ[0])).floatValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C671140QEb.class, "pkTopMarginRatio", "getPkTopMarginRatio()F", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C671140QEb.class, "liveStatusBarFixConfigMoveplayer", "getLiveStatusBarFixConfigMoveplayer()Z", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C671140QEb.class, "liveJumpFromLivePlayActivityFalseAsNoTransparent", "getLiveJumpFromLivePlayActivityFalseAsNoTransparent()Z", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C671140QEb.class, "livePcAnchorInteractVideoMarginTop", "getLivePcAnchorInteractVideoMarginTop()F", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C671140QEb.class, "liveWangzheGameLinkMarginTop", "getLiveWangzheGameLinkMarginTop()F", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(C671140QEb.class, "pushSizeMap", "getPushSizeMap()Ljava/util/HashMap;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(C671140QEb.class, "pushStreamSizeOpt", "getPushStreamSizeOpt()Z", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(C671140QEb.class, "liveSystemUiTransparentFixVideoPosition", "getLiveSystemUiTransparentFixVideoPosition()Z", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(C671140QEb.class, "livePlayerLayoutOpt", "getLivePlayerLayoutOpt()Z", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(C671140QEb.class, "liveScreenRecrodJudgeLiveCore", "getLiveScreenRecrodJudgeLiveCore()Z", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(C671140QEb.class, "liveLinkToPKRtcFix", "getLiveLinkToPKRtcFix()Z", 0);
        Reflection.property1(propertyReference1Impl11);
        KProperty<?>[] kPropertyArr = {propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11};
        LIZIZ = kPropertyArr;
        LIZ = new C671140QEb();
        Float fValueOf = Float.valueOf(0.02f);
        Class cls = Float.TYPE;
        C0Q60 c0q60 = new C0Q60("live_pk_top_spacing_ratio_addition", fValueOf, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        Boolean bool = Boolean.FALSE;
        Class cls2 = Boolean.TYPE;
        C0Q60 c0q602 = new C0Q60("live_status_bar_fix_config_moveplayer", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        LIZLLL = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
        Boolean bool2 = Boolean.TRUE;
        C0Q60 c0q603 = new C0Q60("live_jump_from_live_play_activity_false_as_no_transparent", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        LJ = UltraSettingsManager.LIZ().LIZ(c0q603.LIZ, c0q603.LIZIZ, c0q603.LIZJ, c0q603.LIZLLL, kPropertyArr[2]);
        C0Q60 c0q604 = new C0Q60("live_pc_anchor_interact_video_margin_top", Float.valueOf(0.19f), TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJFF = UltraSettingsManager.LIZ().LIZ(c0q604.LIZ, c0q604.LIZIZ, c0q604.LIZJ, c0q604.LIZLLL, kPropertyArr[3]);
        C0Q60 c0q605 = new C0Q60("live_wang_zhe_game_link_margin_top", Float.valueOf(0.16f), TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJI = UltraSettingsManager.LIZ().LIZ(c0q605.LIZ, c0q605.LIZIZ, c0q605.LIZJ, c0q605.LIZLLL, kPropertyArr[4]);
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("1920", "1088"), TuplesKt.to("1280", "720"), TuplesKt.to("960", "544"), TuplesKt.to("864", "480"));
        KTypeProjection.Companion companion = KTypeProjection.Companion;
        C0Q60 c0q606 = new C0Q60("live_push_stream_size_map", mapHashMapOf, TypesJVMKt.getJavaType(Reflection.typeOf(HashMap.class, companion.invariant(Reflection.typeOf(String.class)), companion.invariant(Reflection.typeOf(String.class)))), false);
        LJII = UltraSettingsManager.LIZ().LIZ(c0q606.LIZ, c0q606.LIZIZ, c0q606.LIZJ, c0q606.LIZLLL, kPropertyArr[5]);
        C0Q60 c0q607 = new C0Q60("live_push_stream_size_opt", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        LJIIIIZZ = UltraSettingsManager.LIZ().LIZ(c0q607.LIZ, c0q607.LIZIZ, c0q607.LIZJ, c0q607.LIZLLL, kPropertyArr[6]);
        C0Q60 c0q608 = new C0Q60("live_system_ui_transparent_fix_video_position", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        LJIIIZ = UltraSettingsManager.LIZ().LIZ(c0q608.LIZ, c0q608.LIZIZ, c0q608.LIZJ, c0q608.LIZLLL, kPropertyArr[7]);
        C0Q60 c0q609 = new C0Q60("live_player_layout_opt_v1", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        LJIIJ = UltraSettingsManager.LIZ().LIZ(c0q609.LIZ, c0q609.LIZIZ, c0q609.LIZJ, c0q609.LIZLLL, kPropertyArr[8]);
        C0Q60 c0q6010 = new C0Q60("live_screen_record_judge_live_core_param", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        LJIIJJI = UltraSettingsManager.LIZ().LIZ(c0q6010.LIZ, c0q6010.LIZIZ, c0q6010.LIZJ, c0q6010.LIZLLL, kPropertyArr[9]);
        C0Q60 c0q6011 = new C0Q60("live_link_to_pk_rtc_fix", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        LJIIL = UltraSettingsManager.LIZ().LIZ(c0q6011.LIZ, c0q6011.LIZIZ, c0q6011.LIZJ, c0q6011.LIZLLL, kPropertyArr[10]);
    }
}
