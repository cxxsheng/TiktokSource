package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.16zw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21000516zw {
    public static final C21000516zw LIZ;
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
    public static final ReadOnlyProperty LJIILL;
    public static final ReadOnlyProperty LJIILLIIL;

    public final InterfaceC20998016zX LIZIZ() {
        return (InterfaceC20998016zX) LJIIJJI.getValue(this, LIZIZ[9]);
    }

    public final C17H1 LIZJ() {
        return (C17H1) LJFF.getValue(this, LIZIZ[3]);
    }

    public final InterfaceC20972716vS LJ() {
        return (InterfaceC20972716vS) LJIILLIIL.getValue(this, LIZIZ[14]);
    }

    public final boolean LIZ() {
        return ((Boolean) LJIIJ.getValue(this, LIZIZ[8])).booleanValue();
    }

    public final double LIZLLL() {
        return ((Number) LJIILJJIL.getValue(this, LIZIZ[12])).doubleValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C21000516zw.class, "livePkMixTypeDegradeEnable", "getLivePkMixTypeDegradeEnable()Z", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C21000516zw.class, "pkPushStreamOptEnable", "getPkPushStreamOptEnable()Z", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C21000516zw.class, "multiAnchorDebugEnable", "getMultiAnchorDebugEnable()Z", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C21000516zw.class, "liveLinkDegradeSetting", "getLiveLinkDegradeSetting()Lcom/bytedance/android/live/revlink/impl/config/LinkPerformanceSetting;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C21000516zw.class, "pkSingleViewEnable", "getPkSingleViewEnable()Z", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(C21000516zw.class, "liveMultilinkerDoubleResolutionOptimize", "getLiveMultilinkerDoubleResolutionOptimize()Z", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(C21000516zw.class, "liveMultiAnchorSingleView", "getLiveMultiAnchorSingleView()Z", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(C21000516zw.class, "enableRtcChorusOptimic", "getEnableRtcChorusOptimic()Z", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(C21000516zw.class, "anchorDataHandoverByPkIsStopEngine", "getAnchorDataHandoverByPkIsStopEngine()Z", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(C21000516zw.class, "linkParamsDegrade", "getLinkParamsDegrade()Lcom/bytedance/android/live/revlink/impl/config/LinkPushDegradeSetting;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(C21000516zw.class, "linkParamsAdjust", "getLinkParamsAdjust()Lcom/bytedance/android/live/revlink/impl/config/LinkPushAdjustSetting;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(C21000516zw.class, "livePkEndEnableStreamMixerAnchorSelf", "getLivePkEndEnableStreamMixerAnchorSelf()Z", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(C21000516zw.class, "liveLinkRecordBigSmallRadio", "getLiveLinkRecordBigSmallRadio()D", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(C21000516zw.class, "liveLinkRecordBigSmallOpt", "getLiveLinkRecordBigSmallOpt()Z", 0);
        Reflection.property1(propertyReference1Impl14);
        PropertyReference1Impl propertyReference1Impl15 = new PropertyReference1Impl(C21000516zw.class, "liveRevlinkAudioAbnormalOpt", "getLiveRevlinkAudioAbnormalOpt()Lcom/bytedance/android/live/revlink/impl/settings/live/model/RevlinkAudioAbnormalCheckOptConfig;", 0);
        Reflection.property1(propertyReference1Impl15);
        KProperty<?>[] kPropertyArr = {propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14, propertyReference1Impl15};
        LIZIZ = kPropertyArr;
        LIZ = new C21000516zw();
        Boolean bool = Boolean.TRUE;
        Class cls = Boolean.TYPE;
        C0Q60 c0q60 = new C0Q60("live_pk_mix_type_degrade_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        Boolean bool2 = Boolean.FALSE;
        C0Q60 c0q602 = new C0Q60("pk_push_stream_opt_enable", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZLLL = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
        C0Q60 c0q603 = new C0Q60("multi_anchor_debug_enable", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJ = UltraSettingsManager.LIZ().LIZ(c0q603.LIZ, c0q603.LIZIZ, c0q603.LIZJ, c0q603.LIZLLL, kPropertyArr[2]);
        C0Q60 c0q604 = new C0Q60("live_link_degrade_setting", C21248617yr.LIZLLL(C17H1.class), TypesJVMKt.getJavaType(Reflection.typeOf(C17H1.class)), false);
        LJFF = UltraSettingsManager.LIZ().LIZ(c0q604.LIZ, c0q604.LIZIZ, c0q604.LIZJ, c0q604.LIZLLL, kPropertyArr[3]);
        C0Q60 c0q605 = new C0Q60("pk_single_view_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJI = UltraSettingsManager.LIZ().LIZ(c0q605.LIZ, c0q605.LIZIZ, c0q605.LIZJ, c0q605.LIZLLL, kPropertyArr[4]);
        C0Q60 c0q606 = new C0Q60("live_multilinker_double_resolution_optimize", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJII = UltraSettingsManager.LIZ().LIZ(c0q606.LIZ, c0q606.LIZIZ, c0q606.LIZJ, c0q606.LIZLLL, kPropertyArr[5]);
        C0Q60 c0q607 = new C0Q60("live_multi_anchor_single_view", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJIIIIZZ = UltraSettingsManager.LIZ().LIZ(c0q607.LIZ, c0q607.LIZIZ, c0q607.LIZJ, c0q607.LIZLLL, kPropertyArr[6]);
        C0Q60 c0q608 = new C0Q60("enable_rtc_chorus_optimic", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJIIIZ = UltraSettingsManager.LIZ().LIZ(c0q608.LIZ, c0q608.LIZIZ, c0q608.LIZJ, c0q608.LIZLLL, kPropertyArr[7]);
        C0Q60 c0q609 = new C0Q60("anchor_data_handover_by_pk_is_stopengine", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJIIJ = UltraSettingsManager.LIZ().LIZ(c0q609.LIZ, c0q609.LIZIZ, c0q609.LIZJ, c0q609.LIZLLL, kPropertyArr[8]);
        C0Q60 c0q6010 = new C0Q60("live_link_params_degrade", C21248617yr.LIZLLL(InterfaceC20998016zX.class), TypesJVMKt.getJavaType(Reflection.typeOf(InterfaceC20998016zX.class)), false);
        LJIIJJI = UltraSettingsManager.LIZ().LIZ(c0q6010.LIZ, c0q6010.LIZIZ, c0q6010.LIZJ, c0q6010.LIZLLL, kPropertyArr[9]);
        C0Q60 c0q6011 = new C0Q60("live_revlink_params_adjust", C21248617yr.LIZLLL(InterfaceC20998216zZ.class), TypesJVMKt.getJavaType(Reflection.typeOf(InterfaceC20998216zZ.class)), false);
        LJIIL = UltraSettingsManager.LIZ().LIZ(c0q6011.LIZ, c0q6011.LIZIZ, c0q6011.LIZJ, c0q6011.LIZLLL, kPropertyArr[10]);
        C0Q60 c0q6012 = new C0Q60("live_pk_end_enable_stream_mixer_anchor_self", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJIILIIL = UltraSettingsManager.LIZ().LIZ(c0q6012.LIZ, c0q6012.LIZIZ, c0q6012.LIZJ, c0q6012.LIZLLL, kPropertyArr[11]);
        C0Q60 c0q6013 = new C0Q60("live_link_record_big_small_radio", Double.valueOf(0.24d), TypesJVMKt.getJavaType(Reflection.typeOf(Double.TYPE)), false);
        LJIILJJIL = UltraSettingsManager.LIZ().LIZ(c0q6013.LIZ, c0q6013.LIZIZ, c0q6013.LIZJ, c0q6013.LIZLLL, kPropertyArr[12]);
        C0Q60 c0q6014 = new C0Q60("live_link_record_big_small_opt", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJIILL = UltraSettingsManager.LIZ().LIZ(c0q6014.LIZ, c0q6014.LIZIZ, c0q6014.LIZJ, c0q6014.LIZLLL, kPropertyArr[13]);
        C0Q60 c0q6015 = new C0Q60("live_revlink_audio_abnormal_opt", C21248617yr.LIZLLL(InterfaceC20972716vS.class), TypesJVMKt.getJavaType(Reflection.typeOf(InterfaceC20972716vS.class)), false);
        LJIILLIIL = UltraSettingsManager.LIZ().LIZ(c0q6015.LIZ, c0q6015.LIZIZ, c0q6015.LIZJ, c0q6015.LIZLLL, kPropertyArr[14]);
    }
}
