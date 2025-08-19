package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0smE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1644110smE {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final ReadOnlyProperty LIZIZ;
    public static final ReadOnlyProperty LIZJ;
    public static final ReadOnlyProperty LIZLLL;
    public static final ReadOnlyProperty LJ;
    public static final ReadOnlyProperty LJFF;
    public static final ReadOnlyProperty LJI;

    public static final C1644210smO LIZ() {
        return (C1644210smO) LJFF.getValue(null, LIZ[4]);
    }

    public static final C921440Zyd LIZIZ() {
        return (C921440Zyd) LIZIZ.getValue(null, LIZ[0]);
    }

    static {
        PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(C1644110smE.class, "LIVE_START_ROOM_OPT_SWITCH", "getLIVE_START_ROOM_OPT_SWITCH()Lcom/bytedance/android/livesdkapi/depend/model/LiveStartRoomOptConfig;", 1);
        Reflection.property0(propertyReference0Impl);
        PropertyReference0Impl propertyReference0Impl2 = new PropertyReference0Impl(C1644110smE.class, "LIVE_NEW_SEND_GIFT_BG_STYLE", "getLIVE_NEW_SEND_GIFT_BG_STYLE()Lcom/bytedance/android/livesdkapi/depend/model/NewSendGiftConfig;", 1);
        Reflection.property0(propertyReference0Impl2);
        PropertyReference0Impl propertyReference0Impl3 = new PropertyReference0Impl(C1644110smE.class, "LIVE_HIDE_REMIND_WHEN_FAST_GIFT_PRICE_NOT_CHANGED", "getLIVE_HIDE_REMIND_WHEN_FAST_GIFT_PRICE_NOT_CHANGED()Z", 1);
        Reflection.property0(propertyReference0Impl3);
        PropertyReference0Impl propertyReference0Impl4 = new PropertyReference0Impl(C1644110smE.class, "LIVE_GIFT_TOOLBAR_OPTIMIZE", "getLIVE_GIFT_TOOLBAR_OPTIMIZE()Z", 1);
        Reflection.property0(propertyReference0Impl4);
        PropertyReference0Impl propertyReference0Impl5 = new PropertyReference0Impl(C1644110smE.class, "LIVE_FAST_GIFT_DIALOG_CONFIG", "getLIVE_FAST_GIFT_DIALOG_CONFIG()Lcom/bytedance/android/livesdk/gift/fastgift/config/FastGiftDialogConfig;", 1);
        Reflection.property0(propertyReference0Impl5);
        PropertyReference0Impl propertyReference0Impl6 = new PropertyReference0Impl(C1644110smE.class, "GIFT_REPEAT_SEND_TIMEOUT", "getGIFT_REPEAT_SEND_TIMEOUT()I", 1);
        Reflection.property0(propertyReference0Impl6);
        KProperty<?>[] kPropertyArr = {propertyReference0Impl, propertyReference0Impl2, propertyReference0Impl3, propertyReference0Impl4, propertyReference0Impl5, propertyReference0Impl6};
        LIZ = kPropertyArr;
        C0Q60 c0q60 = new C0Q60("live_start_room_opt_switch", new C921440Zyd(), TypesJVMKt.getJavaType(Reflection.typeOf(C921440Zyd.class)), false);
        LIZIZ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        C0Q60 c0q602 = new C0Q60("live_new_send_gift_bg_style", new C1644430smk(), TypesJVMKt.getJavaType(Reflection.typeOf(C1644430smk.class)), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
        Boolean bool = Boolean.FALSE;
        Class cls = Boolean.TYPE;
        C0Q60 c0q603 = new C0Q60("live_hide_remind_when_fast_gift_price_not_changed", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZLLL = UltraSettingsManager.LIZ().LIZ(c0q603.LIZ, c0q603.LIZIZ, c0q603.LIZJ, c0q603.LIZLLL, kPropertyArr[2]);
        C0Q60 c0q604 = new C0Q60("live_gift_toolbar_optimize", Boolean.TRUE, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJ = UltraSettingsManager.LIZ().LIZ(c0q604.LIZ, c0q604.LIZIZ, c0q604.LIZJ, c0q604.LIZLLL, kPropertyArr[3]);
        C0Q60 c0q605 = new C0Q60("live_fast_gift_dialog_config", new C1644210smO(), TypesJVMKt.getJavaType(Reflection.typeOf(C1644210smO.class)), false);
        LJFF = UltraSettingsManager.LIZ().LIZ(c0q605.LIZ, c0q605.LIZIZ, c0q605.LIZJ, c0q605.LIZLLL, kPropertyArr[4]);
        C0Q60 c0q606 = new C0Q60("gift_repeat_timeout", 3, TypesJVMKt.getJavaType(Reflection.typeOf(Integer.TYPE)), false);
        LJI = UltraSettingsManager.LIZ().LIZ(c0q606.LIZ, c0q606.LIZIZ, c0q606.LIZJ, c0q606.LIZLLL, kPropertyArr[5]);
    }
}
