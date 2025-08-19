package X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0Jhl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C503300Jhl implements C0JYY {
    public List<Object> LIZ;

    @Override // X.C0JYY
    public final <T> T putToStrongRefContainer(T t2) {
        if (t2 == null) {
            return t2;
        }
        List<Object> list = this.LIZ;
        if (list == null) {
            this.LIZ = new ArrayList();
        } else if (list.contains(t2)) {
            return t2;
        }
        this.LIZ.add(t2);
        return t2;
    }
}
