package X;

import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import com.bytedance.tools.kcp.spongepreference.runtime.SpongePreferenceManager;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.17GO, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17GO {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final Preference LIZIZ;

    static {
        MutablePropertyReference0Impl mutablePropertyReference0Impl = new MutablePropertyReference0Impl(C17GO.class, "SHOW_CASH_EXCHANGE_DIAMOND_RED_DOT", "getSHOW_CASH_EXCHANGE_DIAMOND_RED_DOT()Z", 1);
        Reflection.mutableProperty0(mutablePropertyReference0Impl);
        LIZ = new KProperty[]{mutablePropertyReference0Impl};
        LIZIZ = SpongePreferenceManager.getFactory().LIZ("show_cash_exchange_diamond_red_dot", Boolean.FALSE, TypesJVMKt.getJavaType(Reflection.typeOf(Boolean.TYPE)));
    }
}
