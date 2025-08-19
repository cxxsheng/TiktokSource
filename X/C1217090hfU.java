package X;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.Scroller;
import androidx.core.view.NestedScrollingChild2;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;

/* renamed from: X.0hfU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1217090hfU extends ViewGroup implements NestedScrollingChild2 {
    public static final int[] x = {R.attr.enabled};
    public View a;
    public final int b;
    public InterfaceC1195480h6d c;
    public float d;
    public float e;
    public boolean f;
    public int g;
    public final int h;
    public float i;
    public int j;
    public int k;
    public final NestedScrollingChildHelper l;

    /* renamed from: m, reason: collision with root package name */
    public final Scroller f3080m;
    public float n;
    public int o;
    public float p;
    public float q;
    public boolean r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public DuxTextView f3081t;
    public View u;
    public InterfaceC1195470h6c v;
    public boolean w;

    public float getDistanceToTrigger() {
        return this.d;
    }

    public float getTargetDragDistance() {
        return this.e;
    }

    public View getHeaderView() {
        View view = this.u;
        if (view != null) {
            return view;
        }
        return this.f3081t;
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean isNestedScrollingEnabled() {
        return this.l.isNestedScrollingEnabled();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.i = 0.0f;
        invalidate();
    }

    public final void LIZ() {
        if (this.a == null) {
            for (int i = 0; i < getChildCount(); i++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
                if (!viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.equals(getHeaderView())) {
                    this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                    return;
                }
            }
        }
    }

    @Override // android.view.View
    public final void computeScroll() {
        if (this.f3080m.computeScrollOffset()) {
            scrollTo(this.f3080m.getCurrX(), this.f3080m.getCurrY());
            invalidate();
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        super.setBackgroundColor(i);
    }

    public void setDistanceToTriggerSync(int i) {
        this.d = i;
    }

    public void setDoNotCatchException(boolean z) {
        this.f = z;
    }

    public void setEnableDeltaX(boolean z) {
        this.w = z;
    }

    public void setListener(InterfaceC1195480h6d interfaceC1195480h6d) {
        this.c = interfaceC1195480h6d;
    }

    public void setMoveToStartDuration(int i) {
        this.g = i;
    }

    public void setOnChildScrollUpCallback(InterfaceC1195470h6c interfaceC1195470h6c) {
        this.v = interfaceC1195470h6c;
    }

    public void setTargetDragDistance(float f) {
        this.e = f;
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean hasNestedScrollingParent(int i) {
        return this.l.hasNestedScrollingParent(i);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void setNestedScrollingEnabled(boolean z) {
        this.l.setNestedScrollingEnabled(z);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final void stopNestedScroll(int i) {
        this.l.stopNestedScroll(i);
    }

    private void setHeaderViewVisible(int i) {
        if (i != this.j) {
            this.j = i;
            getHeaderView().setVisibility(i);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (!z) {
            this.i = 0.0f;
            invalidate();
        }
    }

    public void setHeaderView(View view) {
        if (view != null) {
            this.u = view;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, this.f3081t);
            addView(this.u);
        }
    }

    public final void LIZIZ(float f) {
        float f2;
        float fAbs = Math.abs(f);
        setHeaderViewVisible(0);
        float fAtan = (float) (((this.d * ((float) Math.atan(fAbs / this.d))) * 2.0f) / 3.141592653589793d);
        this.i = fAtan;
        int i = this.k;
        if (i <= 0) {
            f2 = -fAtan;
        } else {
            f2 = fAtan;
        }
        InterfaceC1195480h6d interfaceC1195480h6d = this.c;
        if (interfaceC1195480h6d != null) {
            interfaceC1195480h6d.LIZ(fAtan, i);
        }
        scrollTo(0, (int) f2);
        invalidate();
    }

    public C1217090hfU(Context context) throws SecurityException {
        super(context, null);
        this.d = -1.0f;
        this.e = -1.0f;
        this.f = true;
        this.g = CameraPositionSearchWaitTime.DEFAULT;
        this.s = -1;
        this.b = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f3080m = new Scroller(context, new AccelerateDecelerateInterpolator());
        setWillNotDraw(false);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        ViewCompat.setChildrenDrawingOrderEnabled(this, true);
        float f = displayMetrics.density;
        this.d = (int) (180.0f * f);
        this.e = (int) (60.0f * f);
        this.h = (int) (f * 16.0f);
        this.l = new NestedScrollingChildHelper(this);
        setNestedScrollingEnabled(true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, x);
        setEnabled(typedArrayObtainStyledAttributes.getBoolean(0, true));
        typedArrayObtainStyledAttributes.recycle();
        DuxTextView duxTextView = new DuxTextView(getContext(), null, 0);
        this.f3081t = duxTextView;
        duxTextView.setText("下拉");
        this.f3081t.setTextSize(11.0f);
        this.f3081t.setGravity(17);
        addView(this.f3081t);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0055  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            r6.LIZ()
            int r2 = androidx.core.view.MotionEventCompat.getActionMasked(r7)
            boolean r0 = r6.isEnabled()
            r3 = 0
            if (r0 == 0) goto L34
            if (r2 == 0) goto L5a
            r0 = 1
            r1 = -1
            if (r2 == r0) goto L55
            r0 = 2
            if (r2 == r0) goto L3f
            r0 = 3
            if (r2 == r0) goto L55
            r0 = 6
            if (r2 != r0) goto L32
            int r2 = androidx.core.view.MotionEventCompat.getActionIndex(r7)
            int r1 = r7.getPointerId(r2)
            int r0 = r6.s
            if (r1 != r0) goto L32
            if (r2 != 0) goto L2c
            r3 = 1
        L2c:
            int r0 = r7.getPointerId(r3)
            r6.s = r0
        L32:
            boolean r3 = r6.r
        L34:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            if (r0 == 0) goto La4
            boolean r5 = r0.booleanValue()
            goto L85
        L3f:
            int r0 = r6.s
            if (r0 == r1) goto L34
            int r0 = r7.findPointerIndex(r0)
            if (r0 < 0) goto L34
            float r1 = r7.getX(r0)
            float r0 = r7.getY(r0)
            r6.LIZJ(r1, r0)
            goto L32
        L55:
            r6.r = r3
            r6.s = r1
            goto L32
        L5a:
            int r0 = r7.getPointerId(r3)
            r6.s = r0
            r6.r = r3
            int r2 = r7.findPointerIndex(r0)
            if (r2 < 0) goto L34
            float r1 = r7.getY(r2)
            r6.p = r1
            int r0 = r6.b
            float r0 = (float) r0
            float r1 = r1 + r0
            r6.n = r1
            float r0 = r7.getY()
            int r1 = (int) r0
            int r0 = r6.b
            int r1 = r1 + r0
            r6.o = r1
            float r0 = r7.getX(r2)
            r6.q = r0
            goto L32
        L85:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L97
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L97
            if (r0 == 0) goto La3
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L97
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L97
            if (r0 == 0) goto La3
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> L97
            return r5
        L97:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.sea.v.ScrollPageView"
            java.lang.String r0 = "com_ss_android_ugc_aweme_search_view_ScrollPageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        La3:
            return r5
        La4:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1217090hfU.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x008b  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r14) {
        /*
            Method dump skipped, instructions count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1217090hfU.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedPreFling(float f, float f2) {
        return this.l.dispatchNestedPreFling(f, f2);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean startNestedScroll(int i, int i2) {
        return this.l.startNestedScroll(i, i2);
    }

    public final void LIZJ(float f, float f2) {
        boolean z;
        boolean zCanScrollVertically;
        float f3 = f2 - this.p;
        float fAbs = Math.abs(f - this.q);
        if (this.w && fAbs / f3 >= 1.0f) {
            z = false;
        } else {
            z = true;
        }
        this.k = (int) (-Math.signum(f3));
        if (Math.abs(f3) > this.b && z) {
            int i = this.k;
            InterfaceC1195470h6c interfaceC1195470h6c = this.v;
            if (interfaceC1195470h6c != null) {
                zCanScrollVertically = interfaceC1195470h6c.LIZ(i);
            } else {
                zCanScrollVertically = this.a.canScrollVertically(i);
            }
            if (!zCanScrollVertically) {
                this.r = true;
                return;
            }
        }
        this.r = false;
        this.i = 0.0f;
        this.f3080m.abortAnimation();
        scrollTo(0, 0);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.a == null) {
            LIZ();
        }
        View view = this.a;
        if (view == null) {
            return;
        }
        try {
            view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.v.ScrollPageView", "omea", "java/lang/IllegalStateException", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
            ExceptionMonitor.ensureNotReachHere(e, "ScrollPageView");
            if (this.f) {
                throw e;
            }
        }
        View headerView = getHeaderView();
        if (headerView != null) {
            headerView.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec((int) this.d, Integer.MIN_VALUE));
        }
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedFling(float f, float f2, boolean z) {
        return this.l.dispatchNestedFling(f, f2, z);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        return this.l.dispatchNestedPreScroll(i, i2, iArr, iArr2, i3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) throws Exception {
        int i5;
        int i6;
        int i7;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() == 0) {
            return;
        }
        if (this.a == null) {
            LIZ();
        }
        View view = this.a;
        if (view == null) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        try {
            view.layout(paddingLeft, paddingTop, ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.v.ScrollPageView", "olay", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
            ExceptionMonitor.ensureNotReachHere(e, "ScrollPageView");
            if (this.f) {
                throw e;
            }
        }
        View headerView = getHeaderView();
        if (headerView != null) {
            ViewGroup.LayoutParams layoutParams = headerView.getLayoutParams();
            int i8 = this.h;
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                i5 = marginLayoutParams.bottomMargin;
                i8 = marginLayoutParams.topMargin;
            } else {
                i5 = i8;
            }
            int measuredWidth2 = headerView.getMeasuredWidth();
            int measuredHeight2 = headerView.getMeasuredHeight();
            int i9 = 0;
            if (measuredWidth > measuredHeight2) {
                i6 = (measuredWidth - measuredWidth2) / 2;
            } else {
                i6 = 0;
            }
            if (this.k <= 0) {
                i7 = -(measuredHeight2 + i5);
            } else {
                i7 = measuredHeight + i8;
                i9 = i7 + measuredHeight2;
            }
            headerView.layout(i6, i7, measuredWidth2 + i6, i9);
        }
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr, int i5) {
        return this.l.dispatchNestedScroll(i, i2, i3, i4, iArr, i5);
    }
}
