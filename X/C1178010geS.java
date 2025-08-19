package X;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.partshow.widget.AnimationType;
import com.ss.android.ugc.aweme.partshow.widget.SearchPartShowScrollHelper;
import com.ss.android.ugc.aweme.partshow.widget.ShowState;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0geS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1178010geS implements InterfaceC1178030geU {
    public final View LIZ;
    public final MutableLiveData<ShowState> LIZIZ;
    public final MutableLiveData<Boolean> LIZJ;
    public final SearchPartShowScrollHelper LIZLLL;
    public final C1178250geq LJ;
    public final C1178240gep LJFF;
    public AbstractC1178230geo LJI;

    public final void LIZ() {
        if (Intrinsics.areEqual(this.LIZJ.getValue(), Boolean.FALSE) && this.LIZLLL.LJFF() != AnimationType.ANIMATION_PAGE_ENTER) {
            SearchPartShowScrollHelper searchPartShowScrollHelper = this.LIZLLL;
            searchPartShowScrollHelper.getClass();
            searchPartShowScrollHelper.LJ(AnimationType.ANIMATION_TO_FIX_FULL, searchPartShowScrollHelper.LIZ.getTranslationX(), 0.0f, 260L);
            this.LIZJ.setValue(Boolean.TRUE);
        }
    }

    public final InterfaceC1178030geU LIZIZ(MotionEvent motionEvent) {
        AbstractC1178230geo abstractC1178230geo;
        if (motionEvent != null && motionEvent.getActionMasked() == 0) {
            if (this.LIZIZ.getValue() == ShowState.STATE_FULL) {
                abstractC1178230geo = this.LJ;
            } else {
                abstractC1178230geo = this.LJFF;
            }
            this.LJI = abstractC1178230geo;
        }
        return this.LJI;
    }

    @Override // X.InterfaceC1178030geU
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Integer numValueOf;
        Float fValueOf;
        if (Intrinsics.areEqual(this.LIZJ.getValue(), Boolean.FALSE)) {
            boolean zOnInterceptTouchEvent = LIZIZ(motionEvent).onInterceptTouchEvent(motionEvent);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("action: ");
            Float fValueOf2 = null;
            if (motionEvent != null) {
                numValueOf = Integer.valueOf(motionEvent.getActionMasked());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(", x: ");
            if (motionEvent != null) {
                fValueOf = Float.valueOf(motionEvent.getX());
            } else {
                fValueOf = null;
            }
            sb.append(fValueOf);
            sb.append(", y: ");
            if (motionEvent != null) {
                fValueOf2 = Float.valueOf(motionEvent.getY());
            }
            sb.append(fValueOf2);
            sb.append(", handled: ");
            sb.append(zOnInterceptTouchEvent);
            Log.d("SearchPartShowGestureHandleHelper", StringBuilderCache.release(sb));
            return zOnInterceptTouchEvent;
        }
        return false;
    }

    @Override // X.InterfaceC1178030geU
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Integer numValueOf;
        Float fValueOf;
        if (Intrinsics.areEqual(this.LIZJ.getValue(), Boolean.FALSE)) {
            boolean zOnTouchEvent = LIZIZ(motionEvent).onTouchEvent(motionEvent);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("action: ");
            Float fValueOf2 = null;
            if (motionEvent != null) {
                numValueOf = Integer.valueOf(motionEvent.getActionMasked());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(", x: ");
            if (motionEvent != null) {
                fValueOf = Float.valueOf(motionEvent.getX());
            } else {
                fValueOf = null;
            }
            sb.append(fValueOf);
            sb.append(", y: ");
            if (motionEvent != null) {
                fValueOf2 = Float.valueOf(motionEvent.getY());
            }
            sb.append(fValueOf2);
            sb.append(", handled: ");
            sb.append(zOnTouchEvent);
            Log.d("SearchPartShowGestureHandleHelper", StringBuilderCache.release(sb));
            return zOnTouchEvent;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0geq] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0geo, X.0gep] */
    public C1178010geS(final View view, float f) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
        this.LIZIZ = new MutableLiveData<>(ShowState.STATE_PART);
        this.LIZJ = new MutableLiveData<>(Boolean.FALSE);
        InterfaceC1178200gel interfaceC1178200gel = new InterfaceC1178200gel() { // from class: X.0geR
            public DelegateAnimatorListener _d_p;

            @Override // X.InterfaceC1178200gel
            public final void onScroll(int i, int i2) {
            }

            @Override // X.InterfaceC1178200gel
            public final void onScrollStart() {
            }

            @Override // X.InterfaceC1178200gel
            public final void onScrollEnd() {
                ShowState showState;
                if (((int) this.a.LIZLLL.LIZ.getTranslationY()) == 0) {
                    showState = ShowState.STATE_FULL;
                } else if (((int) this.a.LIZLLL.LIZ.getTranslationY()) >= this.a.LIZLLL.LIZLLL) {
                    showState = ShowState.STATE_CLOSE;
                } else {
                    showState = ShowState.STATE_PART;
                }
                this.a.LIZIZ.setValue(showState);
            }

            @Override // X.InterfaceC1178200gel, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // X.InterfaceC1178200gel, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // X.InterfaceC1178200gel, android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // X.InterfaceC1178200gel, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // X.InterfaceC1178200gel, android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // X.InterfaceC1178200gel
            public final void LJIILIIL(Animator animation, View view2) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }
        };
        final SearchPartShowScrollHelper searchPartShowScrollHelper = new SearchPartShowScrollHelper(view, f);
        searchPartShowScrollHelper.LIZLLL(interfaceC1178200gel);
        this.LIZLLL = searchPartShowScrollHelper;
        this.LJ = new AbstractC1178230geo(view, searchPartShowScrollHelper) { // from class: X.0geq
            @Override // X.AbstractC1178230geo
            public final boolean LIZ(View v, int i, int i2, int i3, int i4) {
                Intrinsics.checkNotNullParameter(v, "v");
                return false;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(view, searchPartShowScrollHelper);
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(searchPartShowScrollHelper, "searchPartShowScroller");
            }

            @Override // X.AbstractC1178230geo
            public final boolean LIZIZ(View v, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(v, "v");
                return !LJ(v, false, i, i2, i3);
            }

            /* JADX WARN: Removed duplicated region for block: B:30:0x0084  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static boolean LJ(android.view.View r9, boolean r10, int r11, int r12, int r13) {
                /*
                    boolean r0 = r9 instanceof android.view.ViewGroup
                    r3 = 1
                    if (r0 == 0) goto L4f
                    int r8 = r9.getScrollX()
                    int r7 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(r9)
                    r5 = r9
                    android.view.ViewGroup r5 = (android.view.ViewGroup) r5
                    int r4 = r5.getChildCount()
                    int r4 = r4 - r3
                L15:
                    r0 = -1
                    if (r0 >= r4) goto L4f
                    android.view.View r6 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(r5, r4)
                    int r2 = r12 + r8
                    int r0 = r6.getLeft()
                    if (r2 < r0) goto L4c
                    int r0 = r6.getRight()
                    if (r2 >= r0) goto L4c
                    int r1 = r13 + r7
                    int r0 = r6.getTop()
                    if (r1 < r0) goto L4c
                    int r0 = r6.getBottom()
                    if (r1 >= r0) goto L4c
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
                    int r0 = r6.getLeft()
                    int r2 = r2 - r0
                    int r0 = r6.getTop()
                    int r1 = r1 - r0
                    boolean r0 = LJ(r6, r3, r11, r2, r1)
                    if (r0 == 0) goto L4c
                    return r3
                L4c:
                    int r4 = r4 + (-1)
                    goto L15
                L4f:
                    if (r10 == 0) goto L91
                    boolean r0 = r9 instanceof com.ss.ugc.android.cachalot.common.container.core.FeedRecyclerView
                    if (r0 == 0) goto L84
                    r2 = r9
                    androidx.recyclerview.widget.RecyclerView r2 = (androidx.recyclerview.widget.RecyclerView) r2
                    androidx.recyclerview.widget.RecyclerView$LayoutManager r1 = r2.getLayoutManager()
                    boolean r0 = r1 instanceof com.ss.ugc.android.cachalot.common.container.core.CachalotLayoutManager
                    if (r0 == 0) goto L84
                    com.alibaba.android.vlayout.ExposeLinearLayoutManagerEx r1 = (com.alibaba.android.vlayout.ExposeLinearLayoutManagerEx) r1
                    int r0 = -r11
                    if (r0 >= 0) goto L8a
                    int r0 = r1.getScrollDy()
                    int r0 = -r0
                    if (r0 <= 0) goto L91
                L6c:
                    bytekn.foundation.logger.Log r2 = bytekn.foundation.logger.Log.INSTANCE
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "canScrollVertically: "
                    r1.append(r0)
                    r1.append(r9)
                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    java.lang.String r0 = "FullShowGestureHandle"
                    r2.d(r0, r1)
                    return r3
                L84:
                    int r0 = -r11
                    boolean r0 = r9.canScrollVertically(r0)
                    goto L8e
                L8a:
                    boolean r0 = r2.canScrollVertically(r0)
                L8e:
                    if (r0 == 0) goto L91
                    goto L6c
                L91:
                    r3 = 0
                    return r3
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1178250geq.LJ(android.view.View, boolean, int, int, int):boolean");
            }
        };
        ?? r0 = new AbstractC1178230geo(view, searchPartShowScrollHelper) { // from class: X.0gep
            public int LJIIJ;

            @Override // X.AbstractC1178230geo
            public final boolean LIZIZ(View v, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(v, "v");
                return true;
            }

            @Override // X.AbstractC1178230geo
            public final void LIZJ(int i, int i2) {
                int i3 = this.LJIIJ;
                if (i3 != Integer.MIN_VALUE && i3 > 0) {
                    super.LIZJ(i, i2);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(view, searchPartShowScrollHelper);
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(searchPartShowScrollHelper, "searchPartShowScroller");
                this.LJIIJ = Integer.MIN_VALUE;
            }

            @Override // X.AbstractC1178230geo
            public final boolean LIZ(View v, int i, int i2, int i3, int i4) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.LJIIJ = i4;
                return !LJ(v, false, i, i2, i3);
            }

            public static boolean LJ(View view2, boolean z, int i, int i2, int i3) {
                int i4;
                if (view2 instanceof ViewGroup) {
                    int scrollX = view2.getScrollX();
                    int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view2);
                    ViewGroup viewGroup = (ViewGroup) view2;
                    for (int childCount = viewGroup.getChildCount() - 1; -1 < childCount; childCount--) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, childCount);
                        int i5 = i2 + scrollX;
                        if (i5 >= viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft() && i5 < viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getRight() && (i4 = i3 + iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY) >= viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop() && i4 < viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getBottom()) {
                            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                            if (LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, true, i, i5 - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft(), i4 - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop())) {
                                return true;
                            }
                        }
                    }
                }
                if (z && view2.canScrollHorizontally(-i)) {
                    return true;
                }
                return false;
            }
        };
        this.LJFF = r0;
        this.LJI = r0;
    }
}
