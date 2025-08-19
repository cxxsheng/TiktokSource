package X;

import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import com.bytedance.tools.kcp.spongepreference.runtime.SpongePreferenceManager;
import java.util.HashMap;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0suj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1649380suj {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final Preference LIZIZ;
    public static final Preference LIZJ;
    public static final Preference LIZLLL;

    static {
        MutablePropertyReference0Impl mutablePropertyReference0Impl = new MutablePropertyReference0Impl(C1649380suj.class, "LIVE_PRIVILEGE_TOAST_TEXT", "getLIVE_PRIVILEGE_TOAST_TEXT()Ljava/util/HashMap;", 1);
        Reflection.mutableProperty0(mutablePropertyReference0Impl);
        MutablePropertyReference0Impl mutablePropertyReference0Impl2 = new MutablePropertyReference0Impl(C1649380suj.class, "GIFT_TOP_LYNX_TOUCH_FRE_LIST", "getGIFT_TOP_LYNX_TOUCH_FRE_LIST()Ljava/util/HashMap;", 1);
        Reflection.mutableProperty0(mutablePropertyReference0Impl2);
        MutablePropertyReference0Impl mutablePropertyReference0Impl3 = new MutablePropertyReference0Impl(C1649380suj.class, "TOOLBAR_GIFT_OPEN_PANEL_PARAMS", "getTOOLBAR_GIFT_OPEN_PANEL_PARAMS()Ljava/util/HashMap;", 1);
        Reflection.mutableProperty0(mutablePropertyReference0Impl3);
        LIZ = new KProperty[]{mutablePropertyReference0Impl, mutablePropertyReference0Impl2, mutablePropertyReference0Impl3};
        HashMap map = new HashMap();
        InterfaceC21060617Mz factory = SpongePreferenceManager.getFactory();
        KTypeProjection.Companion companion = KTypeProjection.Companion;
        LIZIZ = factory.LIZ("live_privilege_toast_text", map, TypesJVMKt.getJavaType(Reflection.typeOf(HashMap.class, companion.invariant(Reflection.typeOf(String.class)), companion.invariant(Reflection.typeOf(String.class)))));
        LIZJ = SpongePreferenceManager.getFactory().LIZ("gift_top_lynx_touch_fre_list", new HashMap(), TypesJVMKt.getJavaType(Reflection.typeOf(HashMap.class, companion.invariant(Reflection.typeOf(String.class)), companion.invariant(Reflection.typeOf(String.class)))));
        LIZLLL = SpongePreferenceManager.getFactory().LIZ("toolbar_gift_open_panel_params", new HashMap(), TypesJVMKt.getJavaType(Reflection.nullableTypeOf(HashMap.class, companion.invariant(Reflection.typeOf(String.class)), companion.invariant(Reflection.typeOf(String.class)))));
    }
}
