package X;

import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import com.bytedance.tools.kcp.spongepreference.runtime.SpongePreferenceManager;
import java.util.HashMap;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0sun, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1649420sun {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final Preference LIZIZ;

    static {
        MutablePropertyReference0Impl mutablePropertyReference0Impl = new MutablePropertyReference0Impl(C1649420sun.class, "LIVE_SUBSCRIBE_EMOJI_CACHE", "getLIVE_SUBSCRIBE_EMOJI_CACHE()Ljava/util/HashMap;", 1);
        Reflection.mutableProperty0(mutablePropertyReference0Impl);
        LIZ = new KProperty[]{mutablePropertyReference0Impl};
        HashMap map = new HashMap();
        InterfaceC21060617Mz factory = SpongePreferenceManager.getFactory();
        KTypeProjection.Companion companion = KTypeProjection.Companion;
        LIZIZ = factory.LIZ("live_subscribe_emoji_cache", map, TypesJVMKt.getJavaType(Reflection.typeOf(HashMap.class, companion.invariant(Reflection.typeOf(String.class)), companion.invariant(Reflection.typeOf(C1576910r1q.class)))));
    }
}
