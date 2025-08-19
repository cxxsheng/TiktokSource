package X;

import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import com.bytedance.tools.kcp.spongepreference.runtime.SpongePreferenceManager;
import java.util.HashMap;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0suf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1649340suf {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final Preference LIZIZ;
    public static final Preference LIZJ;
    public static final Preference LIZLLL;
    public static final Preference LJ;
    public static final Preference LJFF;

    static {
        MutablePropertyReference0Impl mutablePropertyReference0Impl = new MutablePropertyReference0Impl(C1649340suf.class, "ASSETS_CACHE_LAST_CHECK_TIME", "getASSETS_CACHE_LAST_CHECK_TIME()J", 1);
        Reflection.mutableProperty0(mutablePropertyReference0Impl);
        MutablePropertyReference0Impl mutablePropertyReference0Impl2 = new MutablePropertyReference0Impl(C1649340suf.class, "ASSETS_CACHE_DATA", "getASSETS_CACHE_DATA()Ljava/lang/String;", 1);
        Reflection.mutableProperty0(mutablePropertyReference0Impl2);
        MutablePropertyReference0Impl mutablePropertyReference0Impl3 = new MutablePropertyReference0Impl(C1649340suf.class, "LIVE_GIFT_RESOURCE_USE_TIME", "getLIVE_GIFT_RESOURCE_USE_TIME()Ljava/util/HashMap;", 1);
        Reflection.mutableProperty0(mutablePropertyReference0Impl3);
        MutablePropertyReference0Impl mutablePropertyReference0Impl4 = new MutablePropertyReference0Impl(C1649340suf.class, "LIVE_GIFT_RESOURCE_CACHE_INIT", "getLIVE_GIFT_RESOURCE_CACHE_INIT()Z", 1);
        Reflection.mutableProperty0(mutablePropertyReference0Impl4);
        MutablePropertyReference0Impl mutablePropertyReference0Impl5 = new MutablePropertyReference0Impl(C1649340suf.class, "REQUEST_USER_CONSUME_INFO_LEVEL", "getREQUEST_USER_CONSUME_INFO_LEVEL()I", 1);
        Reflection.mutableProperty0(mutablePropertyReference0Impl5);
        LIZ = new KProperty[]{mutablePropertyReference0Impl, mutablePropertyReference0Impl2, mutablePropertyReference0Impl3, mutablePropertyReference0Impl4, mutablePropertyReference0Impl5};
        LIZIZ = SpongePreferenceManager.getFactory().LIZ("assets_cache_last_check_time", 0L, TypesJVMKt.getJavaType(Reflection.typeOf(Long.TYPE)));
        LIZJ = SpongePreferenceManager.getFactory().LIZ("assets_cache_data", "", TypesJVMKt.getJavaType(Reflection.typeOf(String.class)));
        HashMap map = new HashMap();
        InterfaceC21060617Mz factory = SpongePreferenceManager.getFactory();
        KTypeProjection.Companion companion = KTypeProjection.Companion;
        LIZLLL = factory.LIZ("live_gift_resources_use_time", map, TypesJVMKt.getJavaType(Reflection.typeOf(HashMap.class, companion.invariant(Reflection.typeOf(String.class)), companion.invariant(Reflection.typeOf(String.class)))));
        LJ = SpongePreferenceManager.getFactory().LIZ("live_gift_resourece_cache_init", Boolean.FALSE, TypesJVMKt.getJavaType(Reflection.typeOf(Boolean.TYPE)));
        LJFF = SpongePreferenceManager.getFactory().LIZ("request_user_consume_info_level", -1, TypesJVMKt.getJavaType(Reflection.typeOf(Integer.TYPE)));
    }
}
