package X;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.widget.NestedScrollView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.widget.nestscroll.NestedScrollOperationPanel;
import com.ss.android.ugc.aweme.common.widget.nestscroll.interal.ParentViewScrollStateContext;
import com.ss.android.ugc.aweme.common.widget.nestscroll.view.ChildNestScrollLayout;
import com.ss.android.ugc.aweme.common.widget.nestscroll.view.HeadContainerLayout;
import com.ss.android.ugc.aweme.common.widget.nestscroll.view.ParentPullDownView;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1IPr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2387041IPr extends NestedScrollView {
    public final HeadContainerLayout a;
    public final ChildNestScrollLayout b;
    public final ParentPullDownView c;
    public C2387031IPq d;
    public C2387051IPs e;
    public C2387061IPt f;
    public C2387091IPw g;
    public C1IQ3 h;
    public ArrayList<C1IQA> i;
    public final ParentViewScrollStateContext j;
    public final NestedScrollOperationPanel k;
    public final C1IQ9 l;

    /* renamed from: m, reason: collision with root package name */
    public final C2387081IPv f5039m;
    public final C1IQ2 n;

    @Override // androidx.core.widget.NestedScrollView
    public final int computeScrollDeltaToGetChildRectOnScreen(Rect rect) {
        return 0;
    }

    public final ArrayList<C1IQA> getDispatchTouchListeners$profile_release() {
        return this.i;
    }

    public final NestedScrollOperationPanel getNestedScrollPanel() {
        return this.k;
    }

    public final C1IQ3 getNestedScrollProvider$profile_release() {
        return this.h;
    }

    public final ParentViewScrollStateContext getSContext$profile_release() {
        return this.j;
    }

    public final C1IQ9 getUserStrategy() {
        return this.l;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        LJI();
    }

    public final int getMaxScrollY() {
        C1IQ3 c1iq3 = this.h;
        if (c1iq3 != null) {
            return c1iq3.N8();
        }
        return 0;
    }

    public final int getRealScrollY() {
        C2387051IPs c2387051IPs = this.e;
        if (c2387051IPs != null) {
            int pullDownHeight = c2387051IPs.LIZIZ.getPullDownHeight();
            if (pullDownHeight > 0) {
                return -pullDownHeight;
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(c2387051IPs.LIZ);
        }
        return 0;
    }

    private final void LJFF() {
        C1IQ3 c1iq3;
        C1IQ3 c1iq32;
        if (this.d == null && (c1iq32 = this.h) != null) {
            Intrinsics.checkNotNull(c1iq32);
            this.d = new C2387031IPq(c1iq32, this, this.j, this.c);
        }
        if (this.e == null && this.h != null) {
            ParentPullDownView parentPullDownView = this.c;
            C1IQ3 c1iq33 = this.h;
            Intrinsics.checkNotNull(c1iq33);
            C2387051IPs c2387051IPs = new C2387051IPs(c1iq33, this, this.j, parentPullDownView);
            c2387051IPs.LJFF = this.f5039m;
            this.e = c2387051IPs;
        }
        if (this.f == null && this.h != null) {
            C1IQ3 c1iq34 = this.h;
            Intrinsics.checkNotNull(c1iq34);
            this.f = new C2387061IPt(this, c1iq34, this.j);
        }
        if (this.g == null && (c1iq3 = this.h) != null && this.f != null) {
            HeadContainerLayout headContainerLayout = this.a;
            ChildNestScrollLayout childNestScrollLayout = this.b;
            Intrinsics.checkNotNull(c1iq3);
            C2387061IPt c2387061IPt = this.f;
            Intrinsics.checkNotNull(c2387061IPt);
            this.g = new C2387091IPw(this, headContainerLayout, childNestScrollLayout, c1iq3, c2387061IPt, this.j, this.n);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0028, code lost:
    
        if (r2.isLayoutRequested() == false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI() {
        /*
            r3 = this;
            X.1IQ3 r0 = r3.h
            if (r0 == 0) goto L2d
            int r1 = r0.LJ()
            if (r1 <= 0) goto L2d
            com.ss.android.ugc.aweme.common.widget.nestscroll.view.ChildNestScrollLayout r0 = r3.b
            int r0 = r0.getMaxHeight()
            if (r0 == r1) goto L2d
            com.ss.android.ugc.aweme.common.widget.nestscroll.view.ChildNestScrollLayout r0 = r3.b
            r0.setMaxHeight(r1)
            com.ss.android.ugc.aweme.common.widget.nestscroll.view.ChildNestScrollLayout r2 = r3.b
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            boolean r0 = r2.isInLayout()
            if (r0 == 0) goto L2e
            boolean r0 = r2.isLayoutRequested()
            if (r0 != 0) goto L3f
        L2a:
            r2.requestLayout()
        L2d:
            return
        L2e:
            android.view.ViewParent r1 = r2.getParent()
        L32:
            if (r1 == 0) goto L2a
            boolean r0 = r1.isLayoutRequested()
            if (r0 != 0) goto L3f
            android.view.ViewParent r1 = r1.getParent()
            goto L32
        L3f:
            X.1ARR r0 = new X.1ARR
            r0.<init>()
            t.TimonTransmit.android_view_View_post(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2387041IPr.LJI():void");
    }

    public final void setNestedScrollProvider$profile_release(C1IQ3 c1iq3) {
        this.h = c1iq3;
    }

    public final void setDispatchTouchListeners$profile_release(ArrayList<C1IQA> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.i = arrayList;
    }

    public final void setNestedScrollProvider(C1IQ3 provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.h = provider;
        LJFF();
    }

    private final boolean LJ(int i) {
        C1IQ3 c1iq3 = this.h;
        if (c1iq3 != null) {
            if (this.l.LIZIZ || this.c.getPullDownHeight() > 0) {
                return false;
            }
            if (i > c1iq3.N8() && !this.j.LJIJJ) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // androidx.core.widget.NestedScrollView
    public final void fling(int i) {
        super.fling(i);
        C2387061IPt c2387061IPt = this.f;
        if (c2387061IPt != null) {
            c2387061IPt.LIZIZ();
            c2387061IPt.LIZJ.LJIJ = i;
            c2387061IPt.LIZLLL = c2387061IPt.LIZ.getRealScrollY();
            TimonTransmit.android_view_View_postDelayed(c2387061IPt.LIZ, c2387061IPt.LJI, 100L);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startFling(velocityY: Int), velocityY=[");
            sb.append(i);
            sb.append("] , currentScrollY=[");
            sb.append(c2387061IPt.LIZ.getRealScrollY());
            sb.append(']');
            C1FY6.LIZ("NS_ParentFlingHelper", StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("fling, velocityY=[");
        sb2.append(i);
        sb2.append(']');
        C1FY6.LIZ("NS_ParentNested", StringBuilderCache.release(sb2));
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent ev) {
        boolean zOnInterceptTouchEvent;
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (this.j.LIZLLL) {
            zOnInterceptTouchEvent = false;
        } else {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(ev);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, ev, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com.w.nestscroll.ParentNestedScrollView", "com_ss_android_ugc_aweme_common_widget_nestscroll_ParentNestedScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0097  */
    @Override // androidx.core.widget.NestedScrollView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r8) {
        /*
            Method dump skipped, instructions count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2387041IPr.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x022a  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchTouchEvent(android.view.MotionEvent r22) {
        /*
            Method dump skipped, instructions count: 756
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2387041IPr.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final void scrollTo(int i, int i2) {
        if (LJ(i2)) {
            super.onOverScrolled(i, i2, false, false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.1IPv] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.1IQ2] */
    public C2387041IPr(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = new ArrayList<>();
        this.j = new ParentViewScrollStateContext(this);
        this.l = new C1IQ9();
        this.f5039m = new C1IQ7() { // from class: X.1IPv
            @Override // X.C1IQ7
            public final void LIZIZ(long j) {
                C1IQ3 nestedScrollProvider$profile_release = this.LIZ.getNestedScrollProvider$profile_release();
                if (nestedScrollProvider$profile_release != null) {
                    nestedScrollProvider$profile_release.LIZLLL(j);
                }
                C2387061IPt c2387061IPt = this.LIZ.f;
                if (c2387061IPt != null) {
                    c2387061IPt.LIZIZ();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onFlingAtBottom, , scrollY=[");
                sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this.LIZ));
                sb.append("] ,velocityY=[");
                sb.append(j);
                sb.append(']');
                C1FY6.LIZ("NS_ParentNested", StringBuilderCache.release(sb));
            }

            @Override // X.C1IQ7
            public final void LIZ(long j) {
                C2387041IPr c2387041IPr = this.LIZ;
                C2387031IPq c2387031IPq = c2387041IPr.d;
                if (c2387031IPq != null) {
                    c2387031IPq.LIZ(-c2387041IPr.getSContext$profile_release().LJIILLIIL, 1);
                }
                C2387061IPt c2387061IPt = this.LIZ.f;
                if (c2387061IPt != null) {
                    c2387061IPt.LIZIZ();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onFlingAtTop, , scrollY=[");
                sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this.LIZ));
                sb.append("] ,velocityY=[");
                sb.append(j);
                sb.append(']');
                C1FY6.LIZ("NS_ParentNested", StringBuilderCache.release(sb));
            }
        };
        View.OnLayoutChangeListener onLayoutChangeListener = new View.OnLayoutChangeListener() { // from class: X.1IQ4
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                this.a.LJI();
            }
        };
        this.n = new C1IQ8() { // from class: X.1IQ2
            @Override // X.C1IQ8
            public final int LIZ() {
                int i;
                int i2;
                C2387041IPr c2387041IPr = this.LIZ;
                ParentViewScrollStateContext parentViewScrollStateContext = c2387041IPr.j;
                int i3 = parentViewScrollStateContext.LJIIJ;
                if (i3 < 0 || (i = parentViewScrollStateContext.LJIIL) < 0 || (i2 = i3 - i) == 0) {
                    return 0;
                }
                C2387031IPq c2387031IPq = c2387041IPr.d;
                if (c2387031IPq != null) {
                    return c2387031IPq.LIZ(i2, 0);
                }
                return i2;
            }
        };
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d1f00, this);
        addOnLayoutChangeListener(onLayoutChangeListener);
        setOverScrollMode(2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.kj0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        HeadContainerLayout headContainerLayout = (HeadContainerLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.a = headContainerLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.dis);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        ChildNestScrollLayout childNestScrollLayout = (ChildNestScrollLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.b = childNestScrollLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.sf2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        ParentPullDownView parentPullDownView = (ParentPullDownView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.c = parentPullDownView;
        childNestScrollLayout.setParentNestedScrollView(this);
        parentPullDownView.setParentNestedScrollView(this);
        this.k = new NestedScrollOperationPanel(this, headContainerLayout, childNestScrollLayout, parentPullDownView);
        LJFF();
    }

    @Override // androidx.core.widget.NestedScrollView, androidx.core.view.NestedScrollingParent2
    public final void onStopNestedScroll(View target, int i) {
        Intrinsics.checkNotNullParameter(target, "target");
        super.onStopNestedScroll(target, i);
        if (i == 0) {
            ParentViewScrollStateContext parentViewScrollStateContext = this.j;
            boolean z = parentViewScrollStateContext.LJFF;
            parentViewScrollStateContext.LJFF = false;
            parentViewScrollStateContext.LIZIZ(ParentViewScrollStateContext.State.NESTED_SCROLL_TOUCH, z, false);
        } else {
            ParentViewScrollStateContext parentViewScrollStateContext2 = this.j;
            boolean z2 = parentViewScrollStateContext2.LJI;
            parentViewScrollStateContext2.LJI = false;
            parentViewScrollStateContext2.LIZIZ(ParentViewScrollStateContext.State.NESTED_SCROLL_FLING, z2, false);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStopNestedScroll, target=[");
        sb.append(target);
        sb.append("] ,type=[");
        sb.append(i);
        sb.append(']');
        C1FY6.LIZ("NS_ParentNested", StringBuilderCache.release(sb));
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final void onOverScrolled(int i, int i2, boolean z, boolean z2) {
        if (LJ(i2)) {
            super.onOverScrolled(i, i2, z, z2);
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        C2387051IPs c2387051IPs = this.e;
        if (c2387051IPs != null) {
            c2387051IPs.LIZ();
        }
    }

    @Override // androidx.core.widget.NestedScrollView, androidx.core.view.NestedScrollingParent2
    public final boolean onStartNestedScroll(View child, View target, int i, int i2) {
        boolean z;
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        C1IQ3 c1iq3 = this.h;
        if (c1iq3 != null && !c1iq3.LJFF()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C1FY6.LIZ("NS_ParentNested", "onStartNestedScroll, child unNested , accept = false");
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStartNestedScroll, target=[");
        sb.append(target);
        sb.append("], type=[");
        sb.append(i2);
        sb.append(']');
        C1FY6.LIZ("NS_ParentNested", StringBuilderCache.release(sb));
        return super.onStartNestedScroll(child, target, i, i2);
    }

    @Override // androidx.core.widget.NestedScrollView, androidx.core.view.NestedScrollingParent2
    public final void onNestedPreScroll(View target, int i, int i2, int[] consumed, int i3) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        C2387031IPq c2387031IPq = this.d;
        if (c2387031IPq == null) {
            return;
        }
        if (i3 == 0) {
            ParentViewScrollStateContext parentViewScrollStateContext = this.j;
            boolean z = parentViewScrollStateContext.LJFF;
            parentViewScrollStateContext.LJFF = true;
            parentViewScrollStateContext.LIZIZ(ParentViewScrollStateContext.State.NESTED_SCROLL_TOUCH, z, true);
        } else {
            ParentViewScrollStateContext parentViewScrollStateContext2 = this.j;
            boolean z2 = parentViewScrollStateContext2.LJI;
            parentViewScrollStateContext2.LJI = true;
            parentViewScrollStateContext2.LIZIZ(ParentViewScrollStateContext.State.NESTED_SCROLL_FLING, z2, true);
        }
        consumed[1] = i2 - c2387031IPq.LIZ(i2, i3);
        super.onNestedPreScroll(target, i, i2, consumed, i3);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onNestedPreScroll, dy=[");
        sb.append(i2);
        sb.append("] , consumedY=[");
        sb.append(consumed[1]);
        sb.append("] , maxScrollY=[");
        sb.append(getMaxScrollY());
        sb.append("],type=[");
        sb.append(i3);
        sb.append(']');
        C1FY6.LIZ("NS_ParentNested", StringBuilderCache.release(sb));
    }

    @Override // androidx.core.widget.NestedScrollView, androidx.core.view.NestedScrollingParent3
    public final void onNestedScroll(View target, int i, int i2, int i3, int i4, int i5, int[] consumed) {
        int iLIZ;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        C2387031IPq c2387031IPq = this.d;
        if (c2387031IPq != null) {
            iLIZ = c2387031IPq.LIZ(i4, i5);
        } else {
            iLIZ = 0;
        }
        consumed[1] = i4 - iLIZ;
        super.onNestedScroll(target, i, i2, i3, iLIZ, i5, consumed);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onNestedScroll, dyUncomsumed=[");
        sb.append(i4);
        sb.append("] , dy=[");
        sb.append(iLIZ);
        sb.append("] ,scrollY=[");
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
        sb.append("] , childHeight=[");
        ChildNestScrollLayout childNestScrollLayout = this.b;
        if (childNestScrollLayout != null) {
            numValueOf = Integer.valueOf(childNestScrollLayout.getMeasuredHeight());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append("] ,maxScrollY=[");
        sb.append(getMaxScrollY());
        sb.append("] ,type=[");
        sb.append(i5);
        sb.append(']');
        C1FY6.LIZ("NS_ParentNested", StringBuilderCache.release(sb));
    }
}
