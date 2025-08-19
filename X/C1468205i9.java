package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05i9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1468205i9 implements InterfaceC1467405i1 {
    public final List<C1468405iB> LIZ = new ArrayList();
    public CountDownTimerC1468305iA LIZIZ;
    public long LIZJ;

    public final void LIZJ() {
        CountDownTimerC1468305iA countDownTimerC1468305iA = this.LIZIZ;
        if (countDownTimerC1468305iA != null) {
            countDownTimerC1468305iA.cancel();
        }
        this.LIZIZ = null;
    }

    @Override // X.InterfaceC1467405i1
    public final void LIZ(InterfaceC1468505iC listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (((ArrayList) this.LIZ).isEmpty()) {
            LIZJ();
            return;
        }
        Iterator it = ((ArrayList) this.LIZ).iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (Intrinsics.areEqual(((C1468405iB) it.next()).LIZ, listener)) {
                if (i >= 0 && i < ((ArrayList) this.LIZ).size()) {
                    ((ArrayList) this.LIZ).remove(i);
                }
            } else {
                i++;
            }
        }
        if (((ArrayList) this.LIZ).isEmpty()) {
            LIZJ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0087  */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.05iA, android.os.CountDownTimer, java.lang.Object] */
    @Override // X.InterfaceC1467405i1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(long r7, X.InterfaceC1468505iC r9) {
        /*
            r6 = this;
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            long r1 = java.lang.System.currentTimeMillis()
            int r0 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r0 > 0) goto L11
            r9.onFinish()
            return
        L11:
            java.util.List<X.05iB> r0 = r6.LIZ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r2 = r0.iterator()
            r1 = 0
        L1a:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L34
            java.lang.Object r0 = r2.next()
            X.05iB r0 = (X.C1468405iB) r0
            X.05iC r0 = r0.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r9)
            if (r0 == 0) goto L31
            if (r1 < 0) goto L34
            return
        L31:
            int r1 = r1 + 1
            goto L1a
        L34:
            java.util.List<X.05iB> r1 = r6.LIZ
            X.05iB r0 = new X.05iB
            r0.<init>(r7, r9)
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            r1.add(r0)
            java.util.List<X.05iB> r0 = r6.LIZ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L4e
            r6.LIZJ()
        L4d:
            return
        L4e:
            kotlin.jvm.internal.Ref$LongRef r3 = new kotlin.jvm.internal.Ref$LongRef
            r3.<init>()
            java.util.List<X.05iB> r0 = r6.LIZ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r4 = r0.iterator()
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L87
            java.lang.Object r0 = r4.next()
            X.05iB r0 = (X.C1468405iB) r0
            long r0 = r0.LIZIZ
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
        L6d:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L8a
            java.lang.Object r0 = r4.next()
            X.05iB r0 = (X.C1468405iB) r0
            long r0 = r0.LIZIZ
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
            int r0 = r2.compareTo(r1)
            if (r0 >= 0) goto L6d
            r2 = r1
            goto L6d
        L87:
            r4 = 0
            goto L90
        L8a:
            if (r2 == 0) goto L87
            long r4 = r2.longValue()
        L90:
            long r0 = java.lang.System.currentTimeMillis()
            long r4 = r4 - r0
            r3.element = r4
            long r1 = r6.LIZJ
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 <= 0) goto La0
            r6.LIZJ()
        La0:
            X.05iA r0 = r6.LIZIZ
            if (r0 != 0) goto L4d
            long r0 = r3.element
            r6.LIZJ = r0
            X.05iA r0 = new X.05iA
            r0.<init>(r3, r6)
            r6.LIZIZ = r0
            com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier.captureAndSet(r0)
            r0.start()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1468205i9.LIZIZ(long, X.05iC):void");
    }
}
