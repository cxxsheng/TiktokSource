package X;

import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import com.bytedance.tools.kcp.spongepreference.runtime.SpongePreferenceManager;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.17Mr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21059817Mr {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final Preference LIZIZ;
    public static final Preference LIZJ;
    public static final Preference LIZLLL;
    public static final Preference LJ;
    public static final Preference LJFF;

    static {
        MutablePropertyReference0Impl mutablePropertyReference0Impl = new MutablePropertyReference0Impl(C21059817Mr.class, "LIVE_RECHARGE_EXCHANGE_CONFIRM_SHOW_TIME", "getLIVE_RECHARGE_EXCHANGE_CONFIRM_SHOW_TIME()J", 1);
        Reflection.mutableProperty0(mutablePropertyReference0Impl);
        MutablePropertyReference0Impl mutablePropertyReference0Impl2 = new MutablePropertyReference0Impl(C21059817Mr.class, "LIVE_RECHARGE_EXCHANGE_CONFIRM_SHOW_DIALOG", "getLIVE_RECHARGE_EXCHANGE_CONFIRM_SHOW_DIALOG()Z", 1);
        Reflection.mutableProperty0(mutablePropertyReference0Impl2);
        MutablePropertyReference0Impl mutablePropertyReference0Impl3 = new MutablePropertyReference0Impl(C21059817Mr.class, "CASH_EXCHANGE_GIFT_GUIDE_SHOWN", "getCASH_EXCHANGE_GIFT_GUIDE_SHOWN()Z", 1);
        Reflection.mutableProperty0(mutablePropertyReference0Impl3);
        MutablePropertyReference0Impl mutablePropertyReference0Impl4 = new MutablePropertyReference0Impl(C21059817Mr.class, "CASH_EXCHANGE_GIFT_SEND_CHECKED", "getCASH_EXCHANGE_GIFT_SEND_CHECKED()Z", 1);
        Reflection.mutableProperty0(mutablePropertyReference0Impl4);
        MutablePropertyReference0Impl mutablePropertyReference0Impl5 = new MutablePropertyReference0Impl(C21059817Mr.class, "SHOW_CASH_EXCHANGE_DIAMOND_CONFIRM_DIALOG", "getSHOW_CASH_EXCHANGE_DIAMOND_CONFIRM_DIALOG()Z", 1);
        Reflection.mutableProperty0(mutablePropertyReference0Impl5);
        LIZ = new KProperty[]{mutablePropertyReference0Impl, mutablePropertyReference0Impl2, mutablePropertyReference0Impl3, mutablePropertyReference0Impl4, mutablePropertyReference0Impl5};
        LIZIZ = SpongePreferenceManager.getFactory().LIZ("live_recharge_exchange_confirm_show_time", 0L, TypesJVMKt.getJavaType(Reflection.typeOf(Long.TYPE)));
        Boolean bool = Boolean.TRUE;
        InterfaceC21060617Mz factory = SpongePreferenceManager.getFactory();
        Class cls = Boolean.TYPE;
        LIZJ = factory.LIZ("live_recharge_exchange_confirm_show_dialog", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)));
        Boolean bool2 = Boolean.FALSE;
        LIZLLL = SpongePreferenceManager.getFactory().LIZ("cash_exchange_gift_guide_shown", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)));
        LJ = SpongePreferenceManager.getFactory().LIZ("cash_exchange_gift_send_checked", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)));
        LJFF = SpongePreferenceManager.getFactory().LIZ("show_cash_exchange_diamond_confirm_dialog", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)));
    }
}
