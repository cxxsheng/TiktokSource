package X;

import androidx.fragment.app.FragmentActivity;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0Fdt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C398980Fdt {
    public FragmentActivity LIZ;
    public InterfaceC398910Fdm<C1755170vfM> LIZIZ;
    public C1755170vfM LIZJ;
    public String LIZLLL;
    public final Map<Object, Object> LJ = new LinkedHashMap();

    public final void LIZ(Object key, Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Map<Object, Object> map = this.LJ;
        Intrinsics.checkNotNull(map, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.Any, kotlin.Any>");
        TypeIntrinsics.asMutableMap(map).put(key, value);
    }
}
