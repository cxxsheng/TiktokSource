package X;

import com.bytedance.hotfix.common.event.Event;
import com.bytedance.hotfix.runtime.Options;
import com.bytedance.hotfix.runtime.PatchEventReporter;
import java.io.File;

/* renamed from: X.1G6X, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G6X {
    public final /* synthetic */ C2331061G6j LIZ;
    public final /* synthetic */ long LIZIZ;
    public final /* synthetic */ String LIZJ;
    public final /* synthetic */ C2330991G6c LIZLLL;

    public final void LIZ(C1G6W c1g6w) {
        C1G6Z c1g6zLJ;
        C2331061G6j c2331061G6j = this.LIZ;
        C2330991G6c c2330991G6c = this.LIZLLL;
        Options options = c2330991G6c.LIZIZ;
        C2331091G6m c2331091G6m = c2330991G6c.LIZ;
        C0IH6 c0ih6 = c2330991G6c.LJFF;
        C2331051G6i c2331051G6iLIZIZ = c2331061G6j.LIZIZ();
        File file = c1g6w.LIZ;
        c2331051G6iLIZIZ.LIZ = file;
        c2331051G6iLIZIZ.LIZIZ = file.getAbsolutePath();
        if (c1g6w.LIZIZ && C444720HPf.LJ(c1g6w.LIZJ)) {
            c2331051G6iLIZIZ.LIZJ = true;
            File file2 = c1g6w.LIZJ;
            c2331051G6iLIZIZ.LIZLLL = file2;
            c2331051G6iLIZIZ.LJ = file2.getAbsolutePath();
        }
        if (c1g6w.LIZLLL && C444720HPf.LJ(c1g6w.LJ)) {
            c2331051G6iLIZIZ.LJFF = true;
            File file3 = c1g6w.LJ;
            c2331051G6iLIZIZ.LJI = file3;
            c2331051G6iLIZIZ.LJII = file3.getAbsolutePath();
        }
        C2331001G6d c2331001G6dLIZIZ = C2331001G6d.LIZIZ(c2331051G6iLIZIZ, options, c2331091G6m, c0ih6);
        long j = this.LIZIZ;
        Event eventLIZ = PatchEventReporter.LIZ(c2331001G6dLIZIZ.LIZJ, 1);
        eventLIZ.LIZLLL = j;
        eventLIZ.LJFF = true;
        eventLIZ.LJIIIIZZ();
        if (c2331001G6dLIZIZ.LIZJ.LJFF) {
            this.LIZLLL.getClass();
            c1g6zLJ = C2330991G6c.LJFF(c2331001G6dLIZIZ);
        } else {
            c1g6zLJ = this.LIZLLL.LJ(c2331001G6dLIZIZ);
        }
        if (c1g6zLJ.LIZ) {
            C2330991G6c c2330991G6c2 = this.LIZLLL;
            c2330991G6c2.getClass();
            synchronized (C2330991G6c.LJIILJJIL) {
                if (!c2330991G6c2.LJII.contains(c2331001G6dLIZIZ)) {
                    c2330991G6c2.LJII.put(c2331001G6dLIZIZ.LIZJ, c2331001G6dLIZIZ);
                    C2331031G6g c2331031G6g = c2330991G6c2.LIZLLL;
                    c2331031G6g.LIZIZ().add(c2331001G6dLIZIZ.LIZJ);
                    c2330991G6c2.LJIIIZ();
                    c2330991G6c2.LJI();
                }
            }
            C2331051G6i c2331051G6i = c2331001G6dLIZIZ.LIZJ;
            long j2 = this.LIZIZ;
            Event eventLIZLLL = PatchEventReporter.LIZLLL(c2331051G6i, 2);
            eventLIZLLL.LIZLLL = j2;
            eventLIZLLL.LJFF = true;
            eventLIZLLL.LJIIIIZZ();
        } else {
            C2331051G6i c2331051G6i2 = c2331001G6dLIZIZ.LIZJ;
            Throwable th = c1g6zLJ.LIZIZ;
            long j3 = this.LIZIZ;
            Event eventLIZLLL2 = PatchEventReporter.LIZLLL(c2331051G6i2, 1);
            eventLIZLLL2.LIZLLL = j3;
            eventLIZLLL2.LJII = th;
            eventLIZLLL2.LJIIIIZZ();
        }
        this.LIZLLL.LJIIIIZZ.remove(this.LIZJ);
    }

    public C1G6X(C2330991G6c c2330991G6c, C2331061G6j c2331061G6j, long j, String str) {
        this.LIZLLL = c2330991G6c;
        this.LIZ = c2331061G6j;
        this.LIZIZ = j;
        this.LIZJ = str;
    }
}
