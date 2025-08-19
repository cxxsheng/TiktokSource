package X;

import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import com.bytedance.tools.kcp.spongepreference.runtime.SpongePreferenceManager;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.17HX, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17HX {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final Preference LIZIZ;
    public static final Preference LIZJ;

    static {
        MutablePropertyReference0Impl mutablePropertyReference0Impl = new MutablePropertyReference0Impl(C17HX.class, "INTERACT_GIFT_PANEL_SET_TOP_SHOW_RED_DOT", "getINTERACT_GIFT_PANEL_SET_TOP_SHOW_RED_DOT()Z", 1);
        Reflection.mutableProperty0(mutablePropertyReference0Impl);
        MutablePropertyReference0Impl mutablePropertyReference0Impl2 = new MutablePropertyReference0Impl(C17HX.class, "INTERACT_GIFT_PANEL_SHOW_NOTICE", "getINTERACT_GIFT_PANEL_SHOW_NOTICE()Z", 1);
        Reflection.mutableProperty0(mutablePropertyReference0Impl2);
        LIZ = new KProperty[]{mutablePropertyReference0Impl, mutablePropertyReference0Impl2};
        Boolean bool = Boolean.TRUE;
        InterfaceC21060617Mz factory = SpongePreferenceManager.getFactory();
        Class cls = Boolean.TYPE;
        LIZIZ = factory.LIZ("interace_gift_panel_set_top_show_red_dot", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)));
        LIZJ = SpongePreferenceManager.getFactory().LIZ("interace_gift_panel_show_notice", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)));
    }
}
