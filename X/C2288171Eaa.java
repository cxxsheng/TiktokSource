package X;

import Y.ATListenerS12S0010000_49;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.OverScroller;
import android.widget.ScrollView;
import androidx.core.view.ViewCompat;
import androidx.core.widget.NestedScrollView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.ui.IDrawChildHook;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.utils.BackgroundDrawable;
import com.lynx.tasm.behavior.ui.utils.BorderRadius;
import com.lynx.tasm.gesture.arena.GestureArenaManager;
import com.relax.relaxui.behaviors.scroll.UIScrollView;
import com.ss.android.ugc.aweme.lancet.RemoveViewLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import t.TimonTransmit;

/* renamed from: X.1Eaa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2288171Eaa extends NestedScrollView implements IDrawChildHook.IDrawChildHookBinding {
    public int A;
    public int B;
    public Rect C;
    public boolean a;
    public Boolean b;
    public final UIScrollView c;
    public C2288021EaL d;
    public boolean e;
    public C2288181Eab f;
    public int g;
    public int h;
    public boolean i;
    public boolean j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public ArrayList<InterfaceC2288231Eag> f4829m;
    public IDrawChildHook n;
    public final RunnableC2288201Ead o;
    public int p;
    public int q;
    public final Rect r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f4830t;
    public int u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;

    public int getContentHeight() {
        return this.l;
    }

    public int getContentWidth() {
        return this.k;
    }

    public C2288181Eab getHScrollView() {
        return this.f;
    }

    public LinearLayout getLinearLayout() {
        return this.d;
    }

    public int getOrientation() {
        return getOrientation();
    }

    public int getRealScrollX() {
        if (this.i) {
            return this.f.getScrollX();
        }
        return getScrollX();
    }

    public int getRealScrollY() {
        if (this.i) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this.f);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
    }

    @Override // android.view.ViewGroup
    public final void removeAllViews() {
        if (this.e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.d);
            return;
        }
        RemoveViewLancet.addHookInfoIfEnabled(this);
        super.removeAllViews();
        this.e = true;
    }

    public final void LJIIIIZZ() {
        int i;
        ArrayList<InterfaceC2288231Eag> arrayList = this.f4829m;
        if (arrayList != null) {
            Iterator<InterfaceC2288231Eag> it = arrayList.iterator();
            while (it.hasNext()) {
                InterfaceC2288231Eag next = it.next();
                if (next != null) {
                    next.onScrollStart();
                }
            }
        }
        if (!this.j && !this.y) {
            i = 3;
        } else {
            i = 1;
        }
        LJFF(i);
        this.p = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
        this.q = this.f.getScrollX();
        TimonTransmit.android_view_View_postDelayed(this, this.o, 100L);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final void computeScroll() {
        GestureArenaManager gestureArenaManager;
        super.computeScroll();
        UIScrollView uIScrollView = this.c;
        if (uIScrollView != null) {
            if (uIScrollView.mPendingScrollToIndex != -1) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("computeScroll: apply mPendingScrollToIndex when computing scroll ");
                sb.append(this.c.mPendingScrollToIndex);
                LLog.i("LynxUIScrollView", StringBuilderCache.release(sb));
                setScrollToIndex(this.c.mPendingScrollToIndex);
                this.c.mPendingScrollToIndex = -1;
            }
            this.c.handleComputeScroll();
            if (this.c.isEnableNewGesture() && (gestureArenaManager = this.c.getGestureArenaManager()) != null) {
                gestureArenaManager.computeScroll();
            }
        }
    }

    @Override // com.lynx.tasm.behavior.ui.IDrawChildHook.IDrawChildHookBinding
    public final void bindDrawChildHook(IDrawChildHook iDrawChildHook) {
        this.n = iDrawChildHook;
    }

    public void setBlockDescendantFocusability(boolean z) {
        this.f4830t = z;
    }

    @Override // android.view.View
    public void setClipBounds(Rect rect) {
        this.C = rect;
    }

    public void setForceCanScroll(boolean z) {
        this.z = z;
    }

    public void setScrollBarEnable(boolean z) {
        setVerticalScrollBarEnabled(z);
    }

    @Override // androidx.core.widget.NestedScrollView
    public final int computeScrollDeltaToGetChildRectOnScreen(Rect rect) {
        if (!this.f4830t) {
            return super.computeScrollDeltaToGetChildRectOnScreen(rect);
        }
        return 0;
    }

    public void setEnableScroll(boolean z) {
        ATListenerS12S0010000_49 aTListenerS12S0010000_49 = new ATListenerS12S0010000_49(z, 0);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.f, aTListenerS12S0010000_49);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, aTListenerS12S0010000_49);
    }

    public final void LJIIIZ(int i) {
        ArrayList<InterfaceC2288231Eag> arrayList = this.f4829m;
        if (arrayList != null) {
            Iterator<InterfaceC2288231Eag> it = arrayList.iterator();
            while (it.hasNext()) {
                InterfaceC2288231Eag next = it.next();
                if (next != null) {
                    next.onScrollStateChanged(i);
                }
            }
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    public final void addView(View view) {
        if (this.e) {
            addView(view);
        } else {
            super.addView(view);
            this.e = true;
        }
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        if (this.c.isEnableNewGesture()) {
            return super.canScrollVertically(i);
        }
        if ((!this.z || this.i) && !super.canScrollVertically(i)) {
            return false;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        if (this.e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.d, view);
            return;
        }
        RemoveViewLancet.addHookInfoIfEnabled(this, view);
        super.removeView(view);
        this.e = true;
    }

    @Override // android.view.ViewGroup
    public final void removeViewAt(int i) {
        if (this.e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(this.d, i);
            return;
        }
        RemoveViewLancet.addHookInfoIfEnabled(this);
        super.removeViewAt(i);
        this.e = true;
    }

    public void setOnScrollListener(InterfaceC2288231Eag interfaceC2288231Eag) {
        if (this.f4829m == null) {
            this.f4829m = new ArrayList<>();
        }
        if (interfaceC2288231Eag != null) {
            this.f4829m.add(interfaceC2288231Eag);
        }
    }

    public void setOrientation(int i) {
        if (i == 0) {
            setOrientation(0);
            this.i = true;
        } else {
            if (i != 1) {
                return;
            }
            setOrientation(1);
            this.i = false;
        }
    }

    public final void LJFF(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyStateChange ");
        sb.append(this.A);
        sb.append(" -> ");
        sb.append(i);
        LLog.i("LynxUIScrollView", StringBuilderCache.release(sb));
        int i2 = this.A;
        if (i2 != i) {
            this.B = i2;
            this.A = i;
            LJIIIZ(i);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.c.isEnableNewGesture()) {
            if (Boolean.FALSE.equals(this.b)) {
                return true;
            }
            if (motionEvent.getActionMasked() == 2 && this.b != null && !this.a) {
                motionEvent.setAction(0);
                this.a = true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.core.widget.NestedScrollView
    public final void fling(int i) {
        super.fling(i);
        if (this.A == 1) {
            LJFF(2);
        }
        ArrayList<InterfaceC2288231Eag> arrayList = this.f4829m;
        if (arrayList != null) {
            Iterator<InterfaceC2288231Eag> it = arrayList.iterator();
            while (it.hasNext()) {
                InterfaceC2288231Eag next = it.next();
                if (next != null) {
                    next.onFling();
                }
            }
        }
    }

    public final void LJ(View view) {
        Field declaredField;
        try {
            if (view instanceof HorizontalScrollView) {
                declaredField = HorizontalScrollView.class.getDeclaredField("mScroller");
            } else {
                if (view instanceof ScrollView) {
                    declaredField = ScrollView.class.getDeclaredField("mScroller");
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("did not find mScroller in ");
                sb.append(view.getClass().getName());
                LLog.w("AndroidScrollView", StringBuilderCache.release(sb));
            }
            if (declaredField != null) {
                declaredField.setAccessible(true);
                OverScroller overScroller = (OverScroller) declaredField.get(view);
                if (!overScroller.isFinished()) {
                    overScroller.abortAnimation();
                    return;
                }
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("did not find mScroller in ");
            sb2.append(view.getClass().getName());
            LLog.w("AndroidScrollView", StringBuilderCache.release(sb2));
        } catch (Throwable th) {
            LLog.w("AndroidScrollView", th.getMessage());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0026  */
    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r3) {
        /*
            r2 = this;
            boolean r0 = r2.i
            if (r0 != 0) goto L26
            com.relax.relaxui.behaviors.scroll.UIScrollView r0 = r2.c
            boolean r0 = r0.mPreferenceConsumeGesture
            if (r0 == 0) goto Le
            r0 = 1
            r2.requestDisallowInterceptTouchEvent(r0)
        Le:
            com.relax.relaxui.behaviors.scroll.UIScrollView r0 = r2.c
            boolean r0 = r0.isEnableNewGesture()
            if (r0 == 0) goto L32
            java.lang.Boolean r0 = r2.b
            if (r0 == 0) goto L20
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L32
        L20:
            int r0 = r3.getActionMasked()
            if (r0 == 0) goto L32
        L26:
            r0 = 0
        L27:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto L49
            boolean r1 = r0.booleanValue()
            goto L37
        L32:
            boolean r0 = super.onInterceptTouchEvent(r3)
            goto L27
        L37:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L48
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L48
            if (r0 == 0) goto L48
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L48
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L48
            if (r0 == 0) goto L48
            defpackage.v2.LIZIZ(r1, r3, r2)     // Catch: java.lang.Exception -> L48
        L48:
            return r1
        L49:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2288171Eaa.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setScrollToIndex(int i) {
        int childCount;
        int left;
        UIScrollView uIScrollView = this.c;
        if (uIScrollView != null && (childCount = uIScrollView.getChildCount()) != 0 && i >= 0 && i < childCount && this.c.getChildAt(i) != null) {
            if (this.i) {
                int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this.f);
                this.f.getScrollX();
                LynxBaseUI childAt = this.c.getChildAt(i);
                if (ViewCompat.getLayoutDirection(this) == 1) {
                    left = (childAt.getLeft() + childAt.getWidth()) - this.c.getWidth();
                } else {
                    left = childAt.getLeft();
                }
                LJII(left, iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY, false);
                return;
            }
            LJII(getScrollX(), this.c.getChildAt(i).getTop(), false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int iWidth;
        int iHeight;
        Drawable background = getBackground();
        if (background instanceof BackgroundDrawable) {
            BackgroundDrawable backgroundDrawable = (BackgroundDrawable) background;
            RectF directionAwareBorderInsets = backgroundDrawable.getDirectionAwareBorderInsets();
            BorderRadius borderRadius = backgroundDrawable.getBorderRadius();
            Rect bounds = this.C;
            if (bounds == null) {
                bounds = background.getBounds();
            }
            Path path = new Path();
            float f = bounds.left + directionAwareBorderInsets.left;
            float f2 = bounds.top + directionAwareBorderInsets.top;
            int i = this.g;
            RectF rectF = new RectF(f, f2 + i, bounds.right - directionAwareBorderInsets.right, (bounds.bottom - directionAwareBorderInsets.bottom) + i);
            if (borderRadius == null) {
                path.addRect(rectF, Path.Direction.CW);
            } else {
                path.addRoundRect(rectF, BackgroundDrawable.RoundRectPath.newBorderRadius(borderRadius.getArray(), directionAwareBorderInsets, 1.0f), Path.Direction.CW);
            }
            int iSave = canvas.save();
            canvas.clipPath(path);
            super.dispatchDraw(canvas);
            canvas.restoreToCount(iSave);
            return;
        }
        if (getParent() instanceof ViewGroup) {
            getParent();
            if (getClipBounds() == null) {
                Rect rect = this.r;
                int scrollX = getScrollX();
                int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
                int scrollX2 = getScrollX();
                Rect rect2 = this.C;
                if (rect2 == null) {
                    iWidth = getWidth();
                } else {
                    iWidth = rect2.width();
                }
                int i2 = scrollX2 + iWidth;
                int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
                Rect rect3 = this.C;
                if (rect3 == null) {
                    iHeight = getHeight();
                } else {
                    iHeight = rect3.height();
                }
                rect.set(scrollX, iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY, i2, iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY2 + iHeight);
                canvas.clipRect(this.r);
            }
        }
        super.dispatchDraw(canvas);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d1  */
    @Override // androidx.core.widget.NestedScrollView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        /*
            Method dump skipped, instructions count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2288171Eaa.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedPreFling(float f, float f2) {
        boolean zDispatchNestedPreFling = super.dispatchNestedPreFling(f, f2);
        if (zDispatchNestedPreFling) {
            LJIIIZ(4);
        }
        return zDispatchNestedPreFling;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.1Ead] */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.1EaL, android.widget.LinearLayout] */
    public C2288171Eaa(Context context, UIScrollView uIScrollView) {
        super(context);
        this.a = true;
        this.c = uIScrollView;
        setVerticalScrollBarEnabled(false);
        setOverScrollMode(2);
        setFadingEdgeLength(0);
        setScrollContainer(false);
        this.r = new Rect();
        this.f4829m = new ArrayList<>();
        if (this.d == null) {
            final Context context2 = getContext();
            ?? r1 = new LinearLayout(context2) { // from class: X.1EaL
                @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
                public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
                }

                @Override // android.view.ViewGroup, android.view.View
                public final void dispatchDraw(Canvas canvas) {
                    IDrawChildHook iDrawChildHook = this.a.n;
                    if (iDrawChildHook != null) {
                        iDrawChildHook.beforeDispatchDraw(canvas);
                    }
                    super.dispatchDraw(canvas);
                    IDrawChildHook iDrawChildHook2 = this.a.n;
                    if (iDrawChildHook2 != null) {
                        iDrawChildHook2.afterDispatchDraw(canvas);
                    }
                }

                @Override // android.view.View
                public final boolean canScrollHorizontally(int i) {
                    if (this.a.c.isEnableNewGesture()) {
                        return super.canScrollHorizontally(i);
                    }
                    C2288171Eaa c2288171Eaa = this.a;
                    if ((!c2288171Eaa.z || !c2288171Eaa.i) && !super.canScrollHorizontally(i)) {
                        return false;
                    }
                    return true;
                }

                @Override // android.view.View
                public final boolean onTouchEvent(MotionEvent motionEvent) {
                    Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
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

                @Override // android.widget.LinearLayout, android.view.View
                public final void onMeasure(int i, int i2) {
                    C2288171Eaa c2288171Eaa = this.a;
                    setMeasuredDimension(c2288171Eaa.k, c2288171Eaa.l);
                }

                @Override // android.view.ViewGroup
                public final boolean drawChild(Canvas canvas, View view, long j) {
                    boolean zDrawChild;
                    Rect rectBeforeDrawChild;
                    IDrawChildHook iDrawChildHook = this.a.n;
                    if (iDrawChildHook != null && (rectBeforeDrawChild = iDrawChildHook.beforeDrawChild(canvas, view, j)) != null) {
                        canvas.save();
                        canvas.clipRect(rectBeforeDrawChild);
                        zDrawChild = super.drawChild(canvas, view, j);
                        canvas.restore();
                    } else {
                        zDrawChild = super.drawChild(canvas, view, j);
                    }
                    IDrawChildHook iDrawChildHook2 = this.a.n;
                    if (iDrawChildHook2 != null) {
                        iDrawChildHook2.afterDrawChild(canvas, view, j);
                    }
                    return zDrawChild;
                }
            };
            this.d = r1;
            r1.setOrientation(1);
            setWillNotDraw(true);
            setFocusableInTouchMode(true);
            C2288181Eab c2288181Eab = new C2288181Eab(this, getContext(), uIScrollView);
            this.f = c2288181Eab;
            c2288181Eab.setOverScrollMode(2);
            this.f.setFadingEdgeLength(0);
            this.f.setWillNotDraw(true);
            this.f.addView(this.d, new FrameLayout.LayoutParams(-1, -1));
            addView(this.f, new FrameLayout.LayoutParams(-2, -2));
        }
        this.o = new Runnable(this) { // from class: X.1Ead
            public CallbackRunnable _d_p;
            public final WeakReference<C2288171Eaa> a;

            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                if (this.a.get() != null) {
                    C2288171Eaa c2288171Eaa = this.a.get();
                    int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(c2288171Eaa);
                    int scrollX = c2288171Eaa.f.getScrollX();
                    if (!c2288171Eaa.i ? c2288171Eaa.p - iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY != 0 : c2288171Eaa.q - scrollX != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (!c2288171Eaa.j && z) {
                        c2288171Eaa.LJFF(0);
                        ArrayList<InterfaceC2288231Eag> arrayList = c2288171Eaa.f4829m;
                        if (arrayList != null) {
                            Iterator<InterfaceC2288231Eag> it = arrayList.iterator();
                            while (it.hasNext()) {
                                InterfaceC2288231Eag next = it.next();
                                if (next != null) {
                                    next.onScrollStop();
                                }
                            }
                        }
                        c2288171Eaa.c.scrollToBounce(true);
                        return;
                    }
                    c2288171Eaa.p = iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
                    c2288171Eaa.q = scrollX;
                    TimonTransmit.android_view_View_postDelayed(c2288171Eaa, this, 100L);
                }
            }

            {
                this.a = new WeakReference<>(this);
            }
        };
    }

    public final void LJI(int i, int i2) {
        int iUpdateBorderStatus = this.c.updateBorderStatus(i, i2, 0, 0);
        if (this.c.mEnableScrollToLowerEdgeEvent && UIScrollView.isLower(iUpdateBorderStatus)) {
            this.c.sendCustomEvent(getScrollX(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), getScrollX(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), "scrolltoloweredge");
        }
        if (this.c.mEnableScrollToUpperEdgeEvent && UIScrollView.isUpper(iUpdateBorderStatus)) {
            this.c.sendCustomEvent(getScrollX(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), getScrollX(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), "scrolltoupperedge");
        }
        if (this.c.mEnableScrollToNormalStateEvent && !UIScrollView.isUpper(iUpdateBorderStatus) && !UIScrollView.isLower(iUpdateBorderStatus)) {
            this.c.sendCustomEvent(getScrollX(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), getScrollX(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), "scrolltonormalstate");
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    public final void addView(View view, int i) {
        if (this.e) {
            addView(view, i);
        } else {
            super.addView(view, i);
            this.e = true;
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (this.e) {
            addView(view, layoutParams);
        } else {
            super.addView(view, layoutParams);
            this.e = true;
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedFling(float f, float f2, boolean z) {
        boolean zDispatchNestedFling = super.dispatchNestedFling(f, f2, z);
        if (zDispatchNestedFling) {
            LJIIIZ(4);
        }
        return zDispatchNestedFling;
    }

    public final void LJII(int i, int i2, boolean z) {
        if (this.h == i && this.g == i2) {
            return;
        }
        if (z) {
            if (this.i) {
                this.f.setSmoothScrollingEnabled(true);
                this.f.LIZIZ(i, i2);
                return;
            } else {
                setSmoothScrollingEnabled(true);
                smoothScrollTo(i, i2);
                return;
            }
        }
        if (this.i) {
            LJ(this.f);
            this.f.scrollTo(i, i2);
        } else {
            LJ(this);
            scrollTo(i, i2);
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (this.e) {
            addView(view, i, layoutParams);
        } else {
            super.addView(view, i, layoutParams);
            this.e = true;
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, int i2) {
        if (this.e) {
            addView(view, i, i2);
        } else {
            super.addView(view, i, i2);
            this.e = true;
        }
    }

    @Override // android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        setPadding(i, i2, i3, i4);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        boolean zDispatchNestedPreScroll = super.dispatchNestedPreScroll(i, i2, iArr, iArr2);
        if (zDispatchNestedPreScroll) {
            LJIIIZ(4);
        }
        return zDispatchNestedPreScroll;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        if (i2 == this.g) {
            return;
        }
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
        if (this.A == 0) {
            LJIIIIZZ();
        }
        ArrayList<InterfaceC2288231Eag> arrayList = this.f4829m;
        if (arrayList != null) {
            Iterator<InterfaceC2288231Eag> it = arrayList.iterator();
            while (it.hasNext()) {
                InterfaceC2288231Eag next = it.next();
                if (next != null) {
                    next.onScrollChanged(i, i2, i3, i4);
                }
            }
        }
        if (!this.j && !this.s) {
            this.c.scrollToBounce(true);
        }
        LJI(i, i2);
    }

    @Override // androidx.core.widget.NestedScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // androidx.core.widget.NestedScrollView, androidx.core.view.NestedScrollingChild2
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        boolean zDispatchNestedPreScroll = super.dispatchNestedPreScroll(i, i2, iArr, iArr2, i3);
        if (zDispatchNestedPreScroll) {
            LJIIIZ(4);
        }
        return zDispatchNestedPreScroll;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        boolean zDispatchNestedScroll = super.dispatchNestedScroll(i, i2, i3, i4, iArr);
        if (zDispatchNestedScroll) {
            LJIIIZ(4);
        }
        return zDispatchNestedScroll;
    }

    @Override // androidx.core.widget.NestedScrollView, androidx.core.view.NestedScrollingChild2
    public final boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr, int i5) {
        boolean zDispatchNestedScroll = super.dispatchNestedScroll(i, i2, i3, i4, iArr, i5);
        if (zDispatchNestedScroll) {
            LJIIIZ(4);
        }
        return zDispatchNestedScroll;
    }
}
