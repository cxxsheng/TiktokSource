package X;

import java.util.ArrayDeque;
import java.util.Queue;

/* renamed from: X.0LWj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C548500LWj {
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZ = true;
    public final Queue<Runnable> LIZLLL = new ArrayDeque();

    public final void LIZ() {
        if (this.LIZJ) {
            return;
        }
        try {
            this.LIZJ = true;
            while ((!((ArrayDeque) this.LIZLLL).isEmpty()) && (this.LIZIZ || !this.LIZ)) {
                Runnable runnable = (Runnable) ((ArrayDeque) this.LIZLLL).poll();
                if (runnable != null) {
                    runnable.run();
                }
            }
        } finally {
            this.LIZJ = false;
        }
    }
}
