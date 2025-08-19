package X;

import java.util.List;
import java.util.Map;
import kotlin.TypeCastException;

/* renamed from: X.0i5r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1233440i5r implements InterfaceC1233210i5U {
    public abstract Object LIZIZ(C1233670i6E c1233670i6E, List list);

    @Override // X.InterfaceC1233210i5U
    public final Object LIZ(List<? extends Object> list, Map<String, ?> map) {
        if (list != null && list.size() >= 1 && (list.get(0) instanceof C1233670i6E)) {
            Object obj = list.get(0);
            if (obj != null) {
                return LIZIZ((C1233670i6E) obj, list);
            }
            throw new TypeCastException("null cannot be cast to non-null type com.bytedance.squirtle.security.sfw.label.Bounds");
        }
        return null;
    }
}
