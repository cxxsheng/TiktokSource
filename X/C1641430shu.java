package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0shu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1641430shu {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final ReadOnlyProperty LIZIZ;
    public static final ReadOnlyProperty LIZJ;
    public static final ReadOnlyProperty LIZLLL;
    public static final ReadOnlyProperty LJ;

    public static final InterfaceC1641840siZ LIZ() {
        return (InterfaceC1641840siZ) LJ.getValue(null, LIZ[3]);
    }

    public static final boolean LIZIZ() {
        return ((Boolean) LIZIZ.getValue(null, LIZ[0])).booleanValue();
    }

    static {
        PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(C1641430shu.class, "SEND_GIFT_TRACE_LOG_ENABLE", "getSEND_GIFT_TRACE_LOG_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl);
        PropertyReference0Impl propertyReference0Impl2 = new PropertyReference0Impl(C1641430shu.class, "SEND_GIFT_ACTION_TRACE_LOG_ENABLE", "getSEND_GIFT_ACTION_TRACE_LOG_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl2);
        PropertyReference0Impl propertyReference0Impl3 = new PropertyReference0Impl(C1641430shu.class, "RECEIVE_GIFT_TRACE_LOG_ENABLE", "getRECEIVE_GIFT_TRACE_LOG_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl3);
        PropertyReference0Impl propertyReference0Impl4 = new PropertyReference0Impl(C1641430shu.class, "LIVE_GIFT_SEND_PLAY_NOW_CONFIG", "getLIVE_GIFT_SEND_PLAY_NOW_CONFIG()Lcom/bytedance/android/livesdk/gift/configmodel/RevLiveSendGiftPlayNowConfig;", 1);
        Reflection.property0(propertyReference0Impl4);
        KProperty<?>[] kPropertyArr = {propertyReference0Impl, propertyReference0Impl2, propertyReference0Impl3, propertyReference0Impl4};
        LIZ = kPropertyArr;
        Boolean bool = Boolean.TRUE;
        Class cls = Boolean.TYPE;
        C0Q60 c0q60 = new C0Q60("live_enable_gift_full_link_monitor", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZIZ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        C0Q60 c0q602 = new C0Q60("live_gift_monitro_send_gift_action", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
        C0Q60 c0q603 = new C0Q60("live_gift_enable_receiver_full_link", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZLLL = UltraSettingsManager.LIZ().LIZ(c0q603.LIZ, c0q603.LIZIZ, c0q603.LIZJ, c0q603.LIZLLL, kPropertyArr[2]);
        C0Q60 c0q604 = new C0Q60("live_gift_send_play_now_config", C21248617yr.LIZLLL(InterfaceC1641840siZ.class), TypesJVMKt.getJavaType(Reflection.typeOf(InterfaceC1641840siZ.class)), false);
        LJ = UltraSettingsManager.LIZ().LIZ(c0q604.LIZ, c0q604.LIZIZ, c0q604.LIZJ, c0q604.LIZLLL, kPropertyArr[3]);
    }
}
