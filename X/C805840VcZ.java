package X;

import java.util.List;

/* renamed from: X.0VcZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C805840VcZ<T> implements InterfaceC805830VcY<T> {
    @Override // X.InterfaceC805830VcY
    public final boolean LIZ(List<T> list, List<T> list2) {
        if (list == null) {
            if (list2 == null) {
                return true;
            }
        } else if (list == list2) {
            return true;
        }
        if (list == null || list2 == null || list.size() != list2.size()) {
            return false;
        }
        for (int i = 0; i < list.size(); i++) {
            T t2 = list.get(i);
            T t3 = list2.get(i);
            if (t2 == null) {
                if (t3 != null) {
                    return false;
                }
            } else {
                if (t3 == null || !t2.equals(t3)) {
                    return false;
                }
            }
        }
        return true;
    }
}
