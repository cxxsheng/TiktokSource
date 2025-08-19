package X;

import android.os.SystemClock;
import android.view.Choreographer;

/* renamed from: X.1CSg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2234831CSg extends AbstractC2235011CSy {
    public final Choreographer LIZIZ;
    public final ChoreographerFrameCallbackC2234801CSd LIZJ;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1CSd] */
    public C2234831CSg(C1CT0 c1ct0) {
        super(c1ct0);
        this.LIZIZ = Choreographer.getInstance();
        this.LIZJ = new Choreographer.FrameCallback() { // from class: X.1CSd
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                C1CT0 c1ct02 = this.a.LIZ;
                c1ct02.LIZ.LJ = SystemClock.uptimeMillis();
                C2234811CSe c2234811CSe = c1ct02.LIZ;
                long j2 = c2234811CSe.LJ;
                long jUptimeMillis = SystemClock.uptimeMillis();
                for (int i = 0; i < c2234811CSe.LIZIZ.size(); i++) {
                    C1CT1 c1ct1 = c2234811CSe.LIZIZ.get(i);
                    if (c1ct1 != null) {
                        Long l = c2234811CSe.LIZ.get(c1ct1);
                        if (l != null) {
                            if (l.longValue() < jUptimeMillis) {
                                c2234811CSe.LIZ.remove(c1ct1);
                                c1ct1.doAnimationFrame(j2);
                            }
                        } else {
                            c1ct1.doAnimationFrame(j2);
                        }
                    }
                }
                if (c2234811CSe.LJFF) {
                    int size = c2234811CSe.LIZIZ.size();
                    while (true) {
                        size--;
                        if (size < 0) {
                            break;
                        } else if (c2234811CSe.LIZIZ.get(size) == null) {
                            c2234811CSe.LIZIZ.remove(size);
                        }
                    }
                    c2234811CSe.LJFF = false;
                }
                if (c1ct02.LIZ.LIZIZ.size() > 0) {
                    C2234811CSe c2234811CSe2 = c1ct02.LIZ;
                    if (c2234811CSe2.LIZLLL == null) {
                        c2234811CSe2.LIZLLL = new C2234831CSg(c2234811CSe2.LIZJ);
                    }
                    C2234831CSg c2234831CSg = c2234811CSe2.LIZLLL;
                    c2234831CSg.LIZIZ.postFrameCallback(c2234831CSg.LIZJ);
                }
            }
        };
    }
}
