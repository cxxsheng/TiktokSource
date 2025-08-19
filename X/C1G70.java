package X;

import com.bytedance.reparo.core.PatchEventReporter;
import com.bytedance.reparo.core.common.event.Event;
import com.bytedance.reparo.core.exception.PatchException;

/* renamed from: X.1G70, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G70 {
    public final /* synthetic */ C1G7B LIZ;
    public final /* synthetic */ long LIZIZ;
    public final /* synthetic */ String LIZJ;
    public final /* synthetic */ C1G72 LIZLLL;

    public final void LIZ(C1G7V c1g7v) {
        C1G7B c1g7b = this.LIZ;
        C1G72 c1g72 = this.LIZLLL;
        C1G8D c1g8d = c1g72.LIZIZ;
        C1G7Q c1g7q = c1g72.LIZ;
        InterfaceC459770Htk interfaceC459770Htk = c1g72.LJFF;
        C1G7C c1g7cLIZIZ = c1g7b.LIZIZ();
        c1g7cLIZIZ.LIZ = c1g7v.LIZ;
        if (c1g7v.LIZIZ && !C0HT2.LJI(c1g7v.LIZJ)) {
            c1g7cLIZIZ.LIZIZ = true;
            c1g7cLIZIZ.LIZJ = c1g7v.LIZJ;
        }
        if (c1g7v.LIZLLL && C0HT2.LJII(c1g7v.LJFF)) {
            c1g7cLIZIZ.LIZLLL = true;
            c1g7cLIZIZ.LJ = c1g7v.LJ;
            c1g7cLIZIZ.LJFF = c1g7v.LJFF;
        }
        C1G7F c1g7fLIZ = C1G7F.LIZ(c1g7cLIZIZ, c1g8d, c1g7q, interfaceC459770Htk);
        long j = this.LIZIZ;
        Event eventLIZ = PatchEventReporter.LIZ(c1g7fLIZ.LIZJ, 1);
        eventLIZ.LIZLLL = j;
        eventLIZ.LJFF = true;
        eventLIZ.LJIIIZ();
        C1G72 c1g722 = this.LIZLLL;
        c1g722.getClass();
        synchronized (C1G72.LJIILIIL) {
            if (!c1g722.LJII.contains(c1g7fLIZ)) {
                c1g722.LJII.put(c1g7fLIZ.LIZJ, c1g7fLIZ);
                C1G7L c1g7l = c1g722.LIZLLL;
                c1g7l.LIZIZ().add(c1g7fLIZ.LIZJ);
                c1g722.LJIIJ();
                c1g722.LJII();
            }
        }
        final C1G7C c1g7cLIZ = c1g7fLIZ.LIZJ.LIZ();
        C2331231G7a c2331231G7a = new C2331231G7a() { // from class: X.1FFP
            @Override // X.C2331231G7a
            public final void LIZJ() {
                C1G7C c1g7c = c1g7cLIZ;
                long j2 = this.LIZLLL.LIZIZ;
                Event eventLIZLLL = PatchEventReporter.LIZLLL(c1g7c, 2);
                eventLIZLLL.LIZLLL = j2;
                eventLIZLLL.LJFF = true;
                eventLIZLLL.LJIIIZ();
            }

            @Override // X.C2331231G7a
            public final void LIZIZ(PatchException patchException) {
                C1G7C c1g7c = c1g7cLIZ;
                long j2 = this.LIZLLL.LIZIZ;
                Event eventLIZLLL = PatchEventReporter.LIZLLL(c1g7c, 1);
                eventLIZLLL.LIZLLL = j2;
                eventLIZLLL.LJ(patchException);
                eventLIZLLL.LJIIIZ();
            }
        };
        if (c1g7fLIZ.LIZJ.LJ) {
            this.LIZLLL.getClass();
            C1G72.LJI(c1g7fLIZ, 1, c2331231G7a);
        } else {
            this.LIZLLL.LJFF(c1g7fLIZ, c2331231G7a);
        }
        this.LIZLLL.LJIIIIZZ.remove(this.LIZJ);
    }

    public C1G70(C1G72 c1g72, C1G7B c1g7b, long j, String str) {
        this.LIZLLL = c1g72;
        this.LIZ = c1g7b;
        this.LIZIZ = j;
        this.LIZJ = str;
    }
}
