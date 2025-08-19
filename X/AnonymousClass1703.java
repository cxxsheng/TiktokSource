package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.1703, reason: invalid class name */
/* loaded from: classes39.dex */
public final class AnonymousClass1703 {
    public static final AnonymousClass1703 LIZ;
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
        return ((Boolean) LJIIJ.getValue(this, LIZIZ[8])).booleanValue();
    }

    public final boolean LIZIZ() {
        return ((Boolean) LJI.getValue(this, LIZIZ[4])).booleanValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AnonymousClass1703.class, "livePkFeedEggsDebug", "getLivePkFeedEggsDebug()Z", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AnonymousClass1703.class, "livePkFeedEggsEnterDebug", "getLivePkFeedEggsEnterDebug()I", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AnonymousClass1703.class, "liveVideoLayoutOptValue", "getLiveVideoLayoutOptValue()I", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(AnonymousClass1703.class, "livePkFeedObserveMessageOpt", "getLivePkFeedObserveMessageOpt()Z", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(AnonymousClass1703.class, "pkPreviewOpt", "getPkPreviewOpt()Z", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(AnonymousClass1703.class, "livePlayerRevSmoothEnterRoom", "getLivePlayerRevSmoothEnterRoom()Lcom/bytedance/android/livesdk/model/RevLivePlayerRevSmoothEnterRoomConfig;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(AnonymousClass1703.class, "liveMultiPreviewEnable", "getLiveMultiPreviewEnable()Z", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(AnonymousClass1703.class, "multiFeedViewNew", "getMultiFeedViewNew()Z", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(AnonymousClass1703.class, "feedStallOpt", "getFeedStallOpt()Z", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(AnonymousClass1703.class, "feedPkBgEnable", "getFeedPkBgEnable()Z", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(AnonymousClass1703.class, "screenRecordPlayerFix", "getScreenRecordPlayerFix()Z", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(AnonymousClass1703.class, "liveMultiFeedANRFixFallback", "getLiveMultiFeedANRFixFallback()Z", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(AnonymousClass1703.class, "liveMultiFeedContainerHeightFix", "getLiveMultiFeedContainerHeightFix()Z", 0);
        Reflection.property1(propertyReference1Impl13);
        KProperty<?>[] kPropertyArr = {propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13};
        LIZIZ = kPropertyArr;
        LIZ = new AnonymousClass1703();
        Boolean bool = Boolean.FALSE;
        Class cls = Boolean.TYPE;
        C0Q60 c0q60 = new C0Q60("live_pk_feed_eggs_debug", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        Class cls2 = Integer.TYPE;
        C0Q60 c0q602 = new C0Q60("live_pk_feed_eggs_enter_debug", 0, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        LIZLLL = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
        C0Q60 c0q603 = new C0Q60("live_video_layout_optimize_value", 124, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        LJ = UltraSettingsManager.LIZ().LIZ(c0q603.LIZ, c0q603.LIZIZ, c0q603.LIZJ, c0q603.LIZLLL, kPropertyArr[2]);
        Boolean bool2 = Boolean.TRUE;
        C0Q60 c0q604 = new C0Q60("live_pk_feed_observe_message_opt", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJFF = UltraSettingsManager.LIZ().LIZ(c0q604.LIZ, c0q604.LIZIZ, c0q604.LIZJ, c0q604.LIZLLL, kPropertyArr[3]);
        C0Q60 c0q605 = new C0Q60("pk_preview_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJI = UltraSettingsManager.LIZ().LIZ(c0q605.LIZ, c0q605.LIZIZ, c0q605.LIZJ, c0q605.LIZLLL, kPropertyArr[4]);
        C0Q60 c0q606 = new C0Q60("live_player_rev_smooth_enter_room", C21248617yr.LIZLLL(InterfaceC20884116hA.class), TypesJVMKt.getJavaType(Reflection.typeOf(InterfaceC20884116hA.class)), false);
        LJII = UltraSettingsManager.LIZ().LIZ(c0q606.LIZ, c0q606.LIZIZ, c0q606.LIZJ, c0q606.LIZLLL, kPropertyArr[5]);
        C0Q60 c0q607 = new C0Q60("live_multi_preview_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJIIIIZZ = UltraSettingsManager.LIZ().LIZ(c0q607.LIZ, c0q607.LIZIZ, c0q607.LIZJ, c0q607.LIZLLL, kPropertyArr[6]);
        C0Q60 c0q608 = new C0Q60("multi_feedview_new", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJIIIZ = UltraSettingsManager.LIZ().LIZ(c0q608.LIZ, c0q608.LIZIZ, c0q608.LIZJ, c0q608.LIZLLL, kPropertyArr[7]);
        C0Q60 c0q609 = new C0Q60("live_link_feed_stall_opt", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJIIJ = UltraSettingsManager.LIZ().LIZ(c0q609.LIZ, c0q609.LIZIZ, c0q609.LIZJ, c0q609.LIZLLL, kPropertyArr[8]);
        C0Q60 c0q6010 = new C0Q60("live_link_feed_pk_bg_enable", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJIIJJI = UltraSettingsManager.LIZ().LIZ(c0q6010.LIZ, c0q6010.LIZIZ, c0q6010.LIZJ, c0q6010.LIZLLL, kPropertyArr[9]);
        C0Q60 c0q6011 = new C0Q60("live_player_feed_judge_fix", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJIIL = UltraSettingsManager.LIZ().LIZ(c0q6011.LIZ, c0q6011.LIZIZ, c0q6011.LIZJ, c0q6011.LIZLLL, kPropertyArr[10]);
        C0Q60 c0q6012 = new C0Q60("live_multi_feed_anr_fix_fallback", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJIILIIL = UltraSettingsManager.LIZ().LIZ(c0q6012.LIZ, c0q6012.LIZIZ, c0q6012.LIZJ, c0q6012.LIZLLL, kPropertyArr[11]);
        C0Q60 c0q6013 = new C0Q60("live_multi_feed_container_height_fix", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJIILJJIL = UltraSettingsManager.LIZ().LIZ(c0q6013.LIZ, c0q6013.LIZIZ, c0q6013.LIZJ, c0q6013.LIZLLL, kPropertyArr[12]);
    }
}
