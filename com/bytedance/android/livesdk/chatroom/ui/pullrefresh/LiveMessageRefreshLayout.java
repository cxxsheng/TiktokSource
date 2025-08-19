package com.bytedance.android.livesdk.chatroom.ui.pullrefresh;

import X.C0XNL;
import X.C1591230rOw;
import X.C1EUP;
import X.C1EUQ;
import X.InterfaceC1590720rO7;
import X.InterfaceC1591420rPF;
import X.InterfaceC1594270rTq;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.Scroller;
import androidx.core.view.NestedScrollingChild;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.NestedScrollingParent;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.interactivity.publicscreen.widget.TextMessageWidget;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes46.dex */
public class LiveMessageRefreshLayout extends ViewGroup implements NestedScrollingParent, NestedScrollingChild {
    public static final int[] v = {R.attr.enabled};
    public View a;
    public C1EUQ b;
    public InterfaceC1591420rPF c;
    public boolean d;
    public final int e;
    public float f;
    public final Scroller g;
    public float h;
    public final NestedScrollingParentHelper i;
    public final NestedScrollingChildHelper j;
    public final int[] k;
    public final int[] l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f6360m;
    public float n;
    public boolean o;
    public int p;
    public BaseHeaderLoader q;
    public final int r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final int f6361t;
    public final C1EUP u;

    public int getProgressViewStartOffset() {
        return 0;
    }

    public void setOnChildScrollUpCallback(InterfaceC1594270rTq interfaceC1594270rTq) {
    }

    public int getProgressViewEndOffset() {
        return this.r;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public int getNestedScrollAxes() {
        return this.i.getNestedScrollAxes();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean hasNestedScrollingParent() {
        return this.j.hasNestedScrollingParent();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean isNestedScrollingEnabled() {
        return this.j.isNestedScrollingEnabled();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final void stopNestedScroll() {
        this.j.stopNestedScroll();
    }

    public final void LIZ() {
        if (this.a == null) {
            for (int i = 0; i < getChildCount(); i++) {
                View childAt = getChildAt(i);
                if (!childAt.equals(this.q)) {
                    this.a = childAt;
                    return;
                }
            }
        }
    }

    @Override // android.view.View
    public final void computeScroll() {
        if (this.g.computeScrollOffset()) {
            scrollTo(this.g.getCurrX(), this.g.getCurrY());
            invalidate();
        }
    }

    public void setDistanceToTriggerSync(int i) {
        this.f = i;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
    }

    public void setHeaderController(InterfaceC1591420rPF interfaceC1591420rPF) {
        this.c = interfaceC1591420rPF;
    }

    public void setOnRefreshListener(C1EUQ c1euq) {
        this.b = c1euq;
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void setNestedScrollingEnabled(boolean z) {
        this.j.setNestedScrollingEnabled(z);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean startNestedScroll(int i) {
        return this.j.startNestedScroll(i);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.pul1.liv300", "com_bytedance_android_livesdk_chatroom_ui_pullrefresh_LiveMessageRefreshLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setRefreshing(boolean z) {
        if (z && this.d != z) {
            this.d = z;
            this.s = false;
            BaseHeaderLoader baseHeaderLoader = this.q;
            if (baseHeaderLoader != null) {
                baseHeaderLoader.getClass();
            }
            this.g.startScroll(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), 0, (int) (-this.f));
            return;
        }
        LIZJ(z, false);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onStopNestedScroll(View view) {
        this.i.onStopNestedScroll(view);
        this.f6360m = false;
        float f = this.h;
        if (f > 0.0f) {
            if (f > this.f) {
                LIZJ(true, true);
            } else {
                this.d = false;
                this.g.startScroll(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), 0, -GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), Math.abs(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) * 2));
                invalidate();
            }
            this.h = 0.0f;
        }
        stopNestedScroll();
        InterfaceC1591420rPF interfaceC1591420rPF = this.c;
        if (interfaceC1591420rPF != null) {
            interfaceC1591420rPF.getClass();
        }
        BaseHeaderLoader baseHeaderLoader = this.q;
        if (baseHeaderLoader != null) {
            baseHeaderLoader.LIZIZ();
        }
        InterfaceC1591420rPF interfaceC1591420rPF2 = this.c;
        if (interfaceC1591420rPF2 != null) {
            interfaceC1591420rPF2.getClass();
        }
    }

    public final void LIZIZ(float f) {
        InterfaceC1591420rPF interfaceC1591420rPF = this.c;
        if (interfaceC1591420rPF != null) {
            C1591230rOw c1591230rOw = (C1591230rOw) interfaceC1591420rPF;
            if (c1591230rOw.LIZ.K.getVisibility() == 0) {
                c1591230rOw.LIZ.K.setVisibility(8);
            }
            TextMessageWidget textMessageWidget = c1591230rOw.LIZ;
            if (textMessageWidget.I != null) {
                InterfaceC1590720rO7 interfaceC1590720rO7 = textMessageWidget.r;
                if (interfaceC1590720rO7 != null && interfaceC1590720rO7.LIZIZ()) {
                    c1591230rOw.LIZ.I.setVisibility(0);
                    if (c1591230rOw.LIZ.r.loadMore()) {
                        TextMessageWidget textMessageWidget2 = c1591230rOw.LIZ;
                        textMessageWidget2.N = true;
                        textMessageWidget2.I.setShouldStartAnim(false);
                    } else {
                        c1591230rOw.LIZ.I.setShouldStartAnim(true);
                    }
                } else {
                    c1591230rOw.LIZ.I.setVisibility(8);
                    c1591230rOw.LIZ.I.setShouldStartAnim(false);
                }
            }
        }
        BaseHeaderLoader baseHeaderLoader = this.q;
        if (baseHeaderLoader != null && baseHeaderLoader.getVisibility() == 0) {
            int iAtan = (int) ((-this.f) * ((float) Math.atan(f / this.f)));
            scrollTo(0, iAtan);
            this.q.LIZ(iAtan);
        }
        InterfaceC1591420rPF interfaceC1591420rPF2 = this.c;
        if (interfaceC1591420rPF2 != null) {
            interfaceC1591420rPF2.getClass();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x006e  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            r6.LIZ()
            int r4 = androidx.core.view.MotionEventCompat.getActionMasked(r7)
            boolean r0 = r6.isEnabled()
            r3 = 0
            if (r0 == 0) goto L44
            android.view.View r0 = r6.a
            r1 = -1
            boolean r0 = androidx.core.view.ViewCompat.canScrollVertically(r0, r1)
            if (r0 != 0) goto L44
            boolean r0 = r6.d
            if (r0 != 0) goto L44
            boolean r0 = r6.f6360m
            if (r0 != 0) goto L44
            if (r4 == 0) goto L73
            r2 = 1
            if (r4 == r2) goto L6e
            r0 = 2
            if (r4 == r0) goto L4f
            r0 = 3
            if (r4 == r0) goto L6e
            r0 = 6
            if (r4 != r0) goto L42
            int r2 = androidx.core.view.MotionEventCompat.getActionIndex(r7)
            int r1 = r7.getPointerId(r2)
            int r0 = r6.p
            if (r1 != r0) goto L42
            if (r2 != 0) goto L3c
            r3 = 1
        L3c:
            int r0 = r7.getPointerId(r3)
            r6.p = r0
        L42:
            boolean r3 = r6.o
        L44:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            if (r0 == 0) goto La7
            boolean r5 = r0.booleanValue()
            goto L88
        L4f:
            int r0 = r6.p
            if (r0 == r1) goto L44
            int r0 = r7.findPointerIndex(r0)
            if (r0 < 0) goto L44
            float r1 = r7.getY(r0)
            float r0 = r6.n
            float r1 = r1 - r0
            int r0 = r6.e
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L42
            boolean r0 = r6.o
            if (r0 != 0) goto L42
            r6.o = r2
            goto L42
        L6e:
            r6.o = r3
            r6.p = r1
            goto L42
        L73:
            int r0 = r7.getPointerId(r3)
            r6.p = r0
            r6.o = r3
            int r0 = r7.findPointerIndex(r0)
            if (r0 < 0) goto L44
            float r0 = r7.getY(r0)
            r6.n = r0
            goto L42
        L88:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L9a
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L9a
            if (r0 == 0) goto La6
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L9a
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L9a
            if (r0 == 0) goto La6
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> L9a
            return r5
        L9a:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.li.ch.ui.pul1.liv300"
            java.lang.String r0 = "com_bytedance_android_livesdk_chatroom_ui_pullrefresh_LiveMessageRefreshLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        La6:
            return r5
        La7:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.ui.pullrefresh.LiveMessageRefreshLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedPreFling(float f, float f2) {
        return this.j.dispatchNestedPreFling(f, f2);
    }

    public LiveMessageRefreshLayout(Context context, AttributeSet attributeSet) throws SecurityException {
        super(context, attributeSet);
        this.f = -1.0f;
        this.k = new int[2];
        this.l = new int[2];
        this.p = -1;
        this.u = new C1EUP(this);
        this.e = ViewConfiguration.get(context).getScaledTouchSlop();
        this.g = new Scroller(context, new AccelerateDecelerateInterpolator());
        setWillNotDraw(false);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.f6361t = (int) (displayMetrics.density * 52.0f);
        ViewCompat.setChildrenDrawingOrderEnabled(this, true);
        int i = (int) (displayMetrics.density * 52.0f);
        this.r = i;
        this.f = i;
        this.i = new NestedScrollingParentHelper(this);
        this.j = new NestedScrollingChildHelper(this);
        setNestedScrollingEnabled(true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, v);
        setEnabled(typedArrayObtainStyledAttributes.getBoolean(0, true));
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void LIZJ(boolean z, boolean z2) {
        if (this.d != z) {
            this.s = z2;
            LIZ();
            this.d = z;
            if (z) {
                C1EUP c1eup = this.u;
                this.g.startScroll(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), 0, (-GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this)) - this.f6361t, Math.abs(((-GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this)) - this.f6361t) * 2));
                invalidate();
                if (c1eup != null) {
                    c1eup.onAnimationEnd(null);
                    return;
                }
                return;
            }
            this.g.forceFinished(true);
            this.g.startScroll(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), 0, -GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), Math.abs(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) * 2));
            invalidate();
        }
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.pul1.liv300", "omea", "java/lang/IllegalStateException", ProfileManager.VERSION);
        }
        BaseHeaderLoader baseHeaderLoader = this.q;
        if (baseHeaderLoader == null) {
            return;
        }
        baseHeaderLoader.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec(this.f6361t, 1073741824));
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedFling(float f, float f2, boolean z) {
        return this.j.dispatchNestedFling(f, f2, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return dispatchNestedPreFling(f, f2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.i.onNestedScrollAccepted(view, view2, i);
        startNestedScroll(i & 2);
        this.h = 0.0f;
        this.f6360m = true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        if (isEnabled() && !this.d && (i & 2) != 0) {
            return true;
        }
        return false;
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return this.j.dispatchNestedPreScroll(i, i2, iArr, iArr2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        return dispatchNestedFling(f, f2, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        if (i2 > 0) {
            float f = this.h;
            if (f > 0.0f) {
                float f2 = i2;
                if (f2 > f) {
                    iArr[1] = i2 - ((int) f);
                    this.h = 0.0f;
                } else {
                    this.h = f - f2;
                    iArr[1] = i2;
                }
                LIZIZ(this.h);
            }
        }
        int[] iArr2 = this.k;
        if (dispatchNestedPreScroll(i - iArr[0], i2 - iArr[1], iArr2, null)) {
            iArr[0] = iArr[0] + iArr2[0];
            iArr[1] = iArr[1] + iArr2[1];
        }
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return this.j.dispatchNestedScroll(i, i2, i3, i4, iArr);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        dispatchNestedScroll(i, i2, i3, i4, this.l);
        if (i4 + this.l[1] < 0 && !ViewCompat.canScrollVertically(this.a, -1)) {
            float fAbs = this.h + Math.abs(r6);
            this.h = fAbs;
            LIZIZ(fAbs);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.pul1.liv300", "olay", "java/lang/Exception", ProfileManager.VERSION);
        }
        BaseHeaderLoader baseHeaderLoader = this.q;
        if (baseHeaderLoader == null) {
            return;
        }
        int measuredWidth2 = baseHeaderLoader.getMeasuredWidth();
        int i5 = (measuredWidth - measuredWidth2) / 2;
        this.q.layout(i5, -((this.f6361t + this.q.getMeasuredHeight()) / 2), measuredWidth2 + i5, 0);
    }
}
