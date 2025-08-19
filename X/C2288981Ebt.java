package X;

import Y.ASListenerS5S0110000_49;
import android.util.TypedValue;
import android.view.View;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SnapHelper;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.1Ebt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2288981Ebt extends SnapHelper {
    public final int LIZ;
    public final int LIZIZ;
    public OrientationHelper LIZJ;
    public OrientationHelper LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public int LJII;
    public int LJIIIIZZ;
    public boolean LJIIIZ;
    public final ASListenerS5S0110000_49 LJIIJ = new ASListenerS5S0110000_49(this, 4);

    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LIZIZ() {
        /*
            r3 = this;
            int r0 = r3.LJFF
            r2 = -1
            if (r0 <= 0) goto L17
            int r1 = r3.LJII
            int r0 = r3.LIZIZ
            int r1 = r1 / r0
        La:
            int r1 = r1 + 1
        Lc:
            r0 = 0
            r3.LJFF = r0
            r3.LJI = r0
            if (r1 == r2) goto L16
            int r2 = r3.LIZ
            int r2 = r2 * r1
        L16:
            return r2
        L17:
            if (r0 >= 0) goto L1f
            int r1 = r3.LJII
            int r0 = r3.LIZIZ
            int r1 = r1 / r0
            goto Lc
        L1f:
            int r0 = r3.LJI
            if (r0 <= 0) goto L29
            int r1 = r3.LJIIIIZZ
            int r0 = r3.LJ
            int r1 = r1 / r0
            goto La
        L29:
            if (r0 >= 0) goto L31
            int r1 = r3.LJIIIIZZ
            int r0 = r3.LJ
            int r1 = r1 / r0
            goto Lc
        L31:
            r1 = -1
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2288981Ebt.LIZIZ():int");
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    public final void attachToRecyclerView(final RecyclerView recyclerView) {
        super.attachToRecyclerView(recyclerView);
        if (recyclerView != null) {
            recyclerView.addOnScrollListener(this.LJIIJ);
            TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.1Ebu
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C2288981Ebt c2288981Ebt = this.a;
                    recyclerView.getWidth();
                    c2288981Ebt.getClass();
                    this.a.LJ = recyclerView.getHeight();
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    public final View findSnapView(RecyclerView.LayoutManager layoutManager) {
        int iLIZIZ;
        if (this.LJIIIZ) {
            this.LJFF = 0;
            this.LJI = 0;
            this.LJIIIZ = false;
            return null;
        }
        if (layoutManager == null || (iLIZIZ = LIZIZ()) == -1) {
            return null;
        }
        RecyclerView.SmoothScroller smoothScrollerCreateScroller = createScroller(layoutManager);
        if (smoothScrollerCreateScroller != null) {
            smoothScrollerCreateScroller.setTargetPosition(iLIZIZ);
        }
        layoutManager.startSmoothScroll(smoothScrollerCreateScroller);
        return null;
    }

    public C2288981Ebt(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }

    public final int LIZ(View view, OrientationHelper orientationHelper) {
        return (orientationHelper.getDecoratedStart(view) - orientationHelper.getStartAfterPadding()) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    public final int[] calculateDistanceToFinalSnap(RecyclerView.LayoutManager layoutManager, View targetView) {
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        int[] iArr = new int[2];
        if (layoutManager.canScrollHorizontally()) {
            OrientationHelper orientationHelper = this.LIZLLL;
            if (orientationHelper == null || orientationHelper.getLayoutManager() != layoutManager) {
                this.LIZLLL = OrientationHelper.createHorizontalHelper(layoutManager);
            }
            OrientationHelper orientationHelper2 = this.LIZLLL;
            Intrinsics.checkNotNull(orientationHelper2);
            iArr[0] = LIZ(targetView, orientationHelper2);
            iArr[1] = 0;
        } else if (layoutManager.canScrollVertically()) {
            iArr[0] = 0;
            OrientationHelper orientationHelper3 = this.LIZJ;
            if (orientationHelper3 == null || orientationHelper3.getLayoutManager() != layoutManager) {
                this.LIZJ = OrientationHelper.createVerticalHelper(layoutManager);
            }
            OrientationHelper orientationHelper4 = this.LIZJ;
            Intrinsics.checkNotNull(orientationHelper4);
            iArr[1] = LIZ(targetView, orientationHelper4);
            return iArr;
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    public final int findTargetSnapPosition(RecyclerView.LayoutManager layoutManager, int i, int i2) {
        boolean z;
        int iLIZIZ = LIZIZ();
        if (iLIZIZ != -1) {
            z = true;
        } else {
            z = false;
        }
        this.LJIIIZ = z;
        return iLIZIZ;
    }
}
