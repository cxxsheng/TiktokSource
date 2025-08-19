package X;

import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dzg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2278251Dzg {
    public static final HashMap<String, C2278251Dzg> LJIIIZ = new HashMap<>();
    public boolean LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public PthreadTimer LJ;
    public InterfaceC1662260tFV LJII;
    public final List<C2278051DzM> LIZLLL = new ArrayList();
    public int LJFF = -1;
    public String LJI = "";
    public final List<InterfaceC2278471E0c> LJIIIIZZ = new ArrayList();

    public final void LIZIZ() {
        PthreadTimer pthreadTimer = this.LJ;
        if (pthreadTimer != null) {
            pthreadTimer.cancel();
        }
        this.LJ = null;
        this.LJII = null;
        ((ArrayList) this.LIZLLL).clear();
        this.LJFF = 0;
        this.LJI = "";
        this.LIZIZ = false;
        ((ArrayList) this.LJIIIIZZ).clear();
    }

    public final void LJFF() {
        if (!this.LIZ) {
            this.LIZJ = false;
            PthreadTimer pthreadTimer = this.LJ;
            if (pthreadTimer != null) {
                pthreadTimer.cancel();
                this.LJ = null;
                return;
            }
            return;
        }
        this.LIZJ = true;
        PthreadTimer pthreadTimer2 = new PthreadTimer("FormatLiveSubtitleManager");
        pthreadTimer2.schedule(new TransmitTimerTask() { // from class: X.1Dzj
            public CallbackRunnable _d_p;

            @Override // java.util.TimerTask, java.lang.Runnable
            public final void run() {
                try {
                    StackCarrier.replay(this);
                    LIZ();
                } finally {
                    StackCarrier.restore(this);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:38:0x00c0  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ() {
                /*
                    Method dump skipped, instructions count: 309
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2278281Dzj.LIZ():void");
            }
        }, 0L, 50L);
        this.LJ = pthreadTimer2;
    }

    public final void LIZJ(InterfaceC2278471E0c listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (((ArrayList) this.LJIIIIZZ).contains(listener)) {
            ((ArrayList) this.LJIIIIZZ).remove(listener);
        }
    }

    public final void LIZLLL(List<C2278051DzM> subtitleList) {
        Intrinsics.checkNotNullParameter(subtitleList, "subtitleList");
        ((ArrayList) this.LIZLLL).clear();
        ((ArrayList) this.LIZLLL).addAll(subtitleList);
        this.LJFF = 0;
        this.LJI = "";
    }

    public final void LJ(boolean z) {
        this.LIZ = z;
        if (!z) {
            this.LIZJ = false;
            PthreadTimer pthreadTimer = this.LJ;
            if (pthreadTimer != null) {
                pthreadTimer.cancel();
                this.LJ = null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<java.lang.Integer, java.lang.String> LIZ(long r10) {
        /*
            r9 = this;
            r1 = 0
            int r0 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            java.lang.String r3 = ""
            r7 = -1
            if (r0 > 0) goto L13
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
            r1.<init>(r0, r3)
            return r1
        L13:
            java.util.List<X.1DzM> r0 = r9.LIZLLL
            java.util.Iterator r8 = r0.iterator()
            r6 = 0
            r4 = -1
        L1b:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L5a
            java.lang.Object r1 = r8.next()
            int r5 = r6 + 1
            if (r6 >= 0) goto L2c
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L2c:
            X.1DzM r1 = (X.C2278051DzM) r1
            java.util.List<X.1DzM> r0 = r9.LIZLLL
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r0 = r0.size()
            int r0 = r0 + (-1)
            if (r6 != r0) goto L43
            long r0 = r1.LIZIZ
            int r2 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r2 < 0) goto L41
        L40:
            r4 = r6
        L41:
            r6 = r5
            goto L1b
        L43:
            long r0 = r1.LIZIZ
            int r2 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r2 < 0) goto L41
            java.util.List<X.1DzM> r0 = r9.LIZLLL
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r0 = r0.get(r5)
            X.1DzM r0 = (X.C2278051DzM) r0
            long r1 = r0.LIZIZ
            int r0 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r0 >= 0) goto L41
            goto L40
        L5a:
            if (r4 != r7) goto L66
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            r1.<init>(r0, r3)
            return r1
        L66:
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
            java.util.List<X.1DzM> r0 = r9.LIZLLL
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r0 = r0.get(r4)
            X.1DzM r0 = (X.C2278051DzM) r0
            java.lang.String r0 = r0.LIZ
            if (r0 == 0) goto L7b
            r3 = r0
        L7b:
            r2.<init>(r1, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2278251Dzg.LIZ(long):kotlin.Pair");
    }
}
