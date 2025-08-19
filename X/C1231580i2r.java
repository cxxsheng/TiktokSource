package X;

import java.util.LinkedList;

/* renamed from: X.0i2r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1231580i2r<T> {
    public final LinkedList<T> LIZ = new LinkedList<>();

    public C1231580i2r(int i) {
    }

    public final void LIZ(T t2) {
        if (this.LIZ.contains(t2)) {
            return;
        }
        if (this.LIZ.size() > 20) {
            this.LIZ.removeFirst();
        }
        this.LIZ.addLast(t2);
    }
}
