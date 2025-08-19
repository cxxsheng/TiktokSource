package X;

import android.opengl.GLES20;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0wRZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1785060wRZ implements InterfaceC1785160wRj {
    public final int LIZ;
    public final int LIZIZ;
    public final List<InterfaceC1785170wRk> LIZJ = new ArrayList();
    public final List<InterfaceC1785170wRk> LIZLLL = new ArrayList();

    public final void LIZJ() {
        synchronized (this) {
            LIZLLL(this.LIZJ);
            LIZLLL(this.LIZLLL);
            synchronized (this.LIZJ) {
                Iterator it = ((ArrayList) this.LIZJ).iterator();
                while (it.hasNext()) {
                    C1785110wRe c1785110wRe = (C1785110wRe) ((InterfaceC1785170wRk) it.next());
                    c1785110wRe.lock();
                    int i = c1785110wRe.LIZ;
                    if (i > 0) {
                        boolean z = C1784140wQ5.LIZ;
                        GLES20.glDeleteTextures(1, new int[]{i}, 0);
                    }
                    c1785110wRe.LIZ = 0;
                    c1785110wRe.LIZJ = new C1785140wRh(c1785110wRe);
                    c1785110wRe.unlock();
                }
                ((ArrayList) this.LIZJ).clear();
            }
            synchronized (this.LIZLLL) {
                ((ArrayList) this.LIZLLL).clear();
                this.LIZLLL.notifyAll();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x008e A[PHI: r7
      0x008e: PHI (r7v2 X.0wRk) = (r7v1 X.0wRk), (r7v5 X.0wRk) binds: [B:10:0x001d, B:41:0x008c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC1785170wRk LIZIZ() {
        /*
            r8 = this;
            java.util.List<X.0wRk> r1 = r8.LIZLLL
            monitor-enter(r1)
            java.util.List<X.0wRk> r0 = r8.LIZLLL     // Catch: java.lang.Throwable -> L92
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> L92
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L92
            r5 = 0
            r6 = 0
            if (r0 <= 0) goto L1b
            java.util.List<X.0wRk> r0 = r8.LIZLLL     // Catch: java.lang.Throwable -> L92
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> L92
            java.lang.Object r7 = r0.remove(r6)     // Catch: java.lang.Throwable -> L92
            X.0wRk r7 = (X.InterfaceC1785170wRk) r7     // Catch: java.lang.Throwable -> L92
        L19:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L92
            goto L1d
        L1b:
            r7 = r5
            goto L19
        L1d:
            if (r7 != 0) goto L8e
            java.util.List<X.0wRk> r4 = r8.LIZJ
            monitor-enter(r4)
            java.util.List<X.0wRk> r0 = r8.LIZJ     // Catch: java.lang.Throwable -> L89
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> L89
            int r1 = r0.size()     // Catch: java.lang.Throwable -> L89
            r0 = 8
            r3 = 1
            if (r1 >= r0) goto L55
            int r2 = r8.LIZ     // Catch: java.lang.Throwable -> L89
            int r1 = r8.LIZIZ     // Catch: java.lang.Throwable -> L89
            if (r2 != 0) goto L41
            if (r1 != 0) goto L41
            boolean r0 = X.C1784140wQ5.LIZ     // Catch: java.lang.Throwable -> L89
            int[] r0 = new int[r3]     // Catch: java.lang.Throwable -> L89
            android.opengl.GLES20.glGenTextures(r3, r0, r6)     // Catch: java.lang.Throwable -> L89
            r0 = r0[r6]     // Catch: java.lang.Throwable -> L89
            goto L45
        L41:
            int r0 = X.C1784140wQ5.LIZIZ(r2, r1)     // Catch: java.lang.Throwable -> L89
        L45:
            if (r0 <= 0) goto L53
            X.0wRe r5 = new X.0wRe     // Catch: java.lang.Throwable -> L89
            r5.<init>(r0, r2, r1, r8)     // Catch: java.lang.Throwable -> L89
            java.util.List<X.0wRk> r0 = r8.LIZJ     // Catch: java.lang.Throwable -> L89
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> L89
            r0.add(r5)     // Catch: java.lang.Throwable -> L89
        L53:
            r7 = r5
            r3 = 0
        L55:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L89
            if (r3 == 0) goto L8c
            java.util.List<X.0wRk> r5 = r8.LIZLLL
            monitor-enter(r5)
            java.util.List<X.0wRk> r2 = r8.LIZLLL     // Catch: java.lang.InterruptedException -> L64 java.lang.Throwable -> L86
            r0 = 1000(0x3e8, float:1.401E-42)
            long r0 = (long) r0     // Catch: java.lang.InterruptedException -> L64 java.lang.Throwable -> L86
            r2.wait(r0)     // Catch: java.lang.InterruptedException -> L64 java.lang.Throwable -> L86
            goto L70
        L64:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.liv14.egl.tex58"
            java.lang.String r2 = "pol1"
            java.lang.String r1 = "java/lang/InterruptedException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L86
        L70:
            java.util.List<X.0wRk> r0 = r8.LIZLLL     // Catch: java.lang.Throwable -> L86
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> L86
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L86
            if (r0 <= 0) goto L84
            java.util.List<X.0wRk> r0 = r8.LIZLLL     // Catch: java.lang.Throwable -> L86
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> L86
            java.lang.Object r7 = r0.remove(r6)     // Catch: java.lang.Throwable -> L86
            X.0wRk r7 = (X.InterfaceC1785170wRk) r7     // Catch: java.lang.Throwable -> L86
        L84:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L86
            goto L8c
        L86:
            r0 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L86
            throw r0
        L89:
            r0 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L89
            throw r0
        L8c:
            if (r7 == 0) goto L91
        L8e:
            r7.addRef()
        L91:
            return r7
        L92:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L92
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1785060wRZ.LIZIZ():X.0wRk");
    }

    public static void LIZLLL(List list) {
        synchronized (list) {
            ((ArrayList) list).size();
        }
    }

    @Override // X.InterfaceC1785160wRj
    public final void LIZ(InterfaceC1785170wRk interfaceC1785170wRk) {
        synchronized (this.LIZLLL) {
            ((ArrayList) this.LIZLLL).add(interfaceC1785170wRk);
            this.LIZLLL.notifyAll();
        }
    }

    public C1785060wRZ(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
