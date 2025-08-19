package X;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AdapterView;
import androidx.core.view.NestedScrollingChild2;
import androidx.core.view.NestedScrollingChild3;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.widget.nestscroll.NestedScrollOperationPanel;
import com.ss.android.ugc.aweme.common.widget.nestscroll.view.ParentPullDownView;
import com.ss.android.ugc.aweme.profile.cardentry.CardEntriesScrollView;
import com.ss.android.ugc.aweme.profile.ui.EnterpriseRecyclerView;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import t.TimonTransmit;

/* renamed from: X.1IPp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2387021IPp extends C2387041IPr implements C10UV, C1IQA, C1IQF {
    public int o;
    public int p;
    public C1323980kRt q;
    public InterfaceC1323960kRr r;
    public final ArrayList<InterfaceC1323930kRo> s;

    /* renamed from: t, reason: collision with root package name */
    public int f5038t;
    public boolean u;
    public boolean v;
    public ViewPager w;
    public final C19418510rM x;
    public final ArrayList<InterfaceC1323930kRo> y;
    public final ArrayList<InterfaceC1323930kRo> z;

    @Deprecated(message = "没有业务方使用，未来会优化掉")
    public static /* synthetic */ void getMinY$annotations() {
    }

    @Override // X.C10UV
    @Deprecated(message = "不需要了")
    public final void QE(DmtTabLayout dmtTabLayout) {
    }

    @Override // X.C10UV
    public final boolean nx() {
        return false;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    @Deprecated(message = "不需要了")
    public final void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    @Deprecated(message = "原来也没实现")
    public final void onPageScrolled(int i, float f, int i2) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    @Deprecated(message = "原来也没实现")
    public final void onPageSelected(int i) {
    }

    @Override // X.C10UV
    @Deprecated(message = "不需要了")
    public void setConflictScrollableView(ViewGroup viewGroup) {
    }

    public void setCurScrollY(int i) {
    }

    public void setMaxY(int i) {
    }

    public void setSticked(boolean z) {
    }

    @Override // X.C10UV
    @Deprecated(message = "不需要了")
    public void settCardEntriesScrollView(CardEntriesScrollView cardEntriesScrollView) {
    }

    @Override // X.C10UV
    public void settCardEntriesScrollViewV3(CardEntriesScrollView cardEntriesScrollView) {
    }

    @Override // X.C10UV
    public C1323980kRt getHelper() {
        return this.q;
    }

    @Override // X.C10UV
    public int getMaxY() {
        return this.f5038t;
    }

    @Override // X.C10UV
    public int getMinY() {
        return this.o;
    }

    @Override // X.C10UV
    public InterfaceC1323960kRr getMotionEventConsumer() {
        return this.r;
    }

    @Override // X.C10UV
    public int getTabsMarginTop() {
        return this.p;
    }

    @Override // X.C10UV
    public int getCurScrollY() {
        return getRealScrollY();
    }

    @Override // X.C10UV
    public ViewParent getViewParent() {
        return getParent();
    }

    @Override // X.C10UV
    public final void Kx() {
        getNestedScrollPanel().LIZLLL.LIZLLL();
    }

    @Override // X.C10UV
    public final boolean ay() {
        if (getRealScrollY() >= getMaxY()) {
            return true;
        }
        return false;
    }

    @Override // X.C10UV
    public final void ql() {
        getNestedScrollPanel().LIZIZ(true);
    }

    public final void LJII() {
        int measuredHeight;
        if (this.u) {
            measuredHeight = getNestedScrollPanel().LIZIZ.getMeasuredHeight() - getTabsMarginTop();
        } else {
            measuredHeight = 0;
        }
        this.f5038t = measuredHeight;
    }

    @Override // X.C10UV
    public final void aj() {
        NestedScrollOperationPanel nestedScrollPanel = getNestedScrollPanel();
        C2387041IPr c2387041IPr = nestedScrollPanel.LIZ;
        C2387061IPt c2387061IPt = c2387041IPr.f;
        if (c2387061IPt != null) {
            c2387061IPt.LIZIZ();
        }
        C2387031IPq c2387031IPq = c2387041IPr.d;
        if (c2387031IPq != null) {
            ParentPullDownView parentPullDownView = c2387031IPq.LJFF.LIZIZ;
            parentPullDownView.a.abortAnimation();
            TimonTransmit.android_view_View_removeCallbacks(parentPullDownView, parentPullDownView.h);
            C1IQ0 c1iq0 = c2387031IPq.LJ;
            ValueAnimator valueAnimator = c1iq0.LJ;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            c1iq0.LJ = null;
            c1iq0.LIZLLL.LJIJJ = false;
        }
        nestedScrollPanel.LIZLLL.setCurrentHeight(0);
        nestedScrollPanel.LIZ.scrollTo(0, 0);
    }

    @Override // X.C10UV
    public final void tR() {
        C2387061IPt c2387061IPt = this.f;
        if (c2387061IPt != null) {
            c2387061IPt.LIZIZ();
        }
        C2387031IPq c2387031IPq = this.d;
        if (c2387031IPq != null) {
            ParentPullDownView parentPullDownView = c2387031IPq.LJFF.LIZIZ;
            parentPullDownView.a.abortAnimation();
            TimonTransmit.android_view_View_removeCallbacks(parentPullDownView, parentPullDownView.h);
            C1IQ0 c1iq0 = c2387031IPq.LJ;
            ValueAnimator valueAnimator = c1iq0.LJ;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            c1iq0.LJ = null;
            c1iq0.LIZLLL.LJIJJ = false;
        }
    }

    public void setHelper(C1323980kRt c1323980kRt) {
        this.q = c1323980kRt;
    }

    @Override // X.C10UV
    public void setMinY(int i) {
        this.o = i;
    }

    @Override // X.C10UV
    public void setMotionEventConsumer(InterfaceC1323960kRr interfaceC1323960kRr) {
        this.r = interfaceC1323960kRr;
    }

    @Override // X.C10UV
    public final void LJJIIJZLJL(boolean z) {
        getNestedScrollPanel().LIZIZ(z);
    }

    @Override // X.C10UV
    public void setCanScrollUp(boolean z) {
        this.u = z;
        LJII();
    }

    @Override // X.C10UV
    public void setTabsMarginTop(int i) {
        this.p = i;
        LJII();
    }

    @Override // X.C10UV
    public final void Fl(InterfaceC1323930kRo interfaceC1323930kRo) {
        TypeIntrinsics.asMutableCollection(this.s).remove(interfaceC1323930kRo);
    }

    @Override // X.C10UV
    public final void Yk(InterfaceC1323930kRo interfaceC1323930kRo) {
        if (interfaceC1323930kRo != null && !this.s.contains(interfaceC1323930kRo)) {
            this.s.add(interfaceC1323930kRo);
        }
    }

    @Override // X.C10UV
    @Deprecated(message = "与registerOnScrollChangeListener合并")
    public void setOnScrollListener(InterfaceC1323930kRo onScrollListener) {
        Intrinsics.checkNotNullParameter(onScrollListener, "onScrollListener");
        Yk(onScrollListener);
    }

    @Override // X.C10UV
    public void setChildViewPager(ViewPager viewPager) {
        ViewPager viewPager2 = this.w;
        if (viewPager2 != null) {
            viewPager2.removeOnPageChangeListener(this.x);
        }
        if (viewPager != null) {
            viewPager.addOnPageChangeListener(this.x);
            this.w = viewPager;
        }
    }

    @Override // X.C10UV
    public void setPinOnSticked(boolean z) {
        if (z) {
            getNestedScrollPanel().LIZIZ(false);
        }
        getUserStrategy().LIZIZ = z;
    }

    @Override // X.C1IQF
    public final void LIZJ(int i) {
        int iN8;
        this.z.clear();
        this.z.addAll(this.s);
        Iterator<InterfaceC1323930kRo> it = this.z.iterator();
        while (it.hasNext()) {
            InterfaceC1323930kRo next = it.next();
            C1IQ3 nestedScrollProvider$profile_release = getNestedScrollPanel().LIZ.getNestedScrollProvider$profile_release();
            if (nestedScrollProvider$profile_release != null) {
                iN8 = nestedScrollProvider$profile_release.N8();
            } else {
                iN8 = 0;
            }
            next.onScroll(i, iN8);
        }
    }

    @Override // X.C2387041IPr, androidx.core.widget.NestedScrollView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com.w.scr2.CageScrollableLayout", "com_ss_android_ugc_aweme_common_widget_scrollablelayout_CageScrollableLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C10UV
    public void setMaxScrollHeight(int i) {
        this.f5038t = Math.min(i, getNestedScrollPanel().LIZIZ.getMeasuredHeight() - getTabsMarginTop());
        this.f5038t = Math.max(getMaxY(), 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0029, code lost:
    
        if (r1 != 6) goto L13;
     */
    @Override // X.C1IQA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onDispatchTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            X.0kRr r0 = r5.getMotionEventConsumer()
            if (r0 == 0) goto Le
            r0.onDispatchTouchEvent(r6)
        Le:
            java.util.ArrayList<X.0kRo> r0 = r5.y
            r0.clear()
            java.util.ArrayList<X.0kRo> r1 = r5.y
            java.util.ArrayList<X.0kRo> r0 = r5.s
            r1.addAll(r0)
            int r1 = r6.getAction()
            r2 = 0
            r3 = 1
            if (r1 == r3) goto L96
            r0 = 2
            if (r1 == r0) goto L2c
            r0 = 3
            if (r1 == r0) goto L96
            r0 = 6
            if (r1 == r0) goto L96
        L2b:
            return r2
        L2c:
            java.util.ArrayList<X.0kRo> r0 = r5.y
            java.util.Iterator r4 = r0.iterator()
        L32:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L51
            java.lang.Object r3 = r4.next()
            X.0kRo r3 = (X.InterfaceC1323930kRo) r3
            com.ss.android.ugc.aweme.common.widget.nestscroll.interal.ParentViewScrollStateContext r0 = r5.getSContext$profile_release()
            int r1 = r0.LJIIJ
            com.ss.android.ugc.aweme.common.widget.nestscroll.interal.ParentViewScrollStateContext r0 = r5.getSContext$profile_release()
            int r0 = r0.LJIIL
            int r1 = r1 - r0
            float r1 = (float) r1
            r0 = 0
            r3.onScrolled(r0, r1)
            goto L32
        L51:
            boolean r0 = r5.v
            if (r0 == 0) goto L2b
            com.ss.android.ugc.aweme.common.widget.nestscroll.interal.ParentViewScrollStateContext r0 = r5.getSContext$profile_release()
            boolean r0 = r0.LIZLLL
            if (r0 == 0) goto L2b
            com.ss.android.ugc.aweme.common.widget.nestscroll.NestedScrollOperationPanel r0 = r5.getNestedScrollPanel()
            X.1IPr r0 = r0.LIZ
            com.ss.android.ugc.aweme.common.widget.nestscroll.interal.ParentViewScrollStateContext r4 = r0.getSContext$profile_release()
            int r1 = r4.LJIIJJI
            int r0 = r4.LJIIIZ
            int r1 = r1 - r0
            int r3 = java.lang.Math.abs(r1)
            int r1 = r4.LJIIL
            int r0 = r4.LJIIJ
            int r1 = r1 - r0
            int r1 = java.lang.Math.abs(r1)
            int r0 = r4.LIZ
            if (r1 <= r0) goto L2b
            float r1 = (float) r1
            r0 = 1056964608(0x3f000000, float:0.5)
            float r1 = r1 * r0
            float r0 = (float) r3
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L2b
            androidx.viewpager.widget.ViewPager r1 = r5.w
            boolean r0 = r1 instanceof X.C1062803yx
            if (r0 == 0) goto L93
            X.03yx r1 = (X.C1062803yx) r1
            if (r1 == 0) goto L93
            r1.setCanScroll(r2)
        L93:
            r5.v = r2
            return r2
        L96:
            java.util.ArrayList<X.0kRo> r0 = r5.y
            java.util.Iterator r1 = r0.iterator()
        L9c:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Lac
            java.lang.Object r0 = r1.next()
            X.0kRo r0 = (X.InterfaceC1323930kRo) r0
            r0.onScrollEnd()
            goto L9c
        Lac:
            androidx.viewpager.widget.ViewPager r1 = r5.w
            boolean r0 = r1 instanceof X.C1062803yx
            if (r0 == 0) goto Lb9
            X.03yx r1 = (X.C1062803yx) r1
            if (r1 == 0) goto Lb9
            r1.setCanScroll(r3)
        Lb9:
            r5.v = r3
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2387021IPp.onDispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // X.C10UV
    @Deprecated(message = "未来收口回调用方自己处理,这玩意放在嵌套滑动布局中做没啥意义")
    public final void qz(long j, Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        TimonTransmit.android_view_View_postDelayed(this, runnable, j);
    }

    @Override // X.C10UV
    public final int Pl(int i, int i2) {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) < 0) {
            return 0;
        }
        int realScrollY = getRealScrollY();
        int i3 = i2 + realScrollY;
        int i4 = this.f5038t;
        if (i3 >= i4) {
            i3 = i4;
        }
        return i3 - realScrollY;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.10rM] */
    public C2387021IPp(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.q = new C1323980kRt();
        this.s = new ArrayList<>();
        this.u = true;
        this.v = true;
        setNestedScrollProvider(new C1IQ3() { // from class: X.1IPx
            @Override // X.C1IQ3
            public final int N8() {
                return this.LIZ.f5038t;
            }

            @Override // X.C1IQ3
            public final boolean LIZIZ() {
                C1323980kRt helper = this.LIZ.getHelper();
                if (helper != null) {
                    return helper.LIZIZ();
                }
                return true;
            }

            @Override // X.C1IQ3
            public final int LJ() {
                if (this.LIZ.getMeasuredHeight() > 0) {
                    return this.LIZ.getMeasuredHeight() - this.LIZ.getTabsMarginTop();
                }
                return 0;
            }

            @Override // X.C1IQ3
            public final boolean LJFF() {
                View viewLIZ;
                C1323980kRt helper = this.LIZ.getHelper();
                if (helper == null || (viewLIZ = helper.LIZ()) == null || (viewLIZ instanceof EnterpriseRecyclerView)) {
                    return false;
                }
                if (!(viewLIZ instanceof NestedScrollingChild3) && !(viewLIZ instanceof NestedScrollingChild2)) {
                    return false;
                }
                return true;
            }

            @Override // X.C1IQ3
            public final int LJI() {
                return (this.LIZ.getNestedScrollPanel().LIZIZ.getMeasuredHeight() / 3) * 2;
            }

            @Override // X.C1IQ3
            public final boolean LIZ() {
                View viewLIZ;
                C2387021IPp c2387021IPp = this.LIZ;
                if (c2387021IPp.getHelper() != null) {
                    C1323980kRt helper = c2387021IPp.getHelper();
                    if (helper != null && (viewLIZ = helper.LIZ()) != null) {
                        if (viewLIZ instanceof AdapterView) {
                            if (((ViewGroup) viewLIZ).getChildCount() != 0) {
                                return false;
                            }
                        } else {
                            if ((viewLIZ instanceof RecyclerView) && ((ViewGroup) viewLIZ).getChildCount() == 0) {
                                return true;
                            }
                            return false;
                        }
                    } else {
                        return false;
                    }
                }
                return true;
            }

            @Override // X.C1IQ3
            public final void LIZJ(MotionEvent ev) {
                View viewLIZ;
                Intrinsics.checkNotNullParameter(ev, "ev");
                C1323980kRt helper = this.LIZ.getHelper();
                if (helper != null && (viewLIZ = helper.LIZ()) != null) {
                    viewLIZ.dispatchTouchEvent(ev);
                }
            }

            @Override // X.C1IQ3
            public final void LIZLLL(long j) {
                C1323980kRt helper = this.LIZ.getHelper();
                if (helper != null) {
                    helper.LIZJ((int) j, Integer.MIN_VALUE, 800);
                }
            }
        });
        getNestedScrollPanel().LIZIZ.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.1IQ5
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                this.a.LJII();
            }
        });
        getDispatchTouchListeners$profile_release().add(this);
        C2387051IPs c2387051IPs = this.e;
        if (c2387051IPs != null) {
            c2387051IPs.LJ.add(this);
        }
        this.x = new ViewPager.OnPageChangeListener() { // from class: X.10rM
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
                boolean z;
                C1IQ9 userStrategy = this.a.getUserStrategy();
                if (i == 0) {
                    z = true;
                } else {
                    z = false;
                }
                userStrategy.LIZ = z;
            }
        };
        this.y = new ArrayList<>();
        this.z = new ArrayList<>();
        Paint paint = new Paint();
        paint.setColor(-65536);
        paint.setTextSize(23.0f);
    }
}
