package X;

import android.view.Choreographer;

/* renamed from: X.12fD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class ChoreographerFrameCallbackC19852812fD implements Choreographer.FrameCallback {
    public static final ChoreographerFrameCallbackC19852812fD a = new ChoreographerFrameCallbackC19852812fD();

    /* JADX WARN: Removed duplicated region for block: B:18:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0065  */
    @Override // android.view.Choreographer.FrameCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void doFrame(long r10) {
        /*
            r9 = this;
            r0 = 0
            X.C19853012fF.LIZJ = r0
            boolean r3 = X.C19853012fF.LIZLLL
            long r1 = java.lang.System.nanoTime()
            int r0 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r0 <= 0) goto Le
            r10 = r1
        Le:
            r7 = 16000000(0xf42400, double:7.9050503E-317)
            long r1 = r1 - r10
            long r7 = r7 - r1
            r6 = 1
            if (r3 == 0) goto L70
            java.lang.Long r0 = X.C19852212f7.LIZ
            if (r0 != 0) goto L38
            com.ss.android.ugc.aweme.kiwi.extension.QConfig r0 = X.C1672760tWR.LIZ()
            if (r0 == 0) goto L6e
            int r1 = r0.LJIIIIZZ()
            if (r6 > r1) goto L6c
            r0 = 17
            if (r1 >= r0) goto L6c
        L2a:
            r0 = 1
        L2b:
            r2 = 1000000(0xf4240, double:4.940656E-318)
            if (r0 == 0) goto L65
            long r0 = (long) r1
            long r0 = r0 * r2
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            X.C19852212f7.LIZ = r0
        L38:
            java.lang.Long r0 = X.C19852212f7.LIZ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            long r4 = r0.longValue()
        L41:
            java.util.concurrent.LinkedBlockingQueue<java.lang.Runnable> r1 = X.C19853012fF.LIZIZ
            boolean r0 = r1.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L74
            long r2 = java.lang.System.nanoTime()
            java.lang.Object r0 = r1.poll()
            java.lang.Runnable r0 = (java.lang.Runnable) r0
            if (r0 == 0) goto L5a
            r0.run()
        L5a:
            long r0 = java.lang.System.nanoTime()
            long r0 = r0 - r2
            long r7 = r7 - r0
            int r0 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r0 <= 0) goto L74
            goto L41
        L65:
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            X.C19852212f7.LIZ = r0
            goto L38
        L6c:
            r0 = 0
            goto L2b
        L6e:
            r1 = 1
            goto L2a
        L70:
            r4 = 8000000(0x7a1200, double:3.952525E-317)
            goto L41
        L74:
            java.util.concurrent.LinkedBlockingQueue<java.lang.Runnable> r0 = X.C19853012fF.LIZIZ
            boolean r0 = r0.isEmpty()
            r6 = r6 ^ r0
            if (r6 == 0) goto L80
            X.C19853012fF.LIZIZ()
        L80:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ChoreographerFrameCallbackC19852812fD.doFrame(long):void");
    }
}
