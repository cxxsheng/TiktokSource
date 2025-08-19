package com.bytedance.android.gamecp.business.gamedetail.view;

import X.C0XNL;
import X.C19610911hI;
import X.C19655911oY;
import X.C19723511zS;
import X.InterfaceC19657211ol;
import X.InterfaceC19671511r4;
import X.InterfaceC19671611r5;
import Y.ASListenerS27S0100000_39;
import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.common.setting.SettingKey;
import com.bytedance.android.gamecp.host_api.service.IHostMonitorService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class NestedParentRecyclerView extends RecyclerView {
    public final C19723511zS a;
    public float b;
    public int c;
    public boolean d;
    public int e;
    public VelocityTracker f;
    public InterfaceC19657211ol g;
    public final Boolean h;
    public boolean i;
    public final ArrayList<InterfaceC19671611r5> j;
    public final ArrayList<InterfaceC19671511r4> k;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NestedParentRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final InterfaceC19657211ol getMChildNestedScrollViewProvider() {
        return this.g;
    }

    public final boolean getMIsNeedInterceptTouchEvent() {
        return this.i;
    }

    public final int getTotalDy() {
        return this.c;
    }

    public final boolean LJJII() {
        return true ^ canScrollVertically(1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        VelocityTracker velocityTracker = this.f;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.f = null;
    }

    public final NestedChildRecyclerView LJJI() {
        InterfaceC19657211ol interfaceC19657211ol;
        Object adapter = getAdapter();
        if ((adapter instanceof InterfaceC19657211ol) && (interfaceC19657211ol = (InterfaceC19657211ol) adapter) != null) {
            return interfaceC19657211ol.Zb();
        }
        InterfaceC19657211ol interfaceC19657211ol2 = this.g;
        if (interfaceC19657211ol2 == null) {
            return null;
        }
        return interfaceC19657211ol2.Zb();
    }

    public final void LJJIFFI() {
        final Context context = getContext();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context) { // from class: com.bytedance.android.gamecp.business.gamedetail.view.NestedParentRecyclerView$initLayoutManager$linearLayoutManager$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean canScrollVertically() {
                return true;
            }

            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean supportsPredictiveItemAnimations() {
                return false;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final void addDisappearingView(View view) {
                try {
                    super.addDisappearingView(view);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.v.NestedParentRecyclerView$initLayoutManager$linearLayoutManager$1", "addDisappearingView", "java/lang/Exception", ProfileManager.VERSION);
                    this.a.h.booleanValue();
                }
            }

            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
                try {
                    super.onLayoutChildren(recycler, state);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.v.NestedParentRecyclerView$initLayoutManager$linearLayoutManager$1", "olaychi", "java/lang/Exception", ProfileManager.VERSION);
                    String stackTraceString = Log.getStackTraceString(e);
                    Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
                    GameCPLogger.LIZIZ("gameDetail-onLayout", stackTraceString);
                    C19610911hI.LIZLLL("gameDetail-onLayout", e);
                    IHostMonitorService iHostMonitorService = C19655911oY.LIZ;
                    C19655911oY.LIZ(e, "gameDetail-onLayout");
                    this.a.h.booleanValue();
                }
            }

            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
                try {
                    return super.scrollVerticallyBy(i, recycler, state);
                } catch (Exception e) {
                    int i2 = 0;
                    try {
                        CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.v.NestedParentRecyclerView$initLayoutManager$linearLayoutManager$1", "com_bytedance_android_gamecp_business_gamedetail_view_NestedParentRecyclerView$initLayoutManager$linearLayoutManager$1__scrollVerticallyBy$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                        i2 = 0;
                        return 0;
                    } catch (NullPointerException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.g.bu.gam2.v.NestedParentRecyclerView$initLayoutManager$linearLayoutManager$1", "com_bytedance_android_gamecp_business_gamedetail_view_NestedParentRecyclerView$initLayoutManager$linearLayoutManager$1_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollVerticallyBy", "java/lang/NullPointerException", ProfileManager.VERSION);
                        return i2;
                    }
                }
            }
        };
        linearLayoutManager.setOrientation(1);
        setLayoutManager(linearLayoutManager);
    }

    public final void LJJ() {
        int i;
        if (LJJII() && (i = this.e) != 0) {
            this.a.getClass();
            if (C19723511zS.LIZ(i) > this.c) {
                int i2 = this.e;
                NestedChildRecyclerView nestedChildRecyclerViewLJJI = LJJI();
                if (nestedChildRecyclerViewLJJI != null) {
                    nestedChildRecyclerViewLJJI.fling(0, i2);
                }
            }
        }
        this.c = 0;
        this.e = 0;
    }

    public final void setMChildNestedScrollViewProvider(InterfaceC19657211ol interfaceC19657211ol) {
        this.g = interfaceC19657211ol;
    }

    public final void setMIsNeedInterceptTouchEvent(boolean z) {
        this.i = z;
    }

    public final void setStartFling(boolean z) {
        this.d = z;
    }

    public final void setTotalDy(int i) {
        this.c = i;
    }

    public final void LJIJJLI(InterfaceC19671611r5 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!this.j.contains(listener)) {
            this.j.add(listener);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zOnInterceptTouchEvent;
        if (this.i) {
            zOnInterceptTouchEvent = true;
        } else {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.v.nes2", "com_bytedance_android_gamecp_business_gamedetail_view_NestedParentRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        Iterator<InterfaceC19671511r4> it = this.k.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            InterfaceC19671511r4 next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.onTouchEvent(ev);
        }
        boolean zDispatchTouchEvent = false;
        if (ev.getAction() == 0) {
            this.e = 0;
            stopScroll();
        }
        if (ev.getAction() != 2) {
            this.b = 0.0f;
        }
        try {
            zDispatchTouchEvent = super.dispatchTouchEvent(ev);
            return zDispatchTouchEvent;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.v.nes2", "dis2toe", "java/lang/Exception", ProfileManager.VERSION);
            return zDispatchTouchEvent;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0070, code lost:
    
        if (r2.LJIJJLI() == true) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c5  */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r9) {
        /*
            r8 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            android.view.VelocityTracker r0 = r8.f
            if (r0 != 0) goto Lf
            android.view.VelocityTracker r0 = android.view.VelocityTracker.obtain()
            r8.f = r0
        Lf:
            android.view.VelocityTracker r0 = r8.f
            if (r0 == 0) goto L16
            r0.addMovement(r9)
        L16:
            int r0 = r9.getAction()
            r6 = 1
            r7 = 0
            if (r0 != r6) goto L43
            boolean r0 = r8.d
            if (r0 != 0) goto L43
            android.view.VelocityTracker r2 = r8.f
            if (r2 == 0) goto L79
            android.content.Context r0 = r8.getContext()
            android.view.ViewConfiguration r0 = android.view.ViewConfiguration.get(r0)
            int r0 = r0.getScaledMaximumFlingVelocity()
            float r1 = (float) r0
            r0 = 1000(0x3e8, float:1.401E-42)
            r2.computeCurrentVelocity(r0, r1)
            float r0 = r2.getYVelocity()
            int r0 = (int) r0
        L3d:
            int r0 = -r0
            r8.e = r0
            r8.LJJ()
        L43:
            float r1 = r8.b
            r0 = 0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 != 0) goto L50
            float r0 = r9.getY()
            r8.b = r0
        L50:
            com.bytedance.android.gamecp.business.gamedetail.view.NestedChildRecyclerView r2 = r8.LJJI()
            float r1 = r8.b
            float r0 = r9.getY()
            float r1 = r1 - r0
            int r1 = (int) r1
            boolean r0 = r8.LJJII()
            java.lang.String r5 = "c.b.a.g.bu.gam2.v.nes2"
            java.lang.String r4 = "1"
            java.lang.String r3 = "java/lang/Exception"
            if (r0 != 0) goto L80
            if (r1 >= 0) goto L72
            if (r2 == 0) goto L97
            boolean r0 = r2.LJIJJLI()
            if (r0 != r6) goto L84
        L72:
            float r0 = r9.getY()
            r8.b = r0
            goto L7b
        L79:
            r0 = 0
            goto L3d
        L7b:
            boolean r6 = super.onTouchEvent(r9)     // Catch: java.lang.Exception -> L9b
            goto La2
        L80:
            if (r2 == 0) goto L97
            if (r1 == 0) goto L90
        L84:
            r2.scrollBy(r7, r1)
            boolean r0 = r2.LJIJJLI()
            if (r0 == 0) goto L90
            r8.scrollBy(r7, r1)
        L90:
            float r0 = r9.getY()
            r8.b = r0
            goto La2
        L97:
            r8.scrollBy(r7, r1)
            goto L90
        L9b:
            r1 = move-exception
            java.lang.String r0 = "com_bytedance_android_gamecp_business_gamedetail_view_NestedParentRecyclerView__onTouchEvent$___twin___"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r0, r3, r4)
            r6 = 0
        La2:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r6)
            if (r0 == 0) goto Lc5
            boolean r2 = r0.booleanValue()
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Lbe
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Lbe
            if (r0 == 0) goto Lc4
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Lbe
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Lbe
            if (r0 == 0) goto Lc4
            defpackage.v2.LIZJ(r2, r9, r8)     // Catch: java.lang.Exception -> Lbe
            return r2
        Lbe:
            r1 = move-exception
            java.lang.String r0 = "com_bytedance_android_gamecp_business_gamedetail_view_NestedParentRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r0, r3, r4)
        Lc4:
            return r2
        Lc5:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.view.NestedParentRecyclerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void scrollBy(int i, int i2) {
        super.scrollBy(i, i2);
        this.d = false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final boolean fling(int i, int i2) {
        boolean zFling = super.fling(i, i2);
        if (zFling && i2 > 0) {
            this.d = true;
            this.e = i2;
            return zFling;
        }
        this.e = 0;
        return zFling;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        Iterator<InterfaceC19671611r5> it = this.j.iterator();
        while (it.hasNext()) {
            it.next().LIZ(i, i2);
        }
        super.onMeasure(i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NestedParentRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new C19723511zS(context);
        this.h = new SettingKey<Boolean>() { // from class: X.0Fqn
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
        setDescendantFocusability(393216);
        addOnScrollListener(new ASListenerS27S0100000_39(this, 8));
        this.j = new ArrayList<>();
        this.k = new ArrayList<>();
    }

    public /* synthetic */ NestedParentRecyclerView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }
}
