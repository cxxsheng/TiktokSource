package X;

import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import com.bytedance.tools.kcp.spongepreference.runtime.SpongePreferenceManager;
import java.util.HashMap;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.17N1, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17N1 {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final Preference LIZIZ;
    public static final Preference LIZJ;
    public static final Preference LIZLLL;
    public static final Preference LJ;
    public static final Preference LJFF;
    public static final Preference LJI;

    /* JADX WARN: Multi-variable type inference failed */
    public static final HashMap<String, String> LIZ() {
        return (HashMap) LIZJ.getValue(null, LIZ[1]);
    }

    static {
        MutablePropertyReference0Impl mutablePropertyReference0Impl = new MutablePropertyReference0Impl(C17N1.class, "LIVE_RECHARGE_NOTICE_FREQUENCY", "getLIVE_RECHARGE_NOTICE_FREQUENCY()Ljava/util/HashMap;", 1);
        Reflection.mutableProperty0(mutablePropertyReference0Impl);
        MutablePropertyReference0Impl mutablePropertyReference0Impl2 = new MutablePropertyReference0Impl(C17N1.class, "LIVE_RECHARGE_DIAMOND_API_CACHE", "getLIVE_RECHARGE_DIAMOND_API_CACHE()Ljava/util/HashMap;", 1);
        Reflection.mutableProperty0(mutablePropertyReference0Impl2);
        MutablePropertyReference0Impl mutablePropertyReference0Impl3 = new MutablePropertyReference0Impl(C17N1.class, "LIVE_RECHARGE_DIAMOND_API_CACHE_DISABLE", "getLIVE_RECHARGE_DIAMOND_API_CACHE_DISABLE()Z", 1);
        Reflection.mutableProperty0(mutablePropertyReference0Impl3);
        MutablePropertyReference0Impl mutablePropertyReference0Impl4 = new MutablePropertyReference0Impl(C17N1.class, "LIVE_RECHARGE_PREFETCH_DIAMOND_TIME", "getLIVE_RECHARGE_PREFETCH_DIAMOND_TIME()Ljava/util/HashMap;", 1);
        Reflection.mutableProperty0(mutablePropertyReference0Impl4);
        MutablePropertyReference0Impl mutablePropertyReference0Impl5 = new MutablePropertyReference0Impl(C17N1.class, "LIVE_RECHARGE_BANNER_VALID_TIME", "getLIVE_RECHARGE_BANNER_VALID_TIME()J", 1);
        Reflection.mutableProperty0(mutablePropertyReference0Impl5);
        MutablePropertyReference0Impl mutablePropertyReference0Impl6 = new MutablePropertyReference0Impl(C17N1.class, "LIVE_RECHARGE_BANNER_LAST_HEIGHT", "getLIVE_RECHARGE_BANNER_LAST_HEIGHT()I", 1);
        Reflection.mutableProperty0(mutablePropertyReference0Impl6);
        LIZ = new KProperty[]{mutablePropertyReference0Impl, mutablePropertyReference0Impl2, mutablePropertyReference0Impl3, mutablePropertyReference0Impl4, mutablePropertyReference0Impl5, mutablePropertyReference0Impl6};
        HashMap map = new HashMap();
        InterfaceC21060617Mz factory = SpongePreferenceManager.getFactory();
        KTypeProjection.Companion companion = KTypeProjection.Companion;
        KTypeProjection kTypeProjectionInvariant = companion.invariant(Reflection.typeOf(String.class));
        Class cls = Long.TYPE;
        LIZIZ = factory.LIZ("live_recharge_notice_frequency_new", map, TypesJVMKt.getJavaType(Reflection.typeOf(HashMap.class, kTypeProjectionInvariant, companion.invariant(Reflection.typeOf(cls)))));
        LIZJ = SpongePreferenceManager.getFactory().LIZ("live_recharge_diamond_api_cache_map", new HashMap(), TypesJVMKt.getJavaType(Reflection.typeOf(HashMap.class, companion.invariant(Reflection.typeOf(String.class)), companion.invariant(Reflection.typeOf(String.class)))));
        LIZLLL = SpongePreferenceManager.getFactory().LIZ("live_recharge_diamond_api_cache_disable", Boolean.FALSE, TypesJVMKt.getJavaType(Reflection.typeOf(Boolean.TYPE)));
        LJ = SpongePreferenceManager.getFactory().LIZ("live_recharge_prefetch_diamond_time", new HashMap(), TypesJVMKt.getJavaType(Reflection.typeOf(HashMap.class, companion.invariant(Reflection.typeOf(String.class)), companion.invariant(Reflection.typeOf(cls)))));
        LJFF = SpongePreferenceManager.getFactory().LIZ("live_recharge_banner_valid_time", 0L, TypesJVMKt.getJavaType(Reflection.typeOf(cls)));
        LJI = SpongePreferenceManager.getFactory().LIZ("live_recharge_banner_last_height", 0, TypesJVMKt.getJavaType(Reflection.typeOf(Integer.TYPE)));
    }
}
