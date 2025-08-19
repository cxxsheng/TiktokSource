package X;

import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.widget.HorizontalScrollView;
import android.widget.OverScroller;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.base.LLog;
import com.relax.relaxui.behaviors.scroll.UIScrollView;
import defpackage.v2;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.1Eab, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2288181Eab extends C2288191Eac {
    public final /* synthetic */ C2288171Eaa s;

    @Override // android.widget.HorizontalScrollView
    public final int computeScrollDeltaToGetChildRectOnScreen(Rect rect) {
        if (!this.s.f4830t) {
            return super.computeScrollDeltaToGetChildRectOnScreen(rect);
        }
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.s.c.isEnableNewGesture()) {
            if (Boolean.FALSE.equals(this.s.b)) {
                return true;
            }
            if (motionEvent.getActionMasked() == 2) {
                C2288171Eaa c2288171Eaa = this.s;
                if (c2288171Eaa.b != null && !c2288171Eaa.a) {
                    motionEvent.setAction(0);
                    this.s.a = true;
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // X.C2288191Eac, android.widget.HorizontalScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        boolean zOnInterceptTouchEvent;
        Boolean bool;
        C2288171Eaa c2288171Eaa = this.s;
        if (!c2288171Eaa.i || (c2288171Eaa.c.isEnableNewGesture() && (((bool = this.s.b) == null || !bool.booleanValue()) && motionEvent.getActionMasked() != 0))) {
            zOnInterceptTouchEvent = false;
        } else {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C2288191Eac, android.widget.HorizontalScrollView
    public final void fling(int i) {
        C2288171Eaa c2288171Eaa = this.s;
        if (c2288171Eaa.A == 1) {
            c2288171Eaa.LJFF(2);
        }
        ArrayList<InterfaceC2288231Eag> arrayList = this.s.f4829m;
        if (arrayList != null) {
            Iterator<InterfaceC2288231Eag> it = arrayList.iterator();
            while (it.hasNext()) {
                InterfaceC2288231Eag next = it.next();
                if (next != null) {
                    next.onFling();
                }
            }
        }
        if (!this.s.x) {
            super.fling(i);
            return;
        }
        try {
            Field declaredField = HorizontalScrollView.class.getDeclaredField("mScroller");
            if (declaredField != null) {
                declaredField.setAccessible(true);
                OverScroller overScroller = (OverScroller) declaredField.get(this);
                if (overScroller != null) {
                    if (getChildCount() <= 0) {
                        return;
                    }
                    int width = (getWidth() - getPaddingRight()) - getPaddingLeft();
                    overScroller.fling(getScrollX(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), i, 0, 0, Math.max(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0).getWidth() - width), 0, 0, width / 2, 0);
                    postInvalidateOnAnimation();
                    return;
                }
                throw new Exception("failed to get mScroller in HorizontalScrollView");
            }
            throw new Exception("can not find mScroller field in HorizontalScrollView");
        } catch (Throwable th) {
            LLog.w("AndroidScrollView", th.getMessage());
            super.fling(i);
        }
    }

    @Override // X.C2288191Eac, android.widget.HorizontalScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        Boolean bool;
        C2288171Eaa c2288171Eaa = this.s;
        boolean zOnTouchEvent = false;
        if (c2288171Eaa.i) {
            if (c2288171Eaa.c.isEnableNewGesture() && (((bool = this.s.b) == null || !bool.booleanValue()) && motionEvent.getActionMasked() != 0)) {
                if (motionEvent.getAction() == 1) {
                    this.s.j = false;
                }
            } else {
                C2288171Eaa c2288171Eaa2 = this.s;
                if (motionEvent.getAction() == 2) {
                    z = true;
                } else {
                    z = false;
                }
                c2288171Eaa2.y = z;
                if (motionEvent.getAction() == 1) {
                    C2288171Eaa c2288171Eaa3 = this.s;
                    c2288171Eaa3.j = false;
                    c2288171Eaa3.y = false;
                    c2288171Eaa3.c.scrollToBounce(true);
                } else if (motionEvent.getAction() == 0) {
                    C2288171Eaa c2288171Eaa4 = this.s;
                    c2288171Eaa4.j = true;
                    c2288171Eaa4.c.recognizeGestureInternal(c2288171Eaa4.A);
                } else if (motionEvent.getAction() == 3) {
                    this.s.y = false;
                }
                try {
                    try {
                        zOnTouchEvent = super.onTouchEvent(motionEvent);
                    } catch (IllegalStateException e) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("CustomHorizontalScrollView onTouchEvent: ");
                        sb.append(motionEvent.getAction());
                        sb.append(", ");
                        sb.append(e.getMessage());
                        LLog.e("LynxUIScrollView", StringBuilderCache.release(sb));
                    }
                } catch (Throwable unused) {
                }
            }
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused2) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    @Override // X.C2288191Eac, android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedPreFling(float f, float f2) {
        boolean zDispatchNestedPreFling = super.dispatchNestedPreFling(f, f2);
        if (zDispatchNestedPreFling) {
            this.s.LJIIIZ(4);
        }
        return zDispatchNestedPreFling;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2288181Eab(C2288171Eaa c2288171Eaa, Context context, UIScrollView uIScrollView) {
        super(context, uIScrollView);
        this.s = c2288171Eaa;
    }

    @Override // X.C2288191Eac, android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedFling(float f, float f2, boolean z) {
        boolean zDispatchNestedFling = super.dispatchNestedFling(f, f2, z);
        if (zDispatchNestedFling) {
            this.s.LJIIIZ(4);
        }
        return zDispatchNestedFling;
    }

    @Override // X.C2288191Eac, android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        boolean zDispatchNestedPreScroll = super.dispatchNestedPreScroll(i, i2, iArr, iArr2);
        if (zDispatchNestedPreScroll) {
            this.s.LJIIIZ(4);
        }
        return zDispatchNestedPreScroll;
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        C2288171Eaa c2288171Eaa = this.s;
        if (i == c2288171Eaa.h) {
            return;
        }
        c2288171Eaa.h = getScrollX();
        C2288171Eaa c2288171Eaa2 = this.s;
        if (c2288171Eaa2.A == 0) {
            c2288171Eaa2.LJIIIIZZ();
        }
        ArrayList<InterfaceC2288231Eag> arrayList = this.s.f4829m;
        if (arrayList != null) {
            Iterator<InterfaceC2288231Eag> it = arrayList.iterator();
            while (it.hasNext()) {
                InterfaceC2288231Eag next = it.next();
                if (next != null) {
                    next.onScrollChanged(i, i2, i3, i4);
                }
            }
        }
        C2288171Eaa c2288171Eaa3 = this.s;
        if (!c2288171Eaa3.j && !c2288171Eaa3.s) {
            c2288171Eaa3.c.scrollToBounce(true);
        }
    }

    @Override // X.C2288191Eac, android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        boolean zDispatchNestedScroll = super.dispatchNestedScroll(i, i2, i3, i4, iArr);
        if (zDispatchNestedScroll) {
            this.s.LJIIIZ(4);
        }
        return zDispatchNestedScroll;
    }

    @Override // X.C2288191Eac, androidx.core.view.NestedScrollingChild2
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        boolean zDispatchNestedPreScroll = super.dispatchNestedPreScroll(i, i2, iArr, iArr2, i3);
        if (zDispatchNestedPreScroll) {
            this.s.LJIIIZ(4);
        }
        return zDispatchNestedPreScroll;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0088  */
    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLayout(boolean r6, int r7, int r8, int r9, int r10) {
        /*
            r5 = this;
            int r4 = r5.getScrollX()
            super.onLayout(r6, r7, r8, r9, r10)
            X.1Eaa r0 = r5.s
            boolean r0 = r0.i
            if (r0 != 0) goto Le
            return
        Le:
            int r0 = r5.getChildCount()
            r2 = 0
            if (r0 <= 0) goto L9b
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(r5, r2)
            int r1 = r0.getMeasuredWidth()
        L1d:
            int r9 = r9 - r7
            int r0 = r5.getPaddingLeft()
            int r9 = r9 - r0
            int r0 = r5.getPaddingRight()
            int r9 = r9 - r0
            int r1 = r1 - r9
            int r3 = java.lang.Math.max(r2, r1)
            X.1Eaa r0 = r5.s
            boolean r0 = r0.w
            r1 = 1
            if (r0 == 0) goto L68
            int r0 = androidx.core.view.ViewCompat.getLayoutDirection(r5)
            if (r0 != r1) goto L66
            r0 = r3
        L3b:
            r5.setScrollX(r0)
            X.1Eaa r1 = r5.s
            r1.w = r2
            int r0 = r5.getScrollX()
            r1.h = r0
        L48:
            X.1Eaa r0 = r5.s
            r0.v = r3
            X.1Eaf r0 = r5.r
            int r3 = r0.LJ
            boolean r0 = r5.c
            if (r0 == 0) goto L65
            if (r3 <= 0) goto L65
            int r0 = r5.getScrollX()
            if (r3 == r0) goto L65
            X.1Eaa r1 = r5.s
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(r5)
            r1.LJII(r3, r0, r2)
        L65:
            return
        L66:
            r0 = 0
            goto L3b
        L68:
            int r0 = androidx.core.view.ViewCompat.getLayoutDirection(r5)
            if (r0 != r1) goto L48
            boolean r0 = androidx.core.view.ViewCompat.isLaidOut(r5)
            if (r0 != 0) goto L88
            X.1Eaa r1 = r5.s
            int r0 = r1.v
            if (r0 != r3) goto L88
            int r0 = r1.h
            r5.setScrollX(r0)
        L7f:
            X.1Eaa r1 = r5.s
            int r0 = r5.getScrollX()
            r1.h = r0
            goto L48
        L88:
            X.1Eaa r0 = r5.s
            int r0 = r0.v
            if (r0 == r3) goto L7f
            if (r0 < 0) goto L7f
            int r0 = r3 - r0
            int r4 = r4 + r0
            int r0 = androidx.core.math.MathUtils.clamp(r4, r2, r3)
            r5.setScrollX(r0)
            goto L7f
        L9b:
            r1 = 0
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2288181Eab.onLayout(boolean, int, int, int, int):void");
    }

    @Override // X.C2288191Eac, androidx.core.view.NestedScrollingChild2
    public final boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr, int i5) {
        boolean zDispatchNestedScroll = super.dispatchNestedScroll(i, i2, i3, i4, iArr, i5);
        if (zDispatchNestedScroll) {
            this.s.LJIIIZ(4);
        }
        return zDispatchNestedScroll;
    }
}
