package X;

import java.util.List;
import java.util.Map;

/* renamed from: X.0i5o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1233410i5o implements InterfaceC1233210i5U {
    public static final C1233410i5o LIZ = new C1233410i5o();

    @Override // X.InterfaceC1233210i5U
    public final Object LIZ(List<? extends Object> list, Map<String, ?> map) {
        C1235020i8P c1235020i8P;
        Map<String, ?> mapLJFF;
        if (list == null || list.size() < 2 || !(list.get(0) instanceof C1233470i5u) || !(list.get(1) instanceof String)) {
            return null;
        }
        Object obj = list.get(0);
        if (!(obj instanceof C1233470i5u)) {
            obj = null;
        }
        C1233470i5u c1233470i5u = (C1233470i5u) obj;
        Object obj2 = list.get(1);
        if (c1233470i5u == null || (c1235020i8P = c1233470i5u.LIZJ) == null || (mapLJFF = c1235020i8P.LJFF()) == null) {
            return null;
        }
        return mapLJFF.get(obj2);
    }
}
