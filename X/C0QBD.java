package X;

import android.os.Handler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QBD, reason: invalid class name */
/* loaded from: classes8.dex */
public class C0QBD {
    public final Handler LIZ;
    public final C0QBF LIZIZ;
    public AbstractC670310QAw LIZJ;
    public boolean LIZLLL;
    public final Deque<AbstractC670310QAw> LJ;
    public final List<AbstractC670310QAw> LJFF;
    public final C0QBE LJI;

    public void LIZ() {
        ((LinkedList) this.LJ).clear();
        this.LIZLLL = false;
        Iterator it = ((ArrayList) this.LJFF).iterator();
        while (it.hasNext()) {
            ((AbstractC670310QAw) it.next()).LIZJ = false;
        }
        AbstractC670310QAw abstractC670310QAw = this.LIZJ;
        if (abstractC670310QAw != null) {
            abstractC670310QAw.LIZJ = false;
        }
        this.LIZJ = null;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0QBF] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0QBE] */
    public C0QBD(Handler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.LIZ = handler;
        this.LIZIZ = new Runnable() { // from class: X.0QBF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!this.a.LJ.isEmpty()) {
                    C0QBD c0qbd = this.a;
                    if (!c0qbd.LIZLLL) {
                        AbstractC670310QAw abstractC670310QAw = (AbstractC670310QAw) ((LinkedList) c0qbd.LJ).pollFirst();
                        this.a.LIZJ = abstractC670310QAw;
                        if (abstractC670310QAw != null) {
                            abstractC670310QAw.LIZ();
                        }
                    }
                }
            }
        };
        this.LJ = new LinkedList();
        this.LJFF = new ArrayList();
        this.LJI = new C0QB9() { // from class: X.0QBE
            @Override // X.C0QB9
            public final void LIZ(AbstractC670310QAw task) {
                Intrinsics.checkNotNullParameter(task, "task");
                ((ArrayList) this.LIZ.LJFF).add(task);
                this.LIZ.LIZLLL = true;
            }

            @Override // X.C0QB9
            public final void LIZIZ(AbstractC670310QAw task) {
                Intrinsics.checkNotNullParameter(task, "task");
                C0QBD c0qbd = this.LIZ;
                c0qbd.LIZLLL = false;
                ((ArrayList) c0qbd.LJFF).remove(task);
                C0QBD c0qbd2 = this.LIZ;
                QmiHandler.removeCallbacks2(c0qbd2.LIZ, c0qbd2.LIZIZ);
                C0QBD c0qbd3 = this.LIZ;
                c0qbd3.LIZ.post(c0qbd3.LIZIZ);
            }
        };
    }

    public void LIZIZ(final AbstractC670310QAw task, long j, final boolean z) {
        Intrinsics.checkNotNullParameter(task, "task");
        this.LIZ.postDelayed(new Runnable() { // from class: X.0QBC
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:38:0x00f0  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 294
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0QBC.run():void");
            }
        }, j);
    }
}
