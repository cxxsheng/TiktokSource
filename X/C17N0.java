package X;

import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import com.bytedance.tools.kcp.spongepreference.runtime.SpongePreferenceManager;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.17N0, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17N0 {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final Preference LIZIZ;
    public static final Preference LIZJ;
    public static final Preference LIZLLL;
    public static final Preference LJ;

    /* JADX WARN: Multi-variable type inference failed */
    public static final Pair<Float, Float> LIZ() {
        return (Pair) LIZIZ.getValue(null, LIZ[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Pair<Integer, Float> LIZIZ() {
        return (Pair) LIZJ.getValue(null, LIZ[1]);
    }

    static {
        MutablePropertyReference0Impl mutablePropertyReference0Impl = new MutablePropertyReference0Impl(C17N0.class, "LIVE_NEW_GOLD_BOX_POSITION", "getLIVE_NEW_GOLD_BOX_POSITION()Lkotlin/Pair;", 1);
        Reflection.mutableProperty0(mutablePropertyReference0Impl);
        MutablePropertyReference0Impl mutablePropertyReference0Impl2 = new MutablePropertyReference0Impl(C17N0.class, "LIVE_NEW_GOLD_BOX_POSITION_NEW", "getLIVE_NEW_GOLD_BOX_POSITION_NEW()Lkotlin/Pair;", 1);
        Reflection.mutableProperty0(mutablePropertyReference0Impl2);
        MutablePropertyReference0Impl mutablePropertyReference0Impl3 = new MutablePropertyReference0Impl(C17N0.class, "LIVE_GOLD_COIN_DATE_CONFIG", "getLIVE_GOLD_COIN_DATE_CONFIG()Lkotlin/Pair;", 1);
        Reflection.mutableProperty0(mutablePropertyReference0Impl3);
        MutablePropertyReference0Impl mutablePropertyReference0Impl4 = new MutablePropertyReference0Impl(C17N0.class, "LIVE_GOLD_LAYOUT_LAST_OHR", "getLIVE_GOLD_LAYOUT_LAST_OHR()I", 1);
        Reflection.mutableProperty0(mutablePropertyReference0Impl4);
        LIZ = new KProperty[]{mutablePropertyReference0Impl, mutablePropertyReference0Impl2, mutablePropertyReference0Impl3, mutablePropertyReference0Impl4};
        Float fValueOf = Float.valueOf(-1.0f);
        Pair pair = new Pair(fValueOf, fValueOf);
        InterfaceC21060617Mz factory = SpongePreferenceManager.getFactory();
        KTypeProjection.Companion companion = KTypeProjection.Companion;
        Class cls = Float.TYPE;
        LIZIZ = factory.LIZ("live_gold_box_container_position", pair, TypesJVMKt.getJavaType(Reflection.typeOf(Pair.class, companion.invariant(Reflection.typeOf(cls)), companion.invariant(Reflection.typeOf(cls)))));
        Pair pair2 = new Pair(0, fValueOf);
        InterfaceC21060617Mz factory2 = SpongePreferenceManager.getFactory();
        Class cls2 = Integer.TYPE;
        LIZJ = factory2.LIZ("live_gold_box_container_position_info", pair2, TypesJVMKt.getJavaType(Reflection.typeOf(Pair.class, companion.invariant(Reflection.typeOf(cls2)), companion.invariant(Reflection.typeOf(cls)))));
        LIZLLL = SpongePreferenceManager.getFactory().LIZ("live_gold_coin_entrance_date_config", new Pair(0, Boolean.FALSE), TypesJVMKt.getJavaType(Reflection.typeOf(Pair.class, companion.invariant(Reflection.typeOf(cls2)), companion.invariant(Reflection.typeOf(Boolean.TYPE)))));
        LJ = SpongePreferenceManager.getFactory().LIZ("gold_layout_last_ohr", 0, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)));
    }

    public static final void LIZJ(Pair<Integer, Boolean> pair) {
        Intrinsics.checkNotNullParameter(pair, "<set-?>");
        LIZLLL.setValue(null, LIZ[2], pair);
    }

    public static final void LIZLLL(Pair<Float, Float> pair) {
        Intrinsics.checkNotNullParameter(pair, "<set-?>");
        LIZIZ.setValue(null, LIZ[0], pair);
    }

    public static final void LJ(Pair<Integer, Float> pair) {
        Intrinsics.checkNotNullParameter(pair, "<set-?>");
        LIZJ.setValue(null, LIZ[1], pair);
    }
}
