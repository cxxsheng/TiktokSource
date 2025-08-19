package X;

import android.content.Context;
import android.util.DisplayMetrics;
import androidx.recyclerview.widget.LinearSmoothScroller;

/* renamed from: X.1ICj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2383581ICj extends LinearSmoothScroller {
    public final /* synthetic */ C2383601ICl LIZ;
    public final /* synthetic */ int LIZIZ;

    @Override // androidx.recyclerview.widget.LinearSmoothScroller
    public final int calculateDtToFit(int i, int i2, int i3, int i4, int i5) {
        return i3 - i;
    }

    @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.SmoothScroller
    public final void onStart() {
        super.onStart();
        this.LIZ.LJFF.g.LJLIIIL().setValue(1);
    }

    @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.SmoothScroller
    public final void onStop() {
        super.onStop();
        this.LIZ.LJFF.g.LJLIIIL().setValue(0);
    }

    @Override // androidx.recyclerview.widget.LinearSmoothScroller
    public final float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
        float f = this.LIZ.LIZLLL;
        float fCalculateSpeedPerPixel = super.calculateSpeedPerPixel(displayMetrics);
        if (f > 0.0f) {
            return fCalculateSpeedPerPixel / this.LIZ.LIZLLL;
        }
        return fCalculateSpeedPerPixel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2383581ICj(C2383601ICl c2383601ICl, int i, Context context) {
        super(context);
        this.LIZ = c2383601ICl;
        this.LIZIZ = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0084  */
    @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.SmoothScroller
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onTargetFound(android.view.View r7, androidx.recyclerview.widget.RecyclerView.State r8, androidx.recyclerview.widget.RecyclerView.SmoothScroller.Action r9) {
        /*
            r6 = this;
            java.lang.String r0 = "targetView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "state"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "action"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            X.1ICl r0 = r6.LIZ
            java.lang.String r0 = r0.LJIIIZ
            boolean r0 = com.bytedance.ies.ugc.aweme.dito.utils.DitoExtUtilsKt.isNotNullOrEmpty(r0)
            if (r0 == 0) goto L45
            X.1ICl r3 = r6.LIZ
            r3.getClass()
            com.bytedance.ies.ugc.aweme.dito.Dito r0 = com.bytedance.ies.ugc.aweme.dito.Dito.LIZ
            X.0zl1 r1 = com.bytedance.ies.ugc.aweme.dito.Dito.LIZ()
            java.lang.Class<X.0znI> r0 = X.InterfaceC1913850znI.class
            java.lang.Object r4 = r1.LIZ(r0)
            X.0znI r4 = (X.InterfaceC1913850znI) r4
            if (r4 == 0) goto L84
            java.lang.String r0 = r3.LJIIIZ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            android.view.View r1 = r4.LIZ(r7, r0)
            if (r1 == 0) goto L84
            androidx.recyclerview.widget.RecyclerView r0 = r3.LIZ
            android.view.ViewParent r0 = X.C2181441AIx.LIZ(r0, r7)
            int r0 = X.C2181441AIx.LIZIZ(r0, r1)
        L43:
            r3.LJIIJ = r0
        L45:
            int r0 = r6.getHorizontalSnapPreference()
            int r2 = r6.calculateDxToMakeVisible(r7, r0)
            r0 = -1
            int r5 = r6.calculateDyToMakeVisible(r7, r0)
            int r0 = r6.LIZIZ
            int r5 = r5 + r0
            X.1ICl r0 = r6.LIZ
            int r0 = r0.LJIIJ
            int r5 = r5 - r0
            int r1 = r2 * r2
            int r0 = r5 * r5
            int r1 = r1 + r0
            double r0 = (double) r1
            double r0 = java.lang.Math.sqrt(r0)
            int r4 = (int) r0
            int r3 = r6.calculateTimeForDeceleration(r4)
            if (r3 <= 0) goto L72
            int r2 = -r2
            int r1 = -r5
            android.view.animation.DecelerateInterpolator r0 = r6.mDecelerateInterpolator
            r9.update(r2, r1, r3, r0)
        L72:
            X.1ICl r0 = r6.LIZ
            X.0IUN r2 = r0.LJIIIIZZ
            if (r2 == 0) goto L7c
            long r0 = (long) r3
            r2.LIZ(r0)
        L7c:
            if (r4 != 0) goto L83
            X.1ICl r1 = r6.LIZ
            r0 = 1
            r1.LJIILIIL = r0
        L83:
            return
        L84:
            X.0zrq r2 = X.C1916670zrq.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "ditoViewDelegate"
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = ",targetView:"
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = " not found targetSubViewID:"
            r1.append(r0)
            java.lang.String r0 = r3.LJIIIZ
            r1.append(r0)
            java.lang.String r0 = " view target"
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "DitoSmoothScrollHelper"
            r2.e(r0, r1)
            r0 = 0
            goto L43
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2383581ICj.onTargetFound(android.view.View, androidx.recyclerview.widget.RecyclerView$State, androidx.recyclerview.widget.RecyclerView$SmoothScroller$Action):void");
    }
}
