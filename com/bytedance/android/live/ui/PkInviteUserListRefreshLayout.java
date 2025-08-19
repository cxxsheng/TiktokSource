package com.bytedance.android.live.ui;

import X.AnimationAnimationListenerC2280091E6i;
import X.C0XNL;
import X.C2280031E6c;
import X.C2280041E6d;
import X.C2280061E6f;
import X.C2280081E6h;
import X.RunnableC2280021E6b;
import X.RunnableC2280051E6e;
import X.RunnableC2280071E6g;
import Y.ATListenerS653S0100000_49;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Transformation;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ui.PkInviteUserListRefreshLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public class PkInviteUserListRefreshLayout extends ViewGroup {
    public static final int[] D = {R.attr.enabled};
    public final RunnableC2280051E6e A;
    public final RunnableC2280021E6b B;
    public final RunnableC2280071E6g C;
    public View a;
    public int b;
    public OnRefreshListener c;
    public int d;
    public boolean e;
    public final int f;
    public float g;
    public final int h;
    public float i;
    public float j;
    public boolean k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f6205m;
    public int mCurrentTargetOffsetTop;
    public final DecelerateInterpolator n;
    public View o;
    public int p;
    public STATUS q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public RecyclerView f6206t;
    public CallBack u;
    public View v;
    public final C2280031E6c w;
    public final C2280041E6d x;
    public final C2280061E6f y;
    public final C2280081E6h z;

    public interface CallBack {
        boolean canChildScrollUp(MotionEvent motionEvent);
    }

    public interface OnRefreshListener {
        void onFinish();

        void onLoose();

        void onNormal();

        void onRefresh();
    }

    public enum STATUS {
        NORMAL,
        LOOSEN,
        REFRESHING
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
    }

    public boolean isRefreshing() {
        return this.e;
    }

    public void stopRefresh() {
        this.A.run();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        TimonTransmit.android_view_View_removeCallbacks(this, this.C);
        TimonTransmit.android_view_View_removeCallbacks(this, this.A);
        TimonTransmit.android_view_View_removeCallbacks(this, this.B);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        TimonTransmit.android_view_View_removeCallbacks(this, this.A);
        TimonTransmit.android_view_View_removeCallbacks(this, this.C);
        TimonTransmit.android_view_View_removeCallbacks(this, this.B);
    }

    public final boolean LIZJ() {
        RecyclerView recyclerView = this.f6206t;
        if (recyclerView == null || !(recyclerView.getLayoutManager() instanceof LinearLayoutManager)) {
            return true;
        }
        if (((LinearLayoutManager) this.f6206t.getLayoutManager()).findFirstVisibleItemPosition() != 0 || this.f6206t.getChildAt(0).getY() != 0.0f) {
            return false;
        }
        View view = this.v;
        if (view == null || view.getY() >= 0.0f) {
            return true;
        }
        return false;
    }

    public final void LIZLLL() {
        if (this.a == null) {
            if (getChildCount() > 2 && !isInEditMode()) {
                throw new IllegalStateException("SwipeRefreshLayout can only host two children");
            }
            View childAt = getChildAt(1);
            this.a = childAt;
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(childAt, new ATListenerS653S0100000_49(this, 3));
            this.b = this.a.getTop() + getPaddingTop();
        }
        if (this.g == -1.0f && getParent() != null && ((View) getParent()).getHeight() > 0) {
            this.g = (int) Math.min(((View) getParent()).getHeight() * 0.6f, getResources().getDisplayMetrics().density * 120.0f);
        }
    }

    public void setCallBack(CallBack callBack) {
        this.u = callBack;
    }

    public void setFirstView(View view) {
        this.v = view;
    }

    public void setOnRefreshListener(OnRefreshListener onRefreshListener) {
        this.c = onRefreshListener;
    }

    public void setRecyclerView(RecyclerView recyclerView) {
        this.f6206t = recyclerView;
    }

    public void setmIsDisable(boolean z) {
        this.s = z;
    }

    public void setRefreshing(boolean z) {
        if (this.e != z) {
            LIZLLL();
            this.e = z;
        }
    }

    public final boolean LIZIZ(MotionEvent motionEvent) {
        if (this.f6206t != null && !LIZJ()) {
            return true;
        }
        CallBack callBack = this.u;
        if (callBack != null && callBack.canChildScrollUp(motionEvent)) {
            return true;
        }
        return ViewCompat.canScrollVertically(this.a, -1);
    }

    public final void LJ(MotionEvent motionEvent) {
        int i;
        int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
        if (MotionEventCompat.getPointerId(motionEvent, actionIndex) == this.l) {
            if (actionIndex == 0) {
                i = 1;
            } else {
                i = 0;
            }
            this.j = MotionEventCompat.getY(motionEvent, i);
            this.l = MotionEventCompat.getPointerId(motionEvent, i);
        }
    }

    public void setTargetOffsetTopAndBottom(int i) {
        this.a.offsetTopAndBottom(i);
        this.o.offsetTopAndBottom(i);
        this.mCurrentTargetOffsetTop = this.a.getTop();
        invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x006a  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            boolean r0 = r6.s
            r3 = 0
            if (r0 != 0) goto L41
            r6.LIZLLL()
            int r2 = androidx.core.view.MotionEventCompat.getActionMasked(r7)
            boolean r0 = r6.f6205m
            if (r0 == 0) goto L14
            if (r2 != 0) goto L14
            r6.f6205m = r3
        L14:
            boolean r0 = r6.isEnabled()
            if (r0 == 0) goto L41
            boolean r0 = r6.f6205m
            if (r0 != 0) goto L41
            boolean r0 = r6.LIZIZ(r7)
            if (r0 != 0) goto L41
            r4 = 1
            if (r2 == 0) goto L76
            r1 = -1
            if (r2 == r4) goto L6a
            r0 = 2
            if (r2 == r0) goto L4c
            r0 = 3
            if (r2 == r0) goto L6a
            r0 = 6
            if (r2 != r0) goto L36
            r6.LJ(r7)
        L36:
            boolean r0 = r6.k
            if (r0 == 0) goto L41
            boolean r0 = r6.LIZJ()
            if (r0 == 0) goto L41
            r3 = 1
        L41:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            if (r0 == 0) goto Lad
            boolean r5 = r0.booleanValue()
            goto L8e
        L4c:
            int r0 = r6.l
            if (r0 == r1) goto L41
            int r0 = androidx.core.view.MotionEventCompat.findPointerIndex(r7, r0)
            if (r0 < 0) goto L41
            float r2 = androidx.core.view.MotionEventCompat.getY(r7, r0)
            float r0 = r6.i
            float r1 = r2 - r0
            int r0 = r6.f
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L36
            r6.j = r2
            r6.k = r4
            goto L36
        L6a:
            android.view.ViewParent r0 = r6.getParent()
            r0.requestDisallowInterceptTouchEvent(r3)
            r6.k = r3
            r6.l = r1
            goto L36
        L76:
            android.view.ViewParent r0 = r6.getParent()
            r0.requestDisallowInterceptTouchEvent(r4)
            float r0 = r7.getY()
            r6.i = r0
            r6.j = r0
            int r0 = androidx.core.view.MotionEventCompat.getPointerId(r7, r3)
            r6.l = r0
            r6.k = r3
            goto L36
        L8e:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> La0
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> La0
            if (r0 == 0) goto Lac
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> La0
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> La0
            if (r0 == 0) goto Lac
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> La0
            return r5
        La0:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.l.ui.PkInviteUserListRefreshLayout"
            java.lang.String r0 = "com_bytedance_android_live_ui_PkInviteUserListRefreshLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        Lac:
            return r5
        Lad:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.ui.PkInviteUserListRefreshLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z = true;
        if (!this.s) {
            int actionMasked = MotionEventCompat.getActionMasked(motionEvent);
            int i = 0;
            if (this.f6205m && actionMasked == 0) {
                this.f6205m = false;
            }
            if (isEnabled() && !this.f6205m && !LIZIZ(motionEvent)) {
                if (actionMasked != 0) {
                    if (actionMasked != 1) {
                        if (actionMasked != 2) {
                            if (actionMasked != 3) {
                                if (actionMasked != 5) {
                                    if (actionMasked == 6) {
                                        LJ(motionEvent);
                                    }
                                } else {
                                    int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
                                    this.j = MotionEventCompat.getY(motionEvent, actionIndex);
                                    this.l = MotionEventCompat.getPointerId(motionEvent, actionIndex);
                                }
                            } else {
                                TimonTransmit.android_view_View_removeCallbacks(this, this.C);
                                TimonTransmit.android_view_View_postDelayed(this, this.C, 300L);
                                this.k = false;
                                this.l = -1;
                            }
                        } else {
                            int iFindPointerIndex = MotionEventCompat.findPointerIndex(motionEvent, this.l);
                            if (iFindPointerIndex >= 0) {
                                float y = MotionEventCompat.getY(motionEvent, iFindPointerIndex);
                                float f = y - this.i;
                                if (!this.k && f > this.f) {
                                    this.k = true;
                                }
                                if (this.k) {
                                    OnRefreshListener onRefreshListener = this.c;
                                    if (onRefreshListener != null) {
                                        onRefreshListener.onNormal();
                                    }
                                    if (f > this.g) {
                                        if (this.q == STATUS.NORMAL) {
                                            this.q = STATUS.LOOSEN;
                                            OnRefreshListener onRefreshListener2 = this.c;
                                            if (onRefreshListener2 != null) {
                                                onRefreshListener2.onLoose();
                                            }
                                        }
                                        int i2 = (int) f;
                                        int top = this.a.getTop();
                                        float f2 = i2;
                                        float f3 = this.g;
                                        if (f2 > f3) {
                                            i = (((int) (f2 - f3)) / 2) + ((int) f3);
                                        } else if (i2 >= 0) {
                                            i = i2;
                                        }
                                        setTargetOffsetTopAndBottom(i - top);
                                    } else {
                                        if (this.q == STATUS.LOOSEN) {
                                            this.q = STATUS.NORMAL;
                                        }
                                        int i3 = (int) f;
                                        int top2 = this.a.getTop();
                                        float f4 = i3;
                                        float f5 = this.g;
                                        if (f4 > f5) {
                                            i = (((int) (f4 - f5)) / 2) + ((int) f5);
                                        } else if (i3 >= 0) {
                                            i = i3;
                                        }
                                        setTargetOffsetTopAndBottom(i - top2);
                                        if (this.j > y && this.a.getTop() == getPaddingTop()) {
                                            TimonTransmit.android_view_View_removeCallbacks(this, this.C);
                                        }
                                    }
                                    this.j = y;
                                }
                            }
                        }
                    } else {
                        if (this.q == STATUS.LOOSEN) {
                            TimonTransmit.android_view_View_removeCallbacks(this, this.C);
                            this.B.run();
                            setRefreshing(true);
                            this.r = true;
                            OnRefreshListener onRefreshListener3 = this.c;
                            if (onRefreshListener3 != null) {
                                onRefreshListener3.onRefresh();
                            }
                        } else {
                            TimonTransmit.android_view_View_removeCallbacks(this, this.C);
                            TimonTransmit.android_view_View_postDelayed(this, this.C, 300L);
                        }
                        this.k = false;
                        this.l = -1;
                    }
                    z = false;
                } else {
                    float y2 = motionEvent.getY();
                    this.i = y2;
                    this.j = y2;
                    this.l = MotionEventCompat.getPointerId(motionEvent, 0);
                    this.k = false;
                }
            } else {
                z = false;
            }
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.ui.PkInviteUserListRefreshLayout", "com_bytedance_android_live_ui_PkInviteUserListRefreshLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(int i, C2280061E6f c2280061E6f) {
        this.d = i;
        reset();
        setDuration(this.h);
        setAnimationListener(c2280061E6f);
        setInterpolator(this.n);
        this.a.startAnimation(this.w);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.1E6c] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.1E6d] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.1E6f] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.1E6h] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.1E6g] */
    public PkInviteUserListRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.g = -1.0f;
        this.l = -1;
        this.q = STATUS.NORMAL;
        this.w = new Animation() { // from class: X.1E6c
            @Override // android.view.animation.Animation
            public final void applyTransformation(float f, Transformation transformation) {
                int i;
                PkInviteUserListRefreshLayout pkInviteUserListRefreshLayout = this.a;
                int i2 = pkInviteUserListRefreshLayout.d;
                if (i2 != pkInviteUserListRefreshLayout.b) {
                    i = i2 + ((int) ((r0 - i2) * f));
                } else {
                    i = 0;
                }
                int top = i - pkInviteUserListRefreshLayout.a.getTop();
                int top2 = this.a.a.getTop();
                if (top + top2 < 0) {
                    top = -top2;
                }
                this.a.setTargetOffsetTopAndBottom(top);
            }
        };
        this.x = new Animation() { // from class: X.1E6d
            @Override // android.view.animation.Animation
            public final void applyTransformation(float f, Transformation transformation) {
                int i;
                PkInviteUserListRefreshLayout pkInviteUserListRefreshLayout = this.a;
                int i2 = pkInviteUserListRefreshLayout.d;
                if (i2 != pkInviteUserListRefreshLayout.p) {
                    i = i2 + ((int) ((r0 - i2) * f));
                } else {
                    i = 0;
                }
                int top = i - pkInviteUserListRefreshLayout.a.getTop();
                int top2 = this.a.a.getTop();
                if (top + top2 < 0) {
                    top = -top2;
                }
                this.a.setTargetOffsetTopAndBottom(top);
            }
        };
        this.y = new AnimationAnimationListenerC2280091E6i() { // from class: X.1E6f
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                PkInviteUserListRefreshLayout pkInviteUserListRefreshLayout = this.a;
                pkInviteUserListRefreshLayout.mCurrentTargetOffsetTop = 0;
                pkInviteUserListRefreshLayout.q = PkInviteUserListRefreshLayout.STATUS.NORMAL;
                pkInviteUserListRefreshLayout.r = false;
                pkInviteUserListRefreshLayout.c.onFinish();
            }
        };
        this.z = new AnimationAnimationListenerC2280091E6i() { // from class: X.1E6h
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                PkInviteUserListRefreshLayout pkInviteUserListRefreshLayout = this.a;
                pkInviteUserListRefreshLayout.mCurrentTargetOffsetTop = pkInviteUserListRefreshLayout.p;
                pkInviteUserListRefreshLayout.q = PkInviteUserListRefreshLayout.STATUS.REFRESHING;
            }
        };
        this.A = new RunnableC2280051E6e(this);
        this.B = new RunnableC2280021E6b(this);
        this.C = new Runnable() { // from class: X.1E6g
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                PkInviteUserListRefreshLayout pkInviteUserListRefreshLayout = this.a;
                pkInviteUserListRefreshLayout.f6205m = true;
                pkInviteUserListRefreshLayout.LIZ(pkInviteUserListRefreshLayout.mCurrentTargetOffsetTop + pkInviteUserListRefreshLayout.getPaddingTop(), this.a.y);
            }
        };
        this.f = ViewConfiguration.get(context).getScaledTouchSlop();
        this.h = getResources().getInteger(R.integer.config_mediumAnimTime);
        this.n = new DecelerateInterpolator(2.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, D);
        setEnabled(typedArrayObtainStyledAttributes.getBoolean(0, true));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (getChildCount() > 1) {
            if (getChildCount() > 2 && !isInEditMode()) {
                throw new IllegalStateException("SwipeRefreshLayout can only host two children");
            }
            if (this.o == null) {
                View childAt = getChildAt(0);
                this.o = childAt;
                measureChild(childAt, i, i2);
                int measuredHeight = this.o.getMeasuredHeight();
                this.p = measuredHeight;
                this.g = measuredHeight;
            }
            getChildAt(1).measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
            return;
        }
        throw new IllegalStateException("SwipeRefreshLayout must have the headerview and contentview");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() != 0 && getChildCount() != 1) {
            View childAt = getChildAt(1);
            int paddingLeft = getPaddingLeft();
            int paddingTop = this.mCurrentTargetOffsetTop + getPaddingTop();
            int paddingLeft2 = ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft;
            childAt.layout(paddingLeft, paddingTop, paddingLeft2, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
            this.o.layout(paddingLeft, paddingTop - this.p, paddingLeft2, paddingTop);
        }
    }
}
