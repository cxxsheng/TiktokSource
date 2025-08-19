package X;

import java.util.ArrayDeque;
import java.util.Queue;

/* renamed from: X.0MAl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public class C568280MAl {
    public final Queue<C568290MAm> LIZ = new ArrayDeque();

    public final C568290MAm LIZ() {
        C568290MAm c568290MAm;
        synchronized (this.LIZ) {
            c568290MAm = (C568290MAm) ((ArrayDeque) this.LIZ).poll();
        }
        if (c568290MAm == null) {
            return new C568290MAm();
        }
        return c568290MAm;
    }

    public final void LIZIZ(C568290MAm c568290MAm) {
        synchronized (this.LIZ) {
            if (((ArrayDeque) this.LIZ).size() < 10) {
                ((ArrayDeque) this.LIZ).offer(c568290MAm);
            }
        }
    }
}
