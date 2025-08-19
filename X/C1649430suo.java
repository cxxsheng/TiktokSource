package X;

import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import com.bytedance.tools.kcp.spongepreference.runtime.SpongePreferenceManager;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0suo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1649430suo {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final Preference LIZIZ;

    static {
        MutablePropertyReference0Impl mutablePropertyReference0Impl = new MutablePropertyReference0Impl(C1649430suo.class, "DSAssetShowTimes", "getDSAssetShowTimes()Ljava/util/Set;", 1);
        Reflection.mutableProperty0(mutablePropertyReference0Impl);
        LIZ = new KProperty[]{mutablePropertyReference0Impl};
        LIZIZ = SpongePreferenceManager.getFactory().LIZ("ds_asset_show_times", SetsKt__SetsKt.emptySet(), TypesJVMKt.getJavaType(Reflection.typeOf(Set.class, KTypeProjection.Companion.invariant(Reflection.typeOf(String.class)))));
    }
}
