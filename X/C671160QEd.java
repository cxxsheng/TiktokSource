package X;

import com.bytedance.android.livesdk.config.KtvAudioVolumeAnimConfig;
import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0QEd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C671160QEd {
    public static final C671160QEd LIZ;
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
    public static final ReadOnlyProperty LJIILIIL;
    public static final ReadOnlyProperty LJIILJJIL;

    public final boolean LIZ() {
        return ((Boolean) LJII.getValue(this, LIZIZ[5])).booleanValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C671160QEd.class, "liveKtvVolumeAnimConfig", "getLiveKtvVolumeAnimConfig()Lcom/bytedance/android/livesdk/config/KtvAudioVolumeAnimConfig;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C671160QEd.class, "liveScreencastLinkMicConfig", "getLiveScreencastLinkMicConfig()Lcom/bytedance/android/livesdk/config/LiveGameLinkMicConfig;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C671160QEd.class, "linkAnimVolumeOpt", "getLinkAnimVolumeOpt()I", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C671160QEd.class, "livePkPrivacyHint", "getLivePkPrivacyHint()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C671160QEd.class, "liveAnchorLinkRevisionSupportSearch", "getLiveAnchorLinkRevisionSupportSearch()I", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(C671160QEd.class, "liveAnchorListPanelPreloadEnable", "getLiveAnchorListPanelPreloadEnable()Z", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(C671160QEd.class, "livePkToolbarRedDotSetting", "getLivePkToolbarRedDotSetting()I", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(C671160QEd.class, "liveScreenLiveSeiUpdate", "getLiveScreenLiveSeiUpdate()Z", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(C671160QEd.class, "livePkLoadOptEnable", "getLivePkLoadOptEnable()Z", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(C671160QEd.class, "anchorSeiUpdateEnable", "getAnchorSeiUpdateEnable()Z", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(C671160QEd.class, "linkSeiUidAudienceShrink", "getLinkSeiUidAudienceShrink()Z", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(C671160QEd.class, "pkTopMarginRatio", "getPkTopMarginRatio()F", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(C671160QEd.class, "supportSearch", "getSupportSearch()Z", 0);
        Reflection.property1(propertyReference1Impl13);
        KProperty<?>[] kPropertyArr = {propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13};
        LIZIZ = kPropertyArr;
        LIZ = new C671160QEd();
        C0Q60 c0q60 = new C0Q60("live_interact_ktv_bigparty_sound_animation_config", new KtvAudioVolumeAnimConfig(), TypesJVMKt.getJavaType(Reflection.typeOf(KtvAudioVolumeAnimConfig.class)), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        C0Q60 c0q602 = new C0Q60("live_screencast_link_mic_config", new C15844062d(), TypesJVMKt.getJavaType(Reflection.typeOf(C15844062d.class)), false);
        LIZLLL = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
        Class cls = Integer.TYPE;
        C0Q60 c0q603 = new C0Q60("live_interact_linkmic_sound_animation_mode", 0, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJ = UltraSettingsManager.LIZ().LIZ(c0q603.LIZ, c0q603.LIZIZ, c0q603.LIZJ, c0q603.LIZLLL, kPropertyArr[2]);
        C0Q60 c0q604 = new C0Q60("live_pk_privacy_hint", "私密账号在%s时，对手直播间的观众可看到你的直播内容", TypesJVMKt.getJavaType(Reflection.typeOf(String.class)), false);
        LJFF = UltraSettingsManager.LIZ().LIZ(c0q604.LIZ, c0q604.LIZIZ, c0q604.LIZJ, c0q604.LIZLLL, kPropertyArr[3]);
        C0Q60 c0q605 = new C0Q60("live_anchor_link_revision_support_search", 0, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJI = UltraSettingsManager.LIZ().LIZ(c0q605.LIZ, c0q605.LIZIZ, c0q605.LIZJ, c0q605.LIZLLL, kPropertyArr[4]);
        Boolean bool = Boolean.TRUE;
        Class cls2 = Boolean.TYPE;
        C0Q60 c0q606 = new C0Q60("live_anchor_list_panel_preload_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        LJII = UltraSettingsManager.LIZ().LIZ(c0q606.LIZ, c0q606.LIZIZ, c0q606.LIZJ, c0q606.LIZLLL, kPropertyArr[5]);
        C0Q60 c0q607 = new C0Q60("live_pk_show_reddot", 0, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJIIIIZZ = UltraSettingsManager.LIZ().LIZ(c0q607.LIZ, c0q607.LIZIZ, c0q607.LIZJ, c0q607.LIZLLL, kPropertyArr[6]);
        C0Q60 c0q608 = new C0Q60("live_screen_live_sei_update", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        LJIIIZ = UltraSettingsManager.LIZ().LIZ(c0q608.LIZ, c0q608.LIZIZ, c0q608.LIZJ, c0q608.LIZLLL, kPropertyArr[7]);
        C0Q60 c0q609 = new C0Q60("live_pk_load_opt_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        LJIIJ = UltraSettingsManager.LIZ().LIZ(c0q609.LIZ, c0q609.LIZIZ, c0q609.LIZJ, c0q609.LIZLLL, kPropertyArr[8]);
        Boolean bool2 = Boolean.FALSE;
        C0Q60 c0q6010 = new C0Q60("anchor_pk_update_enable", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        LJIIJJI = UltraSettingsManager.LIZ().LIZ(c0q6010.LIZ, c0q6010.LIZIZ, c0q6010.LIZJ, c0q6010.LIZLLL, kPropertyArr[9]);
        C0Q60 c0q6011 = new C0Q60("live_intimatechat_sei_fields_simplify_uid", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        LJIIL = UltraSettingsManager.LIZ().LIZ(c0q6011.LIZ, c0q6011.LIZIZ, c0q6011.LIZJ, c0q6011.LIZLLL, kPropertyArr[10]);
        C0Q60 c0q6012 = new C0Q60("live_pk_top_spacing_ratio_addition", Float.valueOf(0.02f), TypesJVMKt.getJavaType(Reflection.typeOf(Float.TYPE)), false);
        LJIILIIL = UltraSettingsManager.LIZ().LIZ(c0q6012.LIZ, c0q6012.LIZIZ, c0q6012.LIZJ, c0q6012.LIZLLL, kPropertyArr[11]);
        C0Q60 c0q6013 = new C0Q60("live_screencast_anchor_link_support_search", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        LJIILJJIL = UltraSettingsManager.LIZ().LIZ(c0q6013.LIZ, c0q6013.LIZIZ, c0q6013.LIZJ, c0q6013.LIZLLL, kPropertyArr[12]);
    }
}
