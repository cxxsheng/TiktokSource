package X;

import android.view.animation.Interpolator;
import android.widget.OverScroller;
import com.bytedance.android.live.revlink.impl.pk.ui.PkItemExposeRecyclerViewOpt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.188Q, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C188Q implements Runnable {
    public CallbackRunnable _d_p;
    public final OverScroller a;
    public int b;
    public final /* synthetic */ PkItemExposeRecyclerViewOpt c;

    /* JADX WARN: Removed duplicated region for block: B:29:0x009e  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r18 = this;
            r2 = r18
            android.widget.OverScroller r1 = r2.a
            boolean r0 = r1.computeScrollOffset()
            if (r0 == 0) goto L6e
            int r3 = r1.getCurrY()
            int r0 = r2.b
            int r9 = r3 - r0
            r2.b = r3
            com.bytedance.android.live.revlink.impl.pk.ui.PkItemExposeRecyclerViewOpt r5 = r2.c
            r11 = 1
            boolean r0 = r5.canScrollVertically(r11)
            r0 = r0 ^ 1
            r6 = 0
            if (r0 == 0) goto L9e
            kotlin.sequences.Sequence r0 = com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJII(r5)
            java.lang.Object r3 = kotlin.sequences.SequencesKt.lastOrNull(r0)
            android.view.View r3 = (android.view.View) r3
            boolean r0 = r3 instanceof com.bytedance.android.live.uikit.viewpager.SSViewPager
            if (r0 == 0) goto L9e
            androidx.viewpager.widget.ViewPager r3 = (androidx.viewpager.widget.ViewPager) r3
            int r4 = r3.getCurrentItem()
            java.lang.Integer r0 = r5.o
            if (r0 == 0) goto L71
            int r0 = r0.intValue()
            if (r0 == r4) goto L71
            X.188Q r3 = r5.h
            r3.b = r6
            android.widget.OverScroller r0 = r3.a
            r0.abortAnimation()
            com.bytedance.android.live.revlink.impl.pk.ui.PkItemExposeRecyclerViewOpt r0 = r3.c
            t.TimonTransmit.android_view_View_removeCallbacks(r0, r3)
            com.bytedance.android.live.revlink.impl.pk.ui.PkItemExposeRecyclerViewOpt r0 = r3.c
            r0.stopNestedScroll(r11)
        L51:
            int r3 = r1.getCurrY()
            int r0 = r1.getFinalY()
            if (r3 != r0) goto L6f
            r3 = 1
        L5c:
            boolean r0 = r1.isFinished()
            if (r0 != 0) goto L6e
            if (r3 != 0) goto L6e
            com.bytedance.android.live.revlink.impl.pk.ui.PkItemExposeRecyclerViewOpt r0 = r2.c
            t.TimonTransmit.android_view_View_removeCallbacks(r0, r2)
            com.bytedance.android.live.revlink.impl.pk.ui.PkItemExposeRecyclerViewOpt r0 = r2.c
            androidx.core.view.ViewCompat.postOnAnimation(r0, r2)
        L6e:
            return
        L6f:
            r3 = 0
            goto L5c
        L71:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            r5.o = r0
            androidx.viewpager.widget.PagerAdapter r3 = r3.getAdapter()
            boolean r0 = r3 instanceof androidx.fragment.app.FragmentPagerAdapter
            if (r0 == 0) goto L9e
            androidx.fragment.app.FragmentPagerAdapter r3 = (androidx.fragment.app.FragmentPagerAdapter) r3
            androidx.fragment.app.Fragment r3 = r3.getItem(r4)
            java.lang.String r0 = "getItem(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            android.view.View r3 = r3.getView()
            boolean r0 = r3 instanceof androidx.recyclerview.widget.RecyclerView
            if (r0 == 0) goto L9e
            androidx.recyclerview.widget.RecyclerView r3 = (androidx.recyclerview.widget.RecyclerView) r3
            boolean r0 = r3.canScrollVertically(r9)
            if (r0 == 0) goto L9e
            r3.scrollBy(r6, r9)
            goto L51
        L9e:
            int[] r15 = r5.j
            r15[r6] = r6
            r15[r11] = r6
            int[] r0 = r5.i
            r12 = r5
            r13 = r6
            r14 = r9
            r17 = r11
            r16 = r0
            boolean r0 = r12.dispatchNestedPreScroll(r13, r14, r15, r16, r17)
            if (r0 == 0) goto Lbf
            int[] r0 = r5.j
            r0 = r0[r11]
            int r9 = r9 - r0
            android.view.ViewParent r0 = r5.getParent()
            r0.requestDisallowInterceptTouchEvent(r11)
        Lbf:
            r5.l = r6
            r5.scrollBy(r6, r9)
            boolean r0 = r5.l
            if (r0 != 0) goto L51
            r10 = 0
            r7 = r6
            r8 = r6
            r5.dispatchNestedScroll(r6, r7, r8, r9, r10, r11)
            goto L51
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C188Q.run():void");
    }

    public C188Q(PkItemExposeRecyclerViewOpt pkItemExposeRecyclerViewOpt) {
        this.c = pkItemExposeRecyclerViewOpt;
        this.a = new OverScroller(pkItemExposeRecyclerViewOpt.getContext(), new Interpolator() { // from class: X.188T
            @Override // android.animation.TimeInterpolator
            public final float getInterpolation(float f) {
                float f2 = f - 1.0f;
                return (f2 * f2 * f2 * f2 * f2) + 1.0f;
            }
        });
    }
}
