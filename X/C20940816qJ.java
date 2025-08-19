package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.16qJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20940816qJ {
    public static final C20940816qJ LIZ;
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

    public final boolean LIZ() {
        return ((Boolean) LIZLLL.getValue(this, LIZIZ[1])).booleanValue();
    }

    public final boolean LIZIZ() {
        return ((Boolean) LIZJ.getValue(this, LIZIZ[0])).booleanValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C20940816qJ.class, "liveSEIReplyMsgAck", "getLiveSEIReplyMsgAck()Z", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C20940816qJ.class, "liveEnableRtsLogin", "getLiveEnableRtsLogin()Z", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C20940816qJ.class, "liveResetPkTimerByMsg", "getLiveResetPkTimerByMsg()Z", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C20940816qJ.class, "multiAnchorReplaceFinishToLeave", "getMultiAnchorReplaceFinishToLeave()Z", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C20940816qJ.class, "liveInteractMaxTimeout", "getLiveInteractMaxTimeout()I", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(C20940816qJ.class, "livePkBusinessTimeoutInterval", "getLivePkBusinessTimeoutInterval()J", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(C20940816qJ.class, "livePkHandleRepeatInvite", "getLivePkHandleRepeatInvite()Z", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(C20940816qJ.class, "liveWaitingListMsgUsers", "getLiveWaitingListMsgUsers()Z", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(C20940816qJ.class, "livePkDisableStartLimit", "getLivePkDisableStartLimit()Z", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(C20940816qJ.class, "livePkInviteConfig", "getLivePkInviteConfig()Lcom/bytedance/android/live/revlink/impl/config/LivePkInviteConfig;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(C20940816qJ.class, "pkTestTime", "getPkTestTime()Z", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(C20940816qJ.class, "liveAnchorLinkPkAutoRefuseFallback", "getLiveAnchorLinkPkAutoRefuseFallback()Z", 0);
        Reflection.property1(propertyReference1Impl12);
        KProperty<?>[] kPropertyArr = {propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12};
        LIZIZ = kPropertyArr;
        LIZ = new C20940816qJ();
        Boolean bool = Boolean.FALSE;
        Class cls = Boolean.TYPE;
        C0Q60 c0q60 = new C0Q60("live_sei_reply_message_ack", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), true);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        Boolean bool2 = Boolean.TRUE;
        C0Q60 c0q602 = new C0Q60("live_enable_rts_login", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), true);
        LIZLLL = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
        C0Q60 c0q603 = new C0Q60("live_reset_pk_timer_by_msg", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), true);
        LJ = UltraSettingsManager.LIZ().LIZ(c0q603.LIZ, c0q603.LIZIZ, c0q603.LIZJ, c0q603.LIZLLL, kPropertyArr[2]);
        C0Q60 c0q604 = new C0Q60("multi_anchor_replace_finish_to_leave", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJFF = UltraSettingsManager.LIZ().LIZ(c0q604.LIZ, c0q604.LIZIZ, c0q604.LIZJ, c0q604.LIZLLL, kPropertyArr[3]);
        C0Q60 c0q605 = new C0Q60("live_pk_connect_timeout_interval", 20, TypesJVMKt.getJavaType(Reflection.typeOf(Integer.TYPE)), false);
        LJI = UltraSettingsManager.LIZ().LIZ(c0q605.LIZ, c0q605.LIZIZ, c0q605.LIZJ, c0q605.LIZLLL, kPropertyArr[4]);
        C0Q60 c0q606 = new C0Q60("live_pk_business_timeout_interval", 15L, TypesJVMKt.getJavaType(Reflection.typeOf(Long.TYPE)), false);
        LJII = UltraSettingsManager.LIZ().LIZ(c0q606.LIZ, c0q606.LIZIZ, c0q606.LIZJ, c0q606.LIZLLL, kPropertyArr[5]);
        C0Q60 c0q607 = new C0Q60("live_pk_handle_repeat_invite", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJIIIIZZ = UltraSettingsManager.LIZ().LIZ(c0q607.LIZ, c0q607.LIZIZ, c0q607.LIZJ, c0q607.LIZLLL, kPropertyArr[6]);
        C0Q60 c0q608 = new C0Q60("live_waiting_list_msg_users", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), true);
        LJIIIZ = UltraSettingsManager.LIZ().LIZ(c0q608.LIZ, c0q608.LIZIZ, c0q608.LIZJ, c0q608.LIZLLL, kPropertyArr[7]);
        C0Q60 c0q609 = new C0Q60("live_pk_disable_start_limit", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), true);
        LJIIJ = UltraSettingsManager.LIZ().LIZ(c0q609.LIZ, c0q609.LIZIZ, c0q609.LIZJ, c0q609.LIZLLL, kPropertyArr[8]);
        C0Q60 c0q6010 = new C0Q60("live_pk_frequency_control", C21248617yr.LIZLLL(C173V.class), TypesJVMKt.getJavaType(Reflection.typeOf(C173V.class)), false);
        LJIIJJI = UltraSettingsManager.LIZ().LIZ(c0q6010.LIZ, c0q6010.LIZIZ, c0q6010.LIZJ, c0q6010.LIZLLL, kPropertyArr[9]);
        C0Q60 c0q6011 = new C0Q60("pk_test_time", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJIIL = UltraSettingsManager.LIZ().LIZ(c0q6011.LIZ, c0q6011.LIZIZ, c0q6011.LIZJ, c0q6011.LIZLLL, kPropertyArr[10]);
        C0Q60 c0q6012 = new C0Q60("live_anchor_link_pk_auto_refuse_fallback", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJIILIIL = UltraSettingsManager.LIZ().LIZ(c0q6012.LIZ, c0q6012.LIZIZ, c0q6012.LIZJ, c0q6012.LIZLLL, kPropertyArr[11]);
    }
}
