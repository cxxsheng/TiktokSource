package Y;

import X.C1A20;
import X.C1A25;
import X.C1A26;
import X.C1A27;
import X.C1A29;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: classes41.dex */
public class ARunnableS94S0300000_45 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$1(ARunnableS94S0300000_45 aRunnableS94S0300000_45) {
        C1A26 c1a26 = (C1A26) aRunnableS94S0300000_45.l0;
        final C1A29 c1a29 = (C1A29) aRunnableS94S0300000_45.l1;
        final ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) aRunnableS94S0300000_45.l2;
        c1a26.getClass();
        try {
            C1A27 c1a27LIZ = C1A20.LIZ(c1a26.LIZ);
            if (c1a27LIZ != null) {
                C1A25 c1a25 = (C1A25) c1a27LIZ.LIZ;
                synchronized (c1a25.LIZLLL) {
                    c1a25.LJFF = threadPoolExecutor;
                }
                c1a27LIZ.LIZ.LIZ(new C1A29() { // from class: X.1A28
                    @Override // X.C1A29
                    public final void LIZ(Throwable th) {
                        try {
                            c1a29.LIZ(th);
                        } finally {
                            threadPoolExecutor.shutdown();
                        }
                    }

                    @Override // X.C1A29
                    public final void LIZIZ(C2297251EpE c2297251EpE) {
                        try {
                            c1a29.LIZIZ(c2297251EpE);
                        } finally {
                            threadPoolExecutor.shutdown();
                        }
                    }
                });
                return;
            }
            throw new RuntimeException("EmojiCompat font provider not available on this device.");
        } catch (Throwable th) {
            c1a29.LIZ(th);
            threadPoolExecutor.shutdown();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x0252  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void run$0(Y.ARunnableS94S0300000_45 r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 786
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ARunnableS94S0300000_45.run$0(Y.ARunnableS94S0300000_45):void");
    }

    public ARunnableS94S0300000_45(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
