package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.widget.HorizontalScrollView;
import android.widget.OverScroller;
import androidx.core.math.MathUtils;
import androidx.core.view.NestedScrollingChild2;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.NestedScrollingParent2;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.lynx.tasm.base.LLog;
import com.relax.relaxui.behaviors.scroll.UIScrollView;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import defpackage.v2;
import java.lang.reflect.Field;

/* renamed from: X.1Eac, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2288191Eac extends HorizontalScrollView implements NestedScrollingParent2, NestedScrollingChild2 {
    public boolean a;
    public boolean b;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public final int[] k;
    public final int[] l;

    /* renamed from: m, reason: collision with root package name */
    public final UIScrollView f4831m;
    public OverScroller n;
    public VelocityTracker o;
    public NestedScrollingParentHelper p;
    public NestedScrollingChildHelper q;
    public C2288221Eaf r;

    @Override // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public int getNestedScrollAxes() {
        return this.p.getNestedScrollAxes();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean isNestedScrollingEnabled() {
        return this.q.isNestedScrollingEnabled();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final void stopNestedScroll() {
        stopNestedScroll(0);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean hasNestedScrollingParent() {
        return hasNestedScrollingParent(0);
    }

    public OverScroller getHScroller() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        OverScroller overScroller = this.n;
        if (overScroller != null) {
            return overScroller;
        }
        try {
            Field declaredField = HorizontalScrollView.class.getDeclaredField("mScroller");
            if (declaredField != null) {
                declaredField.setAccessible(true);
                Object obj = declaredField.get(this);
                if (obj instanceof OverScroller) {
                    this.n = (OverScroller) obj;
                }
            }
        } catch (IllegalAccessException unused) {
            LLog.e("LynxNestedHorizontalScrollView", "Failed to get mScroller of HorizontalScrollView!");
        } catch (NoSuchFieldException unused2) {
            LLog.e("LynxNestedHorizontalScrollView", "Failed to get mScroller field of HorizontalScrollView!");
        }
        return this.n;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final void computeScroll() {
        OverScroller hScroller;
        boolean z;
        if (this.a && (hScroller = getHScroller()) != null) {
            if (hScroller.computeScrollOffset()) {
                int currX = hScroller.getCurrX();
                int i = currX - this.j;
                if (dispatchNestedPreScroll(i, 0, this.l, null, 1)) {
                    i -= this.l[0];
                }
                if (i != 0) {
                    int scrollRange = this.f4831m.getScrollRange();
                    int scrollX = getScrollX();
                    int i2 = scrollX + i;
                    if (i2 >= 0 && i2 <= scrollRange) {
                        z = false;
                    } else {
                        z = true;
                    }
                    int iClamp = MathUtils.clamp(i2, 0, scrollRange);
                    if (z && !hasNestedScrollingParent(1)) {
                        hScroller.springBack(iClamp, 0, 0, scrollRange, 0, 0);
                    }
                    super.scrollTo(iClamp, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
                    int scrollX2 = getScrollX() - scrollX;
                    dispatchNestedScroll(scrollX2, 0, i - scrollX2, 0, null, 1);
                }
                this.j = currX;
                ViewCompat.postInvalidateOnAnimation(this);
                return;
            }
            if (hasNestedScrollingParent(1)) {
                stopNestedScroll(1);
            }
            this.j = 0;
            C2288221Eaf c2288221Eaf = this.r;
            if (c2288221Eaf == null || !this.c) {
                return;
            }
            c2288221Eaf.LIZJ.getScrollX();
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(c2288221Eaf.LIZJ);
            View view = c2288221Eaf.LIZJ;
            if (!(view instanceof C2288191Eac)) {
                return;
            }
            C2288191Eac c2288191Eac = (C2288191Eac) view;
            if (c2288221Eaf.LIZ) {
                c2288191Eac.LIZIZ(c2288221Eaf.LJ, iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
                c2288221Eaf.LIZ = false;
                return;
            } else {
                if (!c2288221Eaf.LIZIZ) {
                    return;
                }
                c2288191Eac.LIZIZ(c2288221Eaf.LJ, iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
                c2288221Eaf.LIZIZ = false;
                return;
            }
        }
        super.computeScroll();
    }

    public void setEnableNewBounce(boolean z) {
        this.c = z;
    }

    public void setEnableNewNested(boolean z) {
        this.a = z;
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean hasNestedScrollingParent(int i) {
        return this.q.hasNestedScrollingParent(i);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onStopNestedScroll(View view) {
        onStopNestedScroll(view, 0);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void setNestedScrollingEnabled(boolean z) {
        this.q.setNestedScrollingEnabled(z);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean startNestedScroll(int i) {
        return startNestedScroll(i, 0);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final void stopNestedScroll(int i) {
        this.q.stopNestedScroll(i);
    }

    public final void LIZ(MotionEvent motionEvent) {
        int i;
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.d) {
            if (actionIndex == 0) {
                i = 1;
            } else {
                i = 0;
            }
            this.e = (int) motionEvent.getX(i);
            this.d = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.o;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    @Override // android.widget.HorizontalScrollView
    public void fling(int i) {
        OverScroller hScroller;
        if (this.a && (hScroller = getHScroller()) != null) {
            if (getChildCount() > 0) {
                startNestedScroll(1, 1);
                hScroller.fling(getScrollX(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), i, 0, Integer.MIN_VALUE, UserPublishActiveness.INVALID_VALUE, 0, 0, 0, 0);
                ViewCompat.postInvalidateOnAnimation(this);
                this.j = getScrollX();
                return;
            }
            return;
        }
        super.fling(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0137  */
    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r12) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2288191Eac.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        ViewParent parent;
        boolean zOnTouchEvent;
        boolean z;
        boolean z2;
        if (!this.a) {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        } else if (this.c && this.r != null) {
            zOnTouchEvent = false;
        } else {
            int actionMasked = motionEvent.getActionMasked();
            if (this.o == null) {
                this.o = VelocityTracker.obtain();
            }
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            if (actionMasked == 0) {
                this.i = 0;
            }
            motionEventObtain.offsetLocation(this.i, 0.0f);
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        if (actionMasked != 3) {
                            if (actionMasked != 5) {
                                if (actionMasked == 6) {
                                    LIZ(motionEvent);
                                    int iFindPointerIndex = motionEvent.findPointerIndex(this.d);
                                    if (iFindPointerIndex != -1) {
                                        this.e = (int) motionEvent.getX(iFindPointerIndex);
                                    }
                                }
                            } else {
                                int actionIndex = motionEvent.getActionIndex();
                                this.e = (int) motionEvent.getX(actionIndex);
                                this.d = motionEvent.getPointerId(actionIndex);
                            }
                        } else {
                            int scrollRange = this.f4831m.getScrollRange();
                            OverScroller hScroller = getHScroller();
                            if (this.b && getChildCount() > 0 && hScroller != null && hScroller.springBack(getScrollX(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), 0, scrollRange, 0, 0)) {
                                ViewCompat.postInvalidateOnAnimation(this);
                            }
                            this.b = false;
                            this.d = -1;
                            VelocityTracker velocityTracker = this.o;
                            if (velocityTracker != null) {
                                velocityTracker.recycle();
                                this.o = null;
                            }
                            stopNestedScroll(0);
                        }
                    } else {
                        int iFindPointerIndex2 = motionEvent.findPointerIndex(this.d);
                        if (iFindPointerIndex2 != -1) {
                            int x = (int) motionEvent.getX(iFindPointerIndex2);
                            int i = this.e - x;
                            if (dispatchNestedPreScroll(i, 0, this.l, this.k, 0)) {
                                i -= this.l[0];
                                motionEventObtain.offsetLocation(this.k[0], 0.0f);
                                this.i += this.k[0];
                            }
                            if (!this.b && Math.abs(i) > this.f) {
                                this.b = true;
                                ViewParent parent2 = getParent();
                                if (parent2 != null) {
                                    parent2.requestDisallowInterceptTouchEvent(true);
                                }
                                if (i > 0) {
                                    i -= this.f;
                                } else {
                                    i += this.f;
                                }
                            }
                            if (this.b) {
                                this.e = x - this.k[0];
                                int scrollRange2 = this.f4831m.getScrollRange();
                                int scrollX = getScrollX();
                                int i2 = scrollX + i;
                                if (i2 >= 0 && i2 <= scrollRange2) {
                                    z2 = false;
                                } else {
                                    z2 = true;
                                }
                                int iClamp = MathUtils.clamp(i2, 0, scrollRange2);
                                OverScroller hScroller2 = getHScroller();
                                if (z2 && !hasNestedScrollingParent(1) && hScroller2 != null) {
                                    hScroller2.springBack(iClamp, 0, 0, scrollRange2, 0, 0);
                                }
                                super.scrollTo(iClamp, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
                                if (z2 && !hasNestedScrollingParent(0)) {
                                    this.o.clear();
                                }
                                int scrollX2 = getScrollX() - scrollX;
                                if (dispatchNestedScroll(scrollX2, 0, i - scrollX2, 0, this.k, 0)) {
                                    int i3 = this.e;
                                    int i4 = this.k[0];
                                    this.e = i3 - i4;
                                    this.i += i4;
                                    motionEventObtain.offsetLocation(i4, 0.0f);
                                }
                            }
                        }
                    }
                } else {
                    VelocityTracker velocityTracker2 = this.o;
                    velocityTracker2.computeCurrentVelocity(1000, this.h);
                    int i5 = -((int) velocityTracker2.getXVelocity(this.d));
                    int scrollRange3 = this.f4831m.getScrollRange();
                    OverScroller hScroller3 = getHScroller();
                    if (getChildCount() > 0) {
                        if (Math.abs(i5) > this.g) {
                            if ((getScrollX() > 0 || i5 > 0) && (getScrollX() < scrollRange3 || i5 < 0)) {
                                z = true;
                            } else {
                                z = false;
                            }
                            float f = i5;
                            if (!dispatchNestedPreFling(f, 0.0f)) {
                                dispatchNestedFling(f, 0.0f, z);
                                fling(i5);
                            }
                        } else if (hScroller3 != null && hScroller3.springBack(getScrollX(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), 0, scrollRange3, 0, 0)) {
                            ViewCompat.postInvalidateOnAnimation(this);
                        }
                    }
                    this.b = false;
                    this.d = -1;
                    VelocityTracker velocityTracker3 = this.o;
                    if (velocityTracker3 != null) {
                        velocityTracker3.recycle();
                        this.o = null;
                    }
                    stopNestedScroll(0);
                }
            } else {
                if (getChildCount() != 0) {
                    OverScroller hScroller4 = getHScroller();
                    if (hScroller4 != null) {
                        boolean z3 = !hScroller4.isFinished();
                        this.b = z3;
                        if (z3 && (parent = getParent()) != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                        hScroller4.abortAnimation();
                    }
                    this.e = (int) motionEvent.getX();
                    this.d = motionEvent.getPointerId(0);
                    startNestedScroll(1, 0);
                }
                zOnTouchEvent = false;
            }
            VelocityTracker velocityTracker4 = this.o;
            if (velocityTracker4 != null) {
                velocityTracker4.addMovement(motionEventObtain);
            }
            motionEventObtain.recycle();
            zOnTouchEvent = true;
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedPreFling(float f, float f2) {
        return this.q.dispatchNestedPreFling(f, f2);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean startNestedScroll(int i, int i2) {
        return this.q.startNestedScroll(i, i2);
    }

    public final void LIZIZ(int i, int i2) {
        if (this.a && getHScroller() != null) {
            this.j = getScrollX();
        }
        super.smoothScrollTo(i, i2);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onStopNestedScroll(View view, int i) {
        C2288221Eaf c2288221Eaf;
        if (this.c && (c2288221Eaf = this.r) != null) {
            int scrollX = c2288221Eaf.LIZJ.getScrollX();
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(c2288221Eaf.LIZJ);
            if (1 != i) {
                View view2 = c2288221Eaf.LIZJ;
                if (view2 instanceof C2288191Eac) {
                    C2288191Eac c2288191Eac = (C2288191Eac) view2;
                    int i2 = c2288221Eaf.LJ;
                    if (scrollX != i2) {
                        c2288191Eac.LIZIZ(i2, iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
                    }
                    c2288191Eac.stopNestedScroll(i);
                    return;
                }
                return;
            }
            return;
        }
        this.p.onStopNestedScroll(view, i);
        stopNestedScroll(i);
    }

    public C2288191Eac(Context context, UIScrollView uIScrollView) {
        super(context);
        this.d = -1;
        this.k = new int[2];
        this.l = new int[2];
        this.f4831m = uIScrollView;
        this.p = new NestedScrollingParentHelper(this);
        this.q = new NestedScrollingChildHelper(this);
        this.r = new C2288221Eaf((C2288181Eab) this, this.p);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f = viewConfiguration.getScaledTouchSlop();
        this.g = viewConfiguration.getScaledMinimumFlingVelocity();
        this.h = viewConfiguration.getScaledMaximumFlingVelocity();
        setNestedScrollingEnabled(false);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedFling(float f, float f2, boolean z) {
        return this.q.dispatchNestedFling(f, f2, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        onNestedScrollAccepted(view, view2, i, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        return onStartNestedScroll(view, view2, i, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        C2288221Eaf c2288221Eaf;
        if (this.c && (c2288221Eaf = this.r) != null) {
            c2288221Eaf.getClass();
            return false;
        }
        return dispatchNestedPreFling(f, f2);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return dispatchNestedPreScroll(i, i2, iArr, iArr2, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        dispatchNestedPreScroll(i, i2, iArr, null, 0);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScrollAccepted(View view, View view2, int i, int i2) {
        C2288221Eaf c2288221Eaf;
        if (this.c && (c2288221Eaf = this.r) != null) {
            c2288221Eaf.LJFF.onNestedScrollAccepted(view, view2, i, i2);
        } else {
            this.p.onNestedScrollAccepted(view, view2, i, i2);
            startNestedScroll(1, i2);
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final boolean onStartNestedScroll(View view, View view2, int i, int i2) {
        if (this.c && this.r != null) {
            if ((i & 1) == 0) {
                return false;
            }
            return true;
        }
        if ((i & 1) == 0) {
            return false;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        C2288221Eaf c2288221Eaf;
        boolean z2 = false;
        if (this.c && (c2288221Eaf = this.r) != null) {
            c2288221Eaf.getClass();
            return false;
        }
        if (z) {
            return false;
        }
        int scrollX = getScrollX();
        int scrollRange = this.f4831m.getScrollRange();
        if ((scrollX > 0 || f > 0.0f) && (scrollX < scrollRange || f < 0.0f)) {
            z2 = true;
        }
        if (!dispatchNestedPreFling(f, 0.0f)) {
            dispatchNestedFling(f, 0.0f, z2);
            fling((int) f);
        }
        return true;
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return dispatchNestedScroll(i, i2, i3, i4, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        onNestedScroll(view, i, i2, i3, i4, 0);
    }

    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        return this.q.dispatchNestedPreScroll(i, i2, iArr, iArr2, i3);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr, int i3) {
        C2288221Eaf c2288221Eaf;
        if (this.c && (c2288221Eaf = this.r) != null) {
            if (1 != i3) {
                int scrollX = c2288221Eaf.LIZJ.getScrollX();
                int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(c2288221Eaf.LIZJ);
                View view2 = c2288221Eaf.LIZJ;
                if (view2 instanceof C2288191Eac) {
                    HorizontalScrollView horizontalScrollView = (HorizontalScrollView) view2;
                    int i4 = c2288221Eaf.LIZLLL;
                    int i5 = c2288221Eaf.LJ;
                    if (!view.canScrollHorizontally(-1) && i < 0) {
                        if (scrollX + i < 0) {
                            horizontalScrollView.scrollTo(0, iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
                        } else {
                            horizontalScrollView.requestDisallowInterceptTouchEvent(true);
                            horizontalScrollView.scrollBy(i, 0);
                        }
                        iArr[0] = i;
                    } else if (scrollX < i5 && i > 0) {
                        horizontalScrollView.requestDisallowInterceptTouchEvent(true);
                        if (scrollX + i > i5) {
                            horizontalScrollView.scrollBy(i5 - scrollX, 0);
                        } else {
                            horizontalScrollView.scrollBy(i, 0);
                        }
                        iArr[0] = i;
                    }
                    if (!view.canScrollHorizontally(1) && i > 0) {
                        if (scrollX + i > i4) {
                            horizontalScrollView.scrollTo(i4, iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
                        } else {
                            horizontalScrollView.requestDisallowInterceptTouchEvent(true);
                            horizontalScrollView.scrollBy(i, 0);
                        }
                        iArr[0] = i;
                        return;
                    }
                    if (i5 >= scrollX || scrollX > i4 || i >= 0) {
                        return;
                    }
                    horizontalScrollView.requestDisallowInterceptTouchEvent(true);
                    if (scrollX + i < i5) {
                        horizontalScrollView.scrollBy(i5 - scrollX, 0);
                    } else {
                        horizontalScrollView.scrollBy(i, 0);
                    }
                    iArr[0] = i;
                    return;
                }
                return;
            }
            return;
        }
        dispatchNestedPreScroll(i, i2, iArr, null, i3);
    }

    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr, int i5) {
        return this.q.dispatchNestedScroll(i, i2, i3, i4, iArr, i5);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4, int i5) {
        C2288221Eaf c2288221Eaf;
        C2288191Eac c2288191Eac;
        OverScroller hScroller;
        if (this.c && (c2288221Eaf = this.r) != null) {
            if (i5 != 0) {
                int scrollX = c2288221Eaf.LIZJ.getScrollX();
                int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(c2288221Eaf.LIZJ);
                View view2 = c2288221Eaf.LIZJ;
                if ((view2 instanceof C2288191Eac) && (hScroller = (c2288191Eac = (C2288191Eac) view2).getHScroller()) != null) {
                    int i6 = c2288221Eaf.LIZLLL;
                    int i7 = c2288221Eaf.LJ;
                    if (!c2288221Eaf.LIZ) {
                        if (i < 0 && i3 < 0) {
                            c2288191Eac.LIZIZ(0, iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
                            c2288221Eaf.LIZ = true;
                        }
                    } else if (scrollX == 0 && hScroller.isFinished()) {
                        c2288191Eac.LIZIZ(i7, iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
                        c2288221Eaf.LIZ = false;
                    }
                    if (!c2288221Eaf.LIZIZ) {
                        if (i > 0 && i3 > 0) {
                            c2288191Eac.LIZIZ(i6, iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
                            c2288221Eaf.LIZIZ = true;
                            return;
                        }
                        return;
                    }
                    if (scrollX != i6 || !hScroller.isFinished()) {
                        return;
                    }
                    c2288191Eac.LIZIZ(i7, iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
                    c2288221Eaf.LIZIZ = false;
                    return;
                }
                return;
            }
            return;
        }
        int scrollX2 = getScrollX();
        scrollBy(i3, 0);
        int scrollX3 = getScrollX() - scrollX2;
        dispatchNestedScroll(scrollX3, 0, i3 - scrollX3, 0, null, i5);
    }
}
