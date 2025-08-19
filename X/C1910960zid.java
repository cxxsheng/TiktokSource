package X;

import android.view.View;
import com.bytedance.locallife.dito.core.DitoFragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zid, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1910960zid extends C1EB4 {
    public final /* synthetic */ DitoFragment LIZ;

    @Override // X.C1EB4
    public final void LIZJ() {
        this.LIZ.PV().LJJIJL().setValue(1);
    }

    @Override // X.C1EB4
    public final void LIZLLL() {
        this.LIZ.PV().LJJIJLIJ().setValue(1);
    }

    @Override // X.C1EB4
    public final void LJFF() {
        this.LIZ.PV().LJJJJIZL().setValue(1);
    }

    @Override // X.C1EB4
    public final void LJI() {
        this.LIZ.PV().LJJJJJ().setValue(1);
    }

    public C1910960zid(DitoFragment ditoFragment) {
        this.LIZ = ditoFragment;
    }

    @Override // X.C1EB4
    public final void LIZ(int i) {
        DitoFragment ditoFragment = this.LIZ;
        if (ditoFragment.K != i) {
            ditoFragment.K = i;
            ditoFragment.PV().LJJJI().setValue(Integer.valueOf(i));
        }
    }

    @Override // X.C1EB4
    public final void LIZIZ(int i) {
        DitoFragment ditoFragment = this.LIZ;
        if (ditoFragment.L != i) {
            ditoFragment.L = i;
            ditoFragment.PV().LJJJIL().setValue(Integer.valueOf(i));
        }
    }

    @Override // X.C1EB4
    public final void LJII(View bottomSheet, int i) {
        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        this.LIZ.PV().LJJJJI().setValue(Integer.valueOf(i));
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001a A[PHI: r0
      0x001a: PHI (r0v27 int) = (r0v3 int), (r0v28 int) binds: [B:38:0x00b8, B:8:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.C1EB4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(int r13, android.view.View r14) {
        /*
            r12 = this;
            r8 = r13
            java.lang.String r0 = "bottomSheet"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            com.bytedance.locallife.dito.core.DitoFragment r3 = r12.LIZ
            com.bytedance.locallife.dito.interact.AbstractInteractBehavior r2 = r3.gW()
            boolean r1 = r2 instanceof com.bytedance.locallife.dito.interact.BounceBehavior
            r0 = 0
            if (r1 == 0) goto Lc2
            com.bytedance.locallife.dito.interact.BounceBehavior r2 = (com.bytedance.locallife.dito.interact.BounceBehavior) r2
        L13:
            r4 = 0
            if (r2 == 0) goto Laa
            int r0 = r2.p
            if (r8 <= r0) goto Lbc
        L1a:
            int r2 = r8 - r0
        L1c:
            com.bytedance.locallife.dito.core.DitoFragment r0 = r12.LIZ
            com.bytedance.locallife.dito.core.viewmodel.DitoDataCenter r0 = r0.PV()
            X.0zqe r1 = r0.LJJJJ()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r1.setValue(r0)
            com.bytedance.locallife.dito.core.DitoFragment r0 = r12.LIZ
            androidx.recyclerview.widget.RecyclerView r0 = r0.l
            if (r0 == 0) goto L51
            androidx.recyclerview.widget.RecyclerView$LayoutManager r3 = r0.getLayoutManager()
            if (r3 == 0) goto L51
            com.bytedance.locallife.dito.core.DitoFragment r2 = r12.LIZ
            boolean r0 = r3 instanceof androidx.recyclerview.widget.LinearLayoutManager
            if (r0 == 0) goto L8f
            int[] r1 = r2.D
            androidx.recyclerview.widget.LinearLayoutManager r3 = (androidx.recyclerview.widget.LinearLayoutManager) r3
            int r0 = r3.findFirstVisibleItemPosition()
            r1[r4] = r0
            int[] r1 = r2.E
            int r0 = r3.findLastVisibleItemPosition()
            r1[r4] = r0
        L51:
            com.bytedance.locallife.dito.core.DitoFragment r0 = r12.LIZ
            com.bytedance.locallife.dito.core.viewmodel.DitoDataCenter r0 = r0.PV()
            X.0zqe r2 = r0.LJIJJLI()
            X.0zdq r3 = new X.0zdq
            com.bytedance.locallife.dito.core.DitoFragment r0 = r12.LIZ
            com.bytedance.locallife.dito.interact.AbstractInteractBehavior r1 = r0.gW()
            if (r1 == 0) goto L6f
            boolean r0 = r1 instanceof com.bytedance.locallife.dito.interact.BounceBehavior
            if (r0 == 0) goto L84
            com.bytedance.locallife.dito.interact.BounceBehavior r1 = (com.bytedance.locallife.dito.interact.BounceBehavior) r1
            int r0 = r1.p
        L6d:
            int r8 = r0 - r8
        L6f:
            com.bytedance.locallife.dito.core.DitoFragment r1 = r12.LIZ
            int[] r0 = r1.D
            r9 = r0[r4]
            int[] r0 = r1.E
            r10 = r0[r4]
            r5 = r4
            r6 = r4
            r7 = r4
            r11 = r4
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            r2.setValue(r3)
            return
        L84:
            boolean r0 = r1 instanceof com.bytedance.locallife.dito.interact.BounceExpandBehavior
            if (r0 == 0) goto L8d
            com.bytedance.locallife.dito.interact.BounceExpandBehavior r1 = (com.bytedance.locallife.dito.interact.BounceExpandBehavior) r1
            int r0 = r1.p
            goto L6d
        L8d:
            int r8 = -r8
            goto L6f
        L8f:
            boolean r0 = r3 instanceof androidx.recyclerview.widget.StaggeredGridLayoutManager
            if (r0 == 0) goto La0
            androidx.recyclerview.widget.StaggeredGridLayoutManager r3 = (androidx.recyclerview.widget.StaggeredGridLayoutManager) r3
            int[] r0 = r2.D
            r3.findFirstVisibleItemPositions(r0)
            int[] r0 = r2.E
            r3.findLastVisibleItemPositions(r0)
            goto L51
        La0:
            int[] r0 = r2.D
            r1 = -1
            r0[r4] = r1
            int[] r0 = r2.E
            r0[r4] = r1
            goto L51
        Laa:
            com.bytedance.locallife.dito.interact.AbstractInteractBehavior r1 = r3.gW()
            boolean r0 = r1 instanceof com.bytedance.locallife.dito.interact.BounceExpandBehavior
            if (r0 == 0) goto Lbf
            com.bytedance.locallife.dito.interact.BounceExpandBehavior r1 = (com.bytedance.locallife.dito.interact.BounceExpandBehavior) r1
            if (r1 == 0) goto Lbf
            int r0 = r1.p
            if (r8 <= r0) goto Lbc
            goto L1a
        Lbc:
            r2 = 0
            goto L1c
        Lbf:
            r2 = r8
            goto L1c
        Lc2:
            r2 = r0
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1910960zid.LJ(int, android.view.View):void");
    }
}
