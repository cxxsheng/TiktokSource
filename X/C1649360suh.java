package X;

import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import com.bytedance.tools.kcp.spongepreference.runtime.SpongePreferenceManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0suh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1649360suh {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final Preference LIZIZ;
    public static final Preference LIZJ;

    static {
        MutablePropertyReference0Impl mutablePropertyReference0Impl = new MutablePropertyReference0Impl(C1649360suh.class, "LIVE_IS_CLEAR_SCREEN_OPTIMIZE", "getLIVE_IS_CLEAR_SCREEN_OPTIMIZE()Z", 1);
        Reflection.mutableProperty0(mutablePropertyReference0Impl);
        MutablePropertyReference0Impl mutablePropertyReference0Impl2 = new MutablePropertyReference0Impl(C1649360suh.class, "LIVE_ANCHOR_HAS_VIP_CACHE", "getLIVE_ANCHOR_HAS_VIP_CACHE()Ljava/util/Map;", 1);
        Reflection.mutableProperty0(mutablePropertyReference0Impl2);
        LIZ = new KProperty[]{mutablePropertyReference0Impl, mutablePropertyReference0Impl2};
        Boolean bool = Boolean.FALSE;
        InterfaceC21060617Mz factory = SpongePreferenceManager.getFactory();
        Class cls = Boolean.TYPE;
        LIZIZ = factory.LIZ("live_clear_screen_optimize", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterfaceC21060617Mz factory2 = SpongePreferenceManager.getFactory();
        KTypeProjection.Companion companion = KTypeProjection.Companion;
        LIZJ = factory2.LIZ("live_anchor_has_vip_cache_v2", linkedHashMap, TypesJVMKt.getJavaType(Reflection.mutableCollectionType(Reflection.typeOf(Map.class, companion.invariant(Reflection.typeOf(String.class)), companion.invariant(Reflection.typeOf(cls))))));
    }
}
