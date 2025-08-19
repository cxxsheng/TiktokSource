package X;

import android.view.MotionEvent;
import android.view.ViewConfiguration;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IKe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public abstract class AbstractC2385611IKe {
    public final InterfaceC2385641IKh LIZ;
    public final ArrayList<C2385661IKj> LIZIZ = new ArrayList<>();
    public final ArrayList<C1IK4> LIZJ = new ArrayList<>();
    public final float LIZLLL;
    public float LJ;
    public float LJFF;
    public float LJI;
    public int LJII;
    public boolean LJIIIIZZ;

    public abstract boolean LJFF(MotionEvent motionEvent);

    public abstract boolean LJI(MotionEvent motionEvent);

    public ArrayList<C2385661IKj> LIZ() {
        return this.LIZIZ;
    }

    public ArrayList<C1IK4> LIZJ() {
        return this.LIZJ;
    }

    public AbstractC2385611IKe(InterfaceC2385641IKh interfaceC2385641IKh) {
        this.LIZ = interfaceC2385641IKh;
        this.LIZLLL = ViewConfiguration.get(interfaceC2385641IKh.getViewContext()).getScaledTouchSlop();
    }

    public final boolean LIZIZ(C2385661IKj c2385661IKj) {
        Intrinsics.checkNotNullParameter(c2385661IKj, "<this>");
        if (!c2385661IKj.LIZ()) {
            return false;
        }
        float f = this.LJ;
        float f2 = this.LJFF;
        if (f <= c2385661IKj.LIZ || f >= c2385661IKj.LIZJ || f2 <= c2385661IKj.LIZIZ || f2 >= c2385661IKj.LIZLLL) {
            return false;
        }
        return true;
    }

    public final void LJ(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ev.getAction() == 1 || ev.getAction() == 3) {
            if (this.LJIIIIZZ) {
                this.LIZ.LJIIIIZZ(ev);
            }
            this.LJIIIIZZ = false;
            this.LIZ.cancel();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean LIZLLL(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            int r0 = r7.getAction()
            if (r0 != 0) goto L23
            X.1IKh r0 = r6.LIZ
            r0.LJFF(r7)
            float r0 = r7.getX()
            r6.LJ = r0
            float r0 = r7.getY()
            r6.LJFF = r0
            float r0 = r6.LJ
            r6.LJI = r0
            r0 = -1
            r6.LJII = r0
        L23:
            java.util.ArrayList r0 = r6.LIZ()
            java.util.Iterator r1 = r0.iterator()
        L2b:
            boolean r0 = r1.hasNext()
            r3 = 0
            if (r0 == 0) goto L3f
            java.lang.Object r0 = r1.next()
            X.1IKj r0 = (X.C2385661IKj) r0
            boolean r0 = r6.LIZIZ(r0)
            if (r0 == 0) goto L2b
            return r3
        L3f:
            java.util.ArrayList r0 = r6.LIZJ()
            java.util.Iterator r5 = r0.iterator()
        L47:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L8c
            java.lang.Object r4 = r5.next()
            X.1IK4 r4 = (X.C1IK4) r4
            int r0 = r7.getAction()
            if (r0 != 0) goto L71
            X.1IKh r0 = r6.LIZ
            android.content.Context r2 = r0.getViewContext()
            X.1IKh r0 = r6.LIZ
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r0.getCurrentAweme()
            r4.getClass()
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            r4.LJIIIIZZ = r2
            r4.LJII = r1
        L71:
            boolean r0 = r6.LIZIZ(r4)
            if (r0 == 0) goto L47
            boolean r0 = r4.LIZIZ(r7)
            if (r0 == 0) goto L47
            boolean r0 = r4.LIZJ(r7)
            if (r0 == 0) goto L47
            r6.LJ(r7)
            X.1IKh r0 = r6.LIZ
            r0.LIZ(r7)
            return r3
        L8c:
            X.1IKh r0 = r6.LIZ
            boolean r0 = r0.LJIIJJI(r7)
            r4 = 1
            if (r0 != 0) goto Ld2
            X.1IKh r3 = r6.LIZ
            java.lang.String r0 = "drawerLayoutHost"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            float r1 = r3.getCurrentOffset()
            r0 = 0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 == 0) goto Lcc
            float r2 = r7.getX()
            float r1 = r7.getY()
            int r0 = r3.getDrawerViewLeft()
            float r0 = (float) r0
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 <= 0) goto Lcc
            int r0 = r3.getVideoAreaTop()
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto Lcc
            int r0 = r3.getVideoAreaBottom()
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 >= 0) goto Lcc
        Lc8:
            r6.LJ(r7)
            return r4
        Lcc:
            X.1IKh r0 = r6.LIZ
            r0.LIZ(r7)
            goto Lc8
        Ld2:
            X.1IKh r0 = r6.LIZ
            r0.LIZJ(r7, r3)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC2385611IKe.LIZLLL(android.view.MotionEvent):boolean");
    }
}
