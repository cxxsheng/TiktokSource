package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.16yV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20991616yV {
    public static final C20991616yV LIZ;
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

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C20991616yV.class, "anchorLinkMixType", "getAnchorLinkMixType()I", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C20991616yV.class, "linkLiveCoreUpdateSafeEnable", "getLinkLiveCoreUpdateSafeEnable()Z", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C20991616yV.class, "liveLinkScreenRecordVolFix", "getLiveLinkScreenRecordVolFix()Z", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C20991616yV.class, "linkLiveCoreUpdateAfterMixEnable", "getLinkLiveCoreUpdateAfterMixEnable()Z", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C20991616yV.class, "liveMonitorRtcResolutionRedundancyThreshold", "getLiveMonitorRtcResolutionRedundancyThreshold()F", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(C20991616yV.class, "liveLinkAnotherLiveCoreWrite", "getLiveLinkAnotherLiveCoreWrite()Z", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(C20991616yV.class, "liveEnableMixInterceptor", "getLiveEnableMixInterceptor()Z", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(C20991616yV.class, "liveEnableUnMuteAudioByLeave", "getLiveEnableUnMuteAudioByLeave()Z", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(C20991616yV.class, "linkSetVolumeReasonEnable", "getLinkSetVolumeReasonEnable()Z", 0);
        Reflection.property1(propertyReference1Impl9);
        KProperty<?>[] kPropertyArr = {propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9};
        LIZIZ = kPropertyArr;
        LIZ = new C20991616yV();
        C0Q60 c0q60 = new C0Q60("anchor_link_mix_type", -1, TypesJVMKt.getJavaType(Reflection.typeOf(Integer.TYPE)), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        Boolean bool = Boolean.TRUE;
        Class cls = Boolean.TYPE;
        C0Q60 c0q602 = new C0Q60("anchor_link_livecore_update_safe_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZLLL = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
        C0Q60 c0q603 = new C0Q60("live_link_screen_record_vol_fix", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJ = UltraSettingsManager.LIZ().LIZ(c0q603.LIZ, c0q603.LIZIZ, c0q603.LIZJ, c0q603.LIZLLL, kPropertyArr[2]);
        Boolean bool2 = Boolean.FALSE;
        C0Q60 c0q604 = new C0Q60("live_mix_start_success_optimize", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJFF = UltraSettingsManager.LIZ().LIZ(c0q604.LIZ, c0q604.LIZIZ, c0q604.LIZJ, c0q604.LIZLLL, kPropertyArr[3]);
        C0Q60 c0q605 = new C0Q60("live_monitor_rtc_resolutio_redundancy_threshold", Float.valueOf(0.1f), TypesJVMKt.getJavaType(Reflection.typeOf(Float.TYPE)), false);
        LJI = UltraSettingsManager.LIZ().LIZ(c0q605.LIZ, c0q605.LIZIZ, c0q605.LIZJ, c0q605.LIZLLL, kPropertyArr[4]);
        C0Q60 c0q606 = new C0Q60("live_core_another_live_core_write", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJII = UltraSettingsManager.LIZ().LIZ(c0q606.LIZ, c0q606.LIZIZ, c0q606.LIZJ, c0q606.LIZLLL, kPropertyArr[5]);
        C0Q60 c0q607 = new C0Q60("live_mix_interceptor_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJIIIIZZ = UltraSettingsManager.LIZ().LIZ(c0q607.LIZ, c0q607.LIZIZ, c0q607.LIZJ, c0q607.LIZLLL, kPropertyArr[6]);
        C0Q60 c0q608 = new C0Q60("live_unmute_audio_on_leave_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJIIIZ = UltraSettingsManager.LIZ().LIZ(c0q608.LIZ, c0q608.LIZIZ, c0q608.LIZJ, c0q608.LIZLLL, kPropertyArr[7]);
        C0Q60 c0q609 = new C0Q60("link_set_volume_reason_enable", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJIIJ = UltraSettingsManager.LIZ().LIZ(c0q609.LIZ, c0q609.LIZIZ, c0q609.LIZJ, c0q609.LIZLLL, kPropertyArr[8]);
    }
}
