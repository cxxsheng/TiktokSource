package X;

import android.content.Context;
import android.util.DisplayMetrics;
import androidx.recyclerview.widget.LinearSmoothScroller;

/* renamed from: X.1ICk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2383591ICk extends LinearSmoothScroller {
    public final /* synthetic */ C2383611ICm LIZ;
    public final /* synthetic */ int LIZIZ;

    @Override // androidx.recyclerview.widget.LinearSmoothScroller
    public final int calculateDtToFit(int i, int i2, int i3, int i4, int i5) {
        return i3 - i;
    }

    @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.SmoothScroller
    public final void onStart() {
        super.onStart();
        this.LIZ.LJFF.g.LJLIIL().setValue(1);
    }

    @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.SmoothScroller
    public final void onStop() {
        super.onStop();
        this.LIZ.LJFF.g.LJLIIL().setValue(0);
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
    public C2383591ICk(C2383611ICm c2383611ICm, int i, Context context) {
        super(context);
        this.LIZ = c2383611ICm;
        this.LIZIZ = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00b9  */
    @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.SmoothScroller
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onTargetFound(android.view.View r8, androidx.recyclerview.widget.RecyclerView.State r9, androidx.recyclerview.widget.RecyclerView.SmoothScroller.Action r10) {
        /*
            r7 = this;
            java.lang.String r0 = "targetView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "state"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "action"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            int r0 = r7.getHorizontalSnapPreference()
            int r5 = r7.calculateDxToMakeVisible(r8, r0)
            X.1ICm r0 = r7.LIZ
            java.lang.String r0 = r0.LJIIIZ
            boolean r0 = X.C1912220zkf.LJIIIZ(r0)
            java.lang.String r3 = "DitoSmoothScrollHelper"
            if (r0 == 0) goto L4f
            X.1ICm r4 = r7.LIZ
            r4.getClass()
            com.bytedance.locallife.dito.Dito r0 = com.bytedance.locallife.dito.Dito.LIZ
            X.0zi0 r1 = com.bytedance.locallife.dito.Dito.LIZ()
            java.lang.Class<X.0zk6> r0 = X.InterfaceC1911870zk6.class
            java.lang.Object r6 = r1.LIZ(r0)
            X.0zk6 r6 = (X.InterfaceC1911870zk6) r6
            if (r6 == 0) goto Lb9
            java.lang.String r0 = r4.LJIIIZ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            android.view.View r1 = r6.LIZ(r8, r0)
            if (r1 == 0) goto Lb9
            androidx.recyclerview.widget.RecyclerView r0 = r4.LIZ
            android.view.ViewParent r0 = X.C2181451AIy.LIZ(r0, r8)
            int r0 = X.C2181451AIy.LIZIZ(r0, r1)
        L4d:
            r4.LJIIJJI = r0
        L4f:
            r0 = -1
            int r6 = r7.calculateDyToMakeVisible(r8, r0)
            int r0 = r7.LIZIZ
            int r6 = r6 + r0
            X.1ICm r0 = r7.LIZ
            int r0 = r0.LJIIJJI
            int r6 = r6 - r0
            X.0zrO r2 = X.C1916390zrO.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onTargetFound dx = "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = ", dy = "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = ", offset = "
            r1.append(r0)
            int r0 = r7.LIZIZ
            r1.append(r0)
            java.lang.String r0 = ", subViewOffset = "
            r1.append(r0)
            X.1ICm r0 = r7.LIZ
            int r0 = r0.LJIIJJI
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.d(r3, r0)
            int r1 = r5 * r5
            int r0 = r6 * r6
            int r1 = r1 + r0
            double r0 = (double) r1
            double r0 = java.lang.Math.sqrt(r0)
            int r4 = (int) r0
            int r3 = r7.calculateTimeForDeceleration(r4)
            if (r3 <= 0) goto La7
            int r2 = -r5
            int r1 = -r6
            android.view.animation.DecelerateInterpolator r0 = r7.mDecelerateInterpolator
            r10.update(r2, r1, r3, r0)
        La7:
            X.1ICm r0 = r7.LIZ
            X.0IUP r2 = r0.LJIIIIZZ
            if (r2 == 0) goto Lb1
            long r0 = (long) r3
            r2.LIZ(r0)
        Lb1:
            if (r4 != 0) goto Lb8
            X.1ICm r1 = r7.LIZ
            r0 = 1
            r1.LJIILIIL = r0
        Lb8:
            return
        Lb9:
            X.0zrO r2 = X.C1916390zrO.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "ditoViewDelegate"
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = ",targetView:"
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = " not found targetSubViewID:"
            r1.append(r0)
            java.lang.String r0 = r4.LJIIIZ
            r1.append(r0)
            java.lang.String r0 = " view target"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.e(r3, r0)
            r0 = 0
            goto L4d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2383591ICk.onTargetFound(android.view.View, androidx.recyclerview.widget.RecyclerView$State, androidx.recyclerview.widget.RecyclerView$SmoothScroller$Action):void");
    }
}
