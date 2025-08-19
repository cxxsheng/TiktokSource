package X;

import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import com.bytedance.tools.kcp.spongepreference.runtime.SpongePreferenceManager;
import java.util.HashMap;
import java.util.HashSet;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0sug, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1649350sug {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final Preference LIZIZ;
    public static final Preference LIZJ;
    public static final Preference LIZLLL;
    public static final Preference LJ;
    public static final Preference LJFF;

    static {
        MutablePropertyReference0Impl mutablePropertyReference0Impl = new MutablePropertyReference0Impl(C1649350sug.class, "FAST_GIFT_ERROR_CONFIRM_NEXT_CHECK", "getFAST_GIFT_ERROR_CONFIRM_NEXT_CHECK()Z", 1);
        Reflection.mutableProperty0(mutablePropertyReference0Impl);
        MutablePropertyReference0Impl mutablePropertyReference0Impl2 = new MutablePropertyReference0Impl(C1649350sug.class, "FAST_GIFT_HIDE_CONFIRM_GIFT_DATE", "getFAST_GIFT_HIDE_CONFIRM_GIFT_DATE()Ljava/util/HashMap;", 1);
        Reflection.mutableProperty0(mutablePropertyReference0Impl2);
        MutablePropertyReference0Impl mutablePropertyReference0Impl3 = new MutablePropertyReference0Impl(C1649350sug.class, "FAST_GIFT_HIDE_CONFIRM_GIFT_BY_PRICE", "getFAST_GIFT_HIDE_CONFIRM_GIFT_BY_PRICE()Ljava/util/HashSet;", 1);
        Reflection.mutableProperty0(mutablePropertyReference0Impl3);
        MutablePropertyReference0Impl mutablePropertyReference0Impl4 = new MutablePropertyReference0Impl(C1649350sug.class, "FAST_GIFT_HIDE_CONFIRM_GIFT_BY_ID", "getFAST_GIFT_HIDE_CONFIRM_GIFT_BY_ID()Ljava/util/HashSet;", 1);
        Reflection.mutableProperty0(mutablePropertyReference0Impl4);
        MutablePropertyReference0Impl mutablePropertyReference0Impl5 = new MutablePropertyReference0Impl(C1649350sug.class, "DAY_OF_EXCLUSIVE_POP_UP_GIFT_SHOWN", "getDAY_OF_EXCLUSIVE_POP_UP_GIFT_SHOWN()Ljava/util/HashMap;", 1);
        Reflection.mutableProperty0(mutablePropertyReference0Impl5);
        LIZ = new KProperty[]{mutablePropertyReference0Impl, mutablePropertyReference0Impl2, mutablePropertyReference0Impl3, mutablePropertyReference0Impl4, mutablePropertyReference0Impl5};
        LIZIZ = SpongePreferenceManager.getFactory().LIZ("fast_gift_error_confirm_next_check", Boolean.FALSE, TypesJVMKt.getJavaType(Reflection.typeOf(Boolean.TYPE)));
        HashMap map = new HashMap();
        InterfaceC21060617Mz factory = SpongePreferenceManager.getFactory();
        KTypeProjection.Companion companion = KTypeProjection.Companion;
        LIZJ = factory.LIZ("fast_gift_hide_confirm_gift_date", map, TypesJVMKt.getJavaType(Reflection.typeOf(HashMap.class, companion.invariant(Reflection.typeOf(String.class)), companion.invariant(Reflection.typeOf(String.class)))));
        LIZLLL = SpongePreferenceManager.getFactory().LIZ("fast_gift_hide_confirm_gift_by_price", new HashSet(), TypesJVMKt.getJavaType(Reflection.typeOf(HashSet.class, companion.invariant(Reflection.typeOf(String.class)))));
        LJ = SpongePreferenceManager.getFactory().LIZ("fast_gift_hide_confirm_gift_by_id", new HashSet(), TypesJVMKt.getJavaType(Reflection.typeOf(HashSet.class, companion.invariant(Reflection.typeOf(String.class)))));
        LJFF = SpongePreferenceManager.getFactory().LIZ("day_of_exclusive_pop_up_gift_shown", new HashMap(), TypesJVMKt.getJavaType(Reflection.typeOf(HashMap.class, companion.invariant(Reflection.typeOf(String.class)), companion.invariant(Reflection.typeOf(String.class)))));
    }
}
