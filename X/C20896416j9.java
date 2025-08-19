package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.16j9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20896416j9 {
    public static final C20896416j9 LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final ReadOnlyProperty LIZJ;
    public static final ReadOnlyProperty LIZLLL;
    public static final ReadOnlyProperty LJ;
    public static final ReadOnlyProperty LJFF;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C20896416j9.class, "livePkAudienceScoreFilter", "getLivePkAudienceScoreFilter()Z", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C20896416j9.class, "livePkReplyMessageCache", "getLivePkReplyMessageCache()Z", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C20896416j9.class, "livePkInviteTimerInterval", "getLivePkInviteTimerInterval()J", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C20896416j9.class, "livePkInviteMsgAtLeastAvailableTime", "getLivePkInviteMsgAtLeastAvailableTime()J", 0);
        Reflection.property1(propertyReference1Impl4);
        KProperty<?>[] kPropertyArr = {propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
        LIZIZ = kPropertyArr;
        LIZ = new C20896416j9();
        Boolean bool = Boolean.TRUE;
        Class cls = Boolean.TYPE;
        C0Q60 c0q60 = new C0Q60("live_pk_audience_score_message_filter", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        C0Q60 c0q602 = new C0Q60("live_pk_reply_message_cache", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZLLL = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
        Class cls2 = Long.TYPE;
        C0Q60 c0q603 = new C0Q60("live_pk_invite_timer_interval", 25L, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        LJ = UltraSettingsManager.LIZ().LIZ(c0q603.LIZ, c0q603.LIZIZ, c0q603.LIZJ, c0q603.LIZLLL, kPropertyArr[2]);
        C0Q60 c0q604 = new C0Q60("live_pk_invite_msg_at_least_available_time", 5L, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        LJFF = UltraSettingsManager.LIZ().LIZ(c0q604.LIZ, c0q604.LIZIZ, c0q604.LIZJ, c0q604.LIZLLL, kPropertyArr[3]);
    }
}
