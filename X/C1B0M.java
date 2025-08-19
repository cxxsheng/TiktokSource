package X;

import java.util.LinkedList;
import java.util.Queue;

/* renamed from: X.1B0M, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B0M<E> {
    public final int LIZ;
    public final Queue<E> LIZIZ = new LinkedList();

    public C1B0M(int i) {
        this.LIZ = i;
    }

    public final void LIZ(E e) {
        if (((LinkedList) this.LIZIZ).contains(e)) {
            return;
        }
        if (((LinkedList) this.LIZIZ).size() == this.LIZ) {
            ((LinkedList) this.LIZIZ).remove();
        }
        ((LinkedList) this.LIZIZ).add(e);
    }
}
