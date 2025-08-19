package X;

import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import com.bytedance.tools.kcp.spongepreference.runtime.SpongePreferenceManager;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0sui, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1649370sui {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final Preference LIZIZ;
    public static final Preference LIZJ;
    public static final Preference LIZLLL;
    public static final Preference LJ;

    static {
        MutablePropertyReference0Impl mutablePropertyReference0Impl = new MutablePropertyReference0Impl(C1649370sui.class, "DIY_GIFT_TOOLBAR_CACHE", "getDIY_GIFT_TOOLBAR_CACHE()Ljava/util/Map;", 1);
        Reflection.mutableProperty0(mutablePropertyReference0Impl);
        MutablePropertyReference0Impl mutablePropertyReference0Impl2 = new MutablePropertyReference0Impl(C1649370sui.class, "GIFT_DIY_CARD_LAST_SEND_IDS", "getGIFT_DIY_CARD_LAST_SEND_IDS()Ljava/util/Map;", 1);
        Reflection.mutableProperty0(mutablePropertyReference0Impl2);
        MutablePropertyReference0Impl mutablePropertyReference0Impl3 = new MutablePropertyReference0Impl(C1649370sui.class, "GIFT_DIY_CARD_LAST_SEND_CARD_NAME", "getGIFT_DIY_CARD_LAST_SEND_CARD_NAME()Ljava/util/Map;", 1);
        Reflection.mutableProperty0(mutablePropertyReference0Impl3);
        MutablePropertyReference0Impl mutablePropertyReference0Impl4 = new MutablePropertyReference0Impl(C1649370sui.class, "GIFT_DIY_CARD_LAST_SEND_TIME", "getGIFT_DIY_CARD_LAST_SEND_TIME()Ljava/util/Map;", 1);
        Reflection.mutableProperty0(mutablePropertyReference0Impl4);
        LIZ = new KProperty[]{mutablePropertyReference0Impl, mutablePropertyReference0Impl2, mutablePropertyReference0Impl3, mutablePropertyReference0Impl4};
        Map mapEmptyMap = MapsKt__MapsKt.emptyMap();
        InterfaceC21060617Mz factory = SpongePreferenceManager.getFactory();
        KTypeProjection.Companion companion = KTypeProjection.Companion;
        LIZIZ = factory.LIZ("diy_gift_toolbar_cache", mapEmptyMap, TypesJVMKt.getJavaType(Reflection.typeOf(Map.class, companion.invariant(Reflection.typeOf(String.class)), companion.invariant(Reflection.nullableTypeOf(List.class, companion.invariant(Reflection.typeOf(String.class)))))));
        LIZJ = SpongePreferenceManager.getFactory().LIZ("gift_diy_card_last_send_ids", MapsKt__MapsKt.emptyMap(), TypesJVMKt.getJavaType(Reflection.typeOf(Map.class, companion.invariant(Reflection.typeOf(String.class)), companion.invariant(Reflection.typeOf(String.class)))));
        LIZLLL = SpongePreferenceManager.getFactory().LIZ("gift_diy_card_last_send_card_name", MapsKt__MapsKt.emptyMap(), TypesJVMKt.getJavaType(Reflection.typeOf(Map.class, companion.invariant(Reflection.typeOf(String.class)), companion.invariant(Reflection.typeOf(String.class)))));
        LJ = SpongePreferenceManager.getFactory().LIZ("gift_diy_card_last_send_time", MapsKt__MapsKt.emptyMap(), TypesJVMKt.getJavaType(Reflection.typeOf(Map.class, companion.invariant(Reflection.typeOf(String.class)), companion.invariant(Reflection.typeOf(String.class)))));
    }
}
