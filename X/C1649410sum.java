package X;

import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import com.bytedance.tools.kcp.spongepreference.runtime.SpongePreferenceManager;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0sum, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1649410sum {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final Preference LIZIZ;
    public static final Preference LIZJ;

    static {
        MutablePropertyReference0Impl mutablePropertyReference0Impl = new MutablePropertyReference0Impl(C1649410sum.class, "GIFT_BUFF_CARD_LAST_SEND_IDS", "getGIFT_BUFF_CARD_LAST_SEND_IDS()Ljava/util/Map;", 1);
        Reflection.mutableProperty0(mutablePropertyReference0Impl);
        MutablePropertyReference0Impl mutablePropertyReference0Impl2 = new MutablePropertyReference0Impl(C1649410sum.class, "GIFT_BUFF_CARD_LAST_SEND_TIME", "getGIFT_BUFF_CARD_LAST_SEND_TIME()Ljava/util/Map;", 1);
        Reflection.mutableProperty0(mutablePropertyReference0Impl2);
        LIZ = new KProperty[]{mutablePropertyReference0Impl, mutablePropertyReference0Impl2};
        Map mapEmptyMap = MapsKt__MapsKt.emptyMap();
        InterfaceC21060617Mz factory = SpongePreferenceManager.getFactory();
        KTypeProjection.Companion companion = KTypeProjection.Companion;
        LIZIZ = factory.LIZ("gift_buff_card_last_send_ids", mapEmptyMap, TypesJVMKt.getJavaType(Reflection.typeOf(Map.class, companion.invariant(Reflection.typeOf(String.class)), companion.invariant(Reflection.typeOf(String.class)))));
        LIZJ = SpongePreferenceManager.getFactory().LIZ("gift_buff_card_last_send_time", MapsKt__MapsKt.emptyMap(), TypesJVMKt.getJavaType(Reflection.typeOf(Map.class, companion.invariant(Reflection.typeOf(String.class)), companion.invariant(Reflection.typeOf(String.class)))));
    }
}
