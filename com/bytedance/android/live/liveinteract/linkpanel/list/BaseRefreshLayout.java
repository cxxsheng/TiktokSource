package com.bytedance.android.live.liveinteract.linkpanel.list;

import X.AnimationAnimationListenerC2276621Dx3;
import X.C1E6R;
import X.C1E6T;
import X.C1E6U;
import X.C1E6X;
import X.C1E6Y;
import X.C2276631Dx4;
import X.C2276641Dx5;
import X.InterfaceC2276651Dx6;
import Y.ATListenerS653S0100000_49;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Transformation;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.liveinteract.linkpanel.list.BaseRefreshLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public final class BaseRefreshLayout extends ViewGroup {
    public static final int[] D = {R.attr.enabled};
    public final C1E6Y A;
    public final C1E6R B;
    public final C1E6X C;
    public View a;
    public int b;
    public InterfaceC2276651Dx6 c;
    public int d;
    public boolean e;
    public final int f;
    public float g;
    public final int h;
    public int i;
    public float j;
    public float k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public int f5898m;
    public boolean n;
    public final DecelerateInterpolator o;
    public View p;
    public int q;
    public STATUS r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f5899t;
    public float u;
    public float v;
    public final C1E6U w;
    public final C1E6T x;
    public final C2276641Dx5 y;
    public final C2276631Dx4 z;

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class STATUS {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ STATUS[] $VALUES;
        public static final STATUS LOOSEN;
        public static final STATUS NORMAL;
        public static final STATUS REFRESHING;

        public static EnumEntries<STATUS> getEntries() {
            return $ENTRIES;
        }

        public static STATUS[] values() {
            return (STATUS[]) $VALUES.clone();
        }

        static {
            STATUS status = new STATUS("NORMAL", 0);
            NORMAL = status;
            STATUS status2 = new STATUS("LOOSEN", 1);
            LOOSEN = status2;
            STATUS status3 = new STATUS("REFRESHING", 2);
            REFRESHING = status3;
            STATUS[] statusArr = {status, status2, status3};
            $VALUES = statusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(statusArr);
        }

        public static STATUS valueOf(String str) {
            return (STATUS) Enum.valueOf(STATUS.class, str);
        }

        public STATUS(String str, int i) {
        }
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

    public final void LIZIZ() {
        if (this.a == null) {
            if (getChildCount() > 2 && !isInEditMode()) {
                "SwipeRefreshLayout can only host two children".toString();
                throw new IllegalStateException("SwipeRefreshLayout can only host two children");
            }
            View childAt = getChildAt(1);
            this.a = childAt;
            Intrinsics.checkNotNull(childAt);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(childAt, new ATListenerS653S0100000_49(this, 1));
            View view = this.a;
            Intrinsics.checkNotNull(view);
            this.b = view.getTop() + getPaddingTop();
        }
        if (this.g == -1.0f && getParent() != null) {
            Object parent = getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
            if (((View) parent).getHeight() > 0) {
                DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
                Intrinsics.checkNotNull(getParent(), "null cannot be cast to non-null type android.view.View");
                this.g = (int) Math.min(((View) r0).getHeight() * 0.6f, 120 * displayMetrics.density);
            }
        }
    }

    public final void setmIsDisable(boolean z) {
        this.f5899t = z;
    }

    public final void setOnRefreshListener(InterfaceC2276651Dx6 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.c = listener;
    }

    public final void setRefreshing(boolean z) {
        if (this.e != z) {
            LIZIZ();
            this.e = z;
        }
    }

    public final void LIZJ(MotionEvent motionEvent) {
        int i;
        int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
        if (MotionEventCompat.getPointerId(motionEvent, actionIndex) == this.f5898m) {
            if (actionIndex == 0) {
                i = 1;
            } else {
                i = 0;
            }
            this.k = MotionEventCompat.getY(motionEvent, i);
            this.f5898m = MotionEventCompat.getPointerId(motionEvent, i);
        }
    }

    public final void LIZLLL(int i) {
        View view = this.a;
        Intrinsics.checkNotNull(view);
        int top = view.getTop();
        float f = i;
        float f2 = this.g;
        if (f > f2) {
            i = ((int) f2) + (((int) (f - f2)) / 2);
        } else if (i < 0) {
            i = 0;
        }
        setTargetOffsetTopAndBottom(i - top);
    }

    public final void setTargetOffsetTopAndBottom(int i) {
        View view = this.a;
        Intrinsics.checkNotNull(view);
        view.offsetTopAndBottom(i);
        View view2 = this.p;
        Intrinsics.checkNotNull(view2);
        view2.offsetTopAndBottom(i);
        View view3 = this.a;
        Intrinsics.checkNotNull(view3);
        this.i = view3.getTop();
        invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0094  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            boolean r0 = r6.f5899t
            r2 = 0
            if (r0 != 0) goto L4e
            r6.LIZIZ()
            int r3 = androidx.core.view.MotionEventCompat.getActionMasked(r7)
            boolean r0 = r6.n
            if (r0 == 0) goto L19
            if (r3 != 0) goto L19
            r6.n = r2
        L19:
            boolean r0 = r6.isEnabled()
            if (r0 == 0) goto L4e
            boolean r0 = r6.n
            if (r0 != 0) goto L4e
            android.view.View r0 = r6.a
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r1 = -1
            boolean r0 = androidx.core.view.ViewCompat.canScrollVertically(r0, r1)
            if (r0 != 0) goto L4e
            if (r3 == 0) goto L99
            r4 = 1
            if (r3 == r4) goto L94
            r0 = 2
            if (r3 == r0) goto L59
            r0 = 3
            if (r3 == r0) goto L94
            r0 = 6
            if (r3 != r0) goto L40
            r6.LIZJ(r7)
        L40:
            float r0 = r7.getX()
            r6.u = r0
            float r0 = r7.getY()
            r6.v = r0
            boolean r2 = r6.l
        L4e:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            if (r0 == 0) goto Ld8
            boolean r5 = r0.booleanValue()
            goto Lb9
        L59:
            int r0 = r6.f5898m
            if (r0 == r1) goto L4e
            int r0 = androidx.core.view.MotionEventCompat.findPointerIndex(r7, r0)
            if (r0 < 0) goto L4e
            float r3 = androidx.core.view.MotionEventCompat.getY(r7, r0)
            androidx.core.view.MotionEventCompat.getX(r7, r0)
            float r0 = r6.j
            float r1 = r3 - r0
            int r0 = r6.f
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L40
            float r1 = r7.getX()
            float r0 = r6.u
            float r1 = r1 - r0
            float r2 = java.lang.Math.abs(r1)
            float r1 = r7.getY()
            float r0 = r6.v
            float r1 = r1 - r0
            float r0 = java.lang.Math.abs(r1)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 >= 0) goto L40
            r6.k = r3
            r6.l = r4
            goto L40
        L94:
            r6.l = r2
            r6.f5898m = r1
            goto L40
        L99:
            float r0 = r7.getY()
            r6.j = r0
            r6.k = r0
            r7.getX()
            int r0 = androidx.core.view.MotionEventCompat.getPointerId(r7, r2)
            r6.f5898m = r0
            r6.l = r2
            float r0 = r7.getX()
            r6.u = r0
            float r0 = r7.getY()
            r6.v = r0
            goto L40
        Lb9:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Lcb
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Lcb
            if (r0 == 0) goto Ld7
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Lcb
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Lcb
            if (r0 == 0) goto Ld7
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> Lcb
            return r5
        Lcb:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.l.liv1.lin16.lis.BaseRefreshLayout"
            java.lang.String r0 = "com_bytedance_android_live_liveinteract_linkpanel_list_BaseRefreshLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        Ld7:
            return r5
        Ld8:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.linkpanel.list.BaseRefreshLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0123  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        /*
            Method dump skipped, instructions count: 333
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.linkpanel.list.BaseRefreshLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void LIZ(int i, C2276641Dx5 c2276641Dx5) {
        this.d = i;
        reset();
        setDuration(this.h);
        setAnimationListener(c2276641Dx5);
        setInterpolator(this.o);
        View view = this.a;
        Intrinsics.checkNotNull(view);
        view.startAnimation(this.w);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.1E6X] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.1E6U] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.1E6T] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.1Dx5] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.1Dx4] */
    public BaseRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = -1.0f;
        this.f5898m = -1;
        this.r = STATUS.NORMAL;
        this.w = new Animation() { // from class: X.1E6U
            @Override // android.view.animation.Animation
            public final void applyTransformation(float f, Transformation t2) {
                int i;
                Intrinsics.checkNotNullParameter(t2, "t");
                BaseRefreshLayout baseRefreshLayout = this.a;
                int i2 = baseRefreshLayout.d;
                if (i2 != baseRefreshLayout.b) {
                    i = i2 + ((int) ((r0 - i2) * f));
                } else {
                    i = 0;
                }
                View view = baseRefreshLayout.a;
                Intrinsics.checkNotNull(view);
                int top = i - view.getTop();
                View view2 = this.a.a;
                Intrinsics.checkNotNull(view2);
                int top2 = view2.getTop();
                if (top + top2 < 0) {
                    top = -top2;
                }
                this.a.setTargetOffsetTopAndBottom(top);
            }
        };
        this.x = new Animation() { // from class: X.1E6T
            @Override // android.view.animation.Animation
            public final void applyTransformation(float f, Transformation t2) {
                int i;
                Intrinsics.checkNotNullParameter(t2, "t");
                BaseRefreshLayout baseRefreshLayout = this.a;
                int i2 = baseRefreshLayout.d;
                if (i2 != baseRefreshLayout.q) {
                    i = i2 + ((int) ((r0 - i2) * f));
                } else {
                    i = 0;
                }
                View view = baseRefreshLayout.a;
                Intrinsics.checkNotNull(view);
                int top = i - view.getTop();
                View view2 = this.a.a;
                Intrinsics.checkNotNull(view2);
                int top2 = view2.getTop();
                if (top + top2 < 0) {
                    top = -top2;
                }
                this.a.setTargetOffsetTopAndBottom(top);
            }
        };
        this.y = new AnimationAnimationListenerC2276621Dx3() { // from class: X.1Dx5
            @Override // X.AnimationAnimationListenerC2276621Dx3, android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                BaseRefreshLayout baseRefreshLayout = this.a;
                baseRefreshLayout.i = 0;
                baseRefreshLayout.r = BaseRefreshLayout.STATUS.NORMAL;
                baseRefreshLayout.s = false;
                InterfaceC2276651Dx6 interfaceC2276651Dx6 = baseRefreshLayout.c;
                Intrinsics.checkNotNull(interfaceC2276651Dx6);
                interfaceC2276651Dx6.onFinish();
            }
        };
        this.z = new AnimationAnimationListenerC2276621Dx3() { // from class: X.1Dx4
            @Override // X.AnimationAnimationListenerC2276621Dx3, android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                BaseRefreshLayout baseRefreshLayout = this.a;
                baseRefreshLayout.i = baseRefreshLayout.q;
                baseRefreshLayout.r = BaseRefreshLayout.STATUS.REFRESHING;
            }
        };
        this.A = new C1E6Y(this);
        this.B = new C1E6R(this);
        this.C = new Runnable() { // from class: X.1E6X
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BaseRefreshLayout baseRefreshLayout = this.a;
                baseRefreshLayout.n = true;
                baseRefreshLayout.LIZ(baseRefreshLayout.i + baseRefreshLayout.getPaddingTop(), this.a.y);
            }
        };
        this.f = ViewConfiguration.get(context).getScaledTouchSlop();
        this.h = getResources().getInteger(R.integer.config_mediumAnimTime);
        this.o = new DecelerateInterpolator(2.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, D);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        setEnabled(typedArrayObtainStyledAttributes.getBoolean(0, true));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (getChildCount() > 1) {
            if (getChildCount() > 2 && !isInEditMode()) {
                "SwipeRefreshLayout can only host two children".toString();
                throw new IllegalStateException("SwipeRefreshLayout can only host two children");
            }
            if (this.p == null) {
                View childAt = getChildAt(0);
                this.p = childAt;
                measureChild(childAt, i, i2);
                View view = this.p;
                Intrinsics.checkNotNull(view);
                int measuredHeight = view.getMeasuredHeight();
                this.q = measuredHeight;
                this.g = measuredHeight;
            }
            getChildAt(1).measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
            return;
        }
        "SwipeRefreshLayout must have the headerview and contentview".toString();
        throw new IllegalStateException("SwipeRefreshLayout must have the headerview and contentview");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() != 0 && getChildCount() != 1) {
            View childAt = getChildAt(1);
            int paddingLeft = getPaddingLeft();
            int paddingTop = this.i + getPaddingTop();
            int paddingLeft2 = ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft;
            childAt.layout(paddingLeft, paddingTop, paddingLeft2, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
            View view = this.p;
            Intrinsics.checkNotNull(view);
            view.layout(paddingLeft, paddingTop - this.q, paddingLeft2, paddingTop);
        }
    }
}
