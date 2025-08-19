package X;

import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import com.bytedance.tools.kcp.spongepreference.runtime.SpongePreferenceManager;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.17GP, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17GP {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final Preference LIZIZ;

    static {
        MutablePropertyReference0Impl mutablePropertyReference0Impl = new MutablePropertyReference0Impl(C17GP.class, "GIFT_LAST_SEND_GIFT_ID", "getGIFT_LAST_SEND_GIFT_ID()Ljava/lang/String;", 1);
        Reflection.mutableProperty0(mutablePropertyReference0Impl);
        LIZ = new KProperty[]{mutablePropertyReference0Impl};
        LIZIZ = SpongePreferenceManager.getFactory().LIZ("gift_last_send_gift_id", "0", TypesJVMKt.getJavaType(Reflection.typeOf(String.class)));
    }
}
