package X;

import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import com.bytedance.tools.kcp.spongepreference.runtime.SpongePreferenceManager;
import java.util.HashMap;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0sul, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1649400sul {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final Preference LIZIZ;
    public static final Preference LIZJ;
    public static final Preference LIZLLL;

    static {
        MutablePropertyReference0Impl mutablePropertyReference0Impl = new MutablePropertyReference0Impl(C1649400sul.class, "RECHARGE_APP_ASYNC_NOTICE", "getRECHARGE_APP_ASYNC_NOTICE()J", 1);
        Reflection.mutableProperty0(mutablePropertyReference0Impl);
        MutablePropertyReference0Impl mutablePropertyReference0Impl2 = new MutablePropertyReference0Impl(C1649400sul.class, "LIVE_RECHARGE_SELECT_COMBINE_PAY", "getLIVE_RECHARGE_SELECT_COMBINE_PAY()Z", 1);
        Reflection.mutableProperty0(mutablePropertyReference0Impl2);
        MutablePropertyReference0Impl mutablePropertyReference0Impl3 = new MutablePropertyReference0Impl(C1649400sul.class, "LIVE_LAST_CUSTOM_RECHARGE_PRICE", "getLIVE_LAST_CUSTOM_RECHARGE_PRICE()Ljava/util/HashMap;", 1);
        Reflection.mutableProperty0(mutablePropertyReference0Impl3);
        LIZ = new KProperty[]{mutablePropertyReference0Impl, mutablePropertyReference0Impl2, mutablePropertyReference0Impl3};
        InterfaceC21060617Mz factory = SpongePreferenceManager.getFactory();
        Class cls = Long.TYPE;
        LIZIZ = factory.LIZ("recharge_app_async_notice", 0L, TypesJVMKt.getJavaType(Reflection.typeOf(cls)));
        LIZJ = SpongePreferenceManager.getFactory().LIZ("live_recharge_select_combine_pay", Boolean.FALSE, TypesJVMKt.getJavaType(Reflection.typeOf(Boolean.TYPE)));
        HashMap map = new HashMap();
        InterfaceC21060617Mz factory2 = SpongePreferenceManager.getFactory();
        KTypeProjection.Companion companion = KTypeProjection.Companion;
        LIZLLL = factory2.LIZ("live_last_custom_recharge_price", map, TypesJVMKt.getJavaType(Reflection.typeOf(HashMap.class, companion.invariant(Reflection.typeOf(String.class)), companion.invariant(Reflection.typeOf(cls)))));
    }
}
