package com.bytedance.android.live.revlink.impl.pk.ui;

import X.C0VRK;
import X.C0XNL;
import X.C188Q;
import Y.ARunnableS379S0100000_43;
import Y.ASListenerS31S0100000_43;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.core.view.NestedScrollingParent2;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.revlink.impl.pk.ui.PkItemExposeRecyclerViewOpt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import defpackage.v2;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes39.dex */
public final class PkItemExposeRecyclerViewOpt extends RecyclerView implements NestedScrollingParent2 {
    public static final /* synthetic */ int q = 0;
    public String a;
    public FrameLayout b;
    public final HashSet<String> c;
    public NestedScrollingParentHelper d;
    public int e;
    public VelocityTracker f;
    public int g;
    public final C188Q h;
    public final int[] i;
    public final int[] j;
    public final int[] k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f6122m;
    public C0VRK n;
    public Integer o;
    public Integer p;

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedPreScroll(View target, int i, int i2, int[] consumed, int i3) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScroll(View target, int i, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(target, "target");
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final boolean onStartNestedScroll(View child, View target, int i, int i2) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        return (i & 2) != 0;
    }

    public final String getInviteIconPanelType() {
        return this.a;
    }

    public final FrameLayout getTabTitlePlace() {
        return this.b;
    }

    private final NestedScrollingParentHelper getScrollingParentHelper() {
        if (this.d == null) {
            this.d = new NestedScrollingParentHelper(this);
        }
        return this.d;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJJLI() {
        /*
            r9 = this;
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            boolean r0 = r9.isShown()
            r5 = 1
            if (r0 == 0) goto L8f
            boolean r0 = r9.getGlobalVisibleRect(r1)
            if (r0 == 0) goto L8f
            int r4 = r9.getChildCount()
            r3 = 0
        L17:
            if (r3 >= r4) goto L8e
            android.view.View r8 = r9.getChildAt(r3)
            if (r8 == 0) goto L72
            androidx.recyclerview.widget.RecyclerView$ViewHolder r6 = r9.getChildViewHolder(r8)
            androidx.recyclerview.widget.RecyclerView$LayoutManager r1 = r9.getLayoutManager()
            boolean r0 = r1 instanceof androidx.recyclerview.widget.LinearLayoutManager
            if (r0 == 0) goto L8c
            androidx.recyclerview.widget.LinearLayoutManager r1 = (androidx.recyclerview.widget.LinearLayoutManager) r1
            if (r1 == 0) goto L8c
            int r7 = r1.getOrientation()
        L33:
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            boolean r0 = r8.isShown()
            if (r0 == 0) goto L72
            boolean r0 = r8.getGlobalVisibleRect(r1)
            if (r0 == 0) goto L72
            if (r7 != r5) goto L75
            int r1 = r1.height()
            int r0 = r8.getMeasuredHeight()
            int r0 = r0 / 2
            if (r1 <= r0) goto L72
        L52:
            boolean r0 = r6 instanceof X.InterfaceC21063717Oe
            if (r0 == 0) goto L72
            X.17Oe r6 = (X.InterfaceC21063717Oe) r6
            java.lang.String r1 = r6.LJIILLIIL()
            java.util.HashSet<java.lang.String> r0 = r9.c
            boolean r0 = r0.contains(r1)
            if (r0 != 0) goto L72
            java.lang.String r0 = r9.a
            r6.LJIJI(r0)
            java.util.HashSet<java.lang.String> r1 = r9.c
            java.lang.String r0 = r6.LJIILLIIL()
            r1.add(r0)
        L72:
            int r3 = r3 + 1
            goto L17
        L75:
            r2 = 0
            if (r7 != 0) goto L8a
            int r1 = r1.width()
            int r0 = r8.getMeasuredWidth()
            int r0 = r0 / 2
            if (r1 <= r0) goto L8a
            r0 = 1
        L85:
            if (r2 != 0) goto L52
            if (r0 == 0) goto L72
            goto L52
        L8a:
            r0 = 0
            goto L85
        L8c:
            r7 = -1
            goto L33
        L8e:
            return
        L8f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.pk.ui.PkItemExposeRecyclerViewOpt.LJIJJLI():void");
    }

    public final void setTabTitlePlace(FrameLayout frameLayout) {
        this.b = frameLayout;
    }

    public final void setInviteIconPanelType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.a = str;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(RecyclerView.Adapter<?> adapter) {
        super.setAdapter(adapter);
        if (adapter != null) {
            adapter.registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() { // from class: X.188R
                @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                public final void onChanged() {
                    PkItemExposeRecyclerViewOpt pkItemExposeRecyclerViewOpt = this.LIZ;
                    TimonTransmit.android_view_View_postDelayed(pkItemExposeRecyclerViewOpt, new ARunnableS379S0100000_43(pkItemExposeRecyclerViewOpt, 28), 200L);
                }

                @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                public final void onItemRangeChanged(int i, int i2, Object obj) {
                    super.onItemRangeChanged(i, i2, obj);
                    PkItemExposeRecyclerViewOpt pkItemExposeRecyclerViewOpt = this.LIZ;
                    TimonTransmit.android_view_View_postDelayed(pkItemExposeRecyclerViewOpt, new ARunnableS379S0100000_43(pkItemExposeRecyclerViewOpt, 27), 200L);
                }
            });
        }
    }

    public final void LJJ(MotionEvent motionEvent) {
        int y = (int) (motionEvent.getY() + 0.5f);
        int[] iArr = this.k;
        iArr[0] = 0;
        iArr[1] = 0;
        C188Q c188q = this.h;
        c188q.b = 0;
        c188q.a.abortAnimation();
        TimonTransmit.android_view_View_removeCallbacks(c188q.c, c188q);
        c188q.c.stopNestedScroll(1);
        VelocityTracker velocityTracker = this.f;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        this.e = y;
        this.g = motionEvent.getPointerId(0);
        startNestedScroll(2, 0);
    }

    public final void LJJI(MotionEvent motionEvent) {
        float yVelocity;
        stopScroll();
        if (motionEvent.getAction() == 1) {
            VelocityTracker velocityTracker = this.f;
            if (velocityTracker != null) {
                velocityTracker.computeCurrentVelocity(1000, getMaxFlingVelocity());
            }
            VelocityTracker velocityTracker2 = this.f;
            if (velocityTracker2 != null) {
                yVelocity = velocityTracker2.getYVelocity(this.g);
            } else {
                yVelocity = 0.0f;
            }
            float f = yVelocity * (-1.0f);
            if (f != 0.0f) {
                C188Q c188q = this.h;
                c188q.b = 0;
                PkItemExposeRecyclerViewOpt pkItemExposeRecyclerViewOpt = c188q.c;
                pkItemExposeRecyclerViewOpt.o = null;
                pkItemExposeRecyclerViewOpt.startNestedScroll(2, 1);
                c188q.a.fling(0, 0, 0, (int) f, Integer.MIN_VALUE, UserPublishActiveness.INVALID_VALUE, Integer.MIN_VALUE, UserPublishActiveness.INVALID_VALUE);
                TimonTransmit.android_view_View_removeCallbacks(c188q.c, c188q);
                ViewCompat.postOnAnimation(c188q.c, c188q);
            }
        }
        VelocityTracker velocityTracker3 = this.f;
        if (velocityTracker3 != null) {
            velocityTracker3.clear();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        if (motionEvent != null) {
            if (motionEvent.getAction() == 0) {
                LJJ(motionEvent);
            }
            boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
            if (!this.f6122m && zOnInterceptTouchEvent) {
                stopNestedScroll();
                startNestedScroll(2, 0);
            }
            this.f6122m = zOnInterceptTouchEvent;
            z = zOnInterceptTouchEvent;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.rev.im.pk.ui.PkItemExposeRecyclerViewOpt", "com_bytedance_android_live_revlink_impl_pk_ui_PkItemExposeRecyclerViewOpt_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00aa  */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r15) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.pk.ui.PkItemExposeRecyclerViewOpt.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onStopNestedScroll(View target, int i) {
        Intrinsics.checkNotNullParameter(target, "target");
        NestedScrollingParentHelper scrollingParentHelper = getScrollingParentHelper();
        if (scrollingParentHelper != null) {
            scrollingParentHelper.onStopNestedScroll(target, i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PkItemExposeRecyclerViewOpt(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = "";
        this.c = new HashSet<>();
        this.g = -1;
        this.i = new int[2];
        this.j = new int[2];
        this.k = new int[2];
        this.h = new C188Q(this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnScrollChangedListener(getViewTreeObserver(), new ViewTreeObserver.OnScrollChangedListener() { // from class: X.188S
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                this.a.LJIJJLI();
            }
        });
        addOnScrollListener(new ASListenerS31S0100000_43(this, 12));
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScrollAccepted(View child, View target, int i, int i2) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        NestedScrollingParentHelper scrollingParentHelper = getScrollingParentHelper();
        if (scrollingParentHelper != null) {
            scrollingParentHelper.onNestedScrollAccepted(child, target, i, i2);
        }
    }
}
