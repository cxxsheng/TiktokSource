package X;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import androidx.core.widget.NestedScrollView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.behavior.ui.IDrawChildHook;
import com.ss.android.ugc.aweme.lancet.RemoveViewLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import t.TimonTransmit;

/* renamed from: X.1EaM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2288031EaM extends NestedScrollView implements IDrawChildHook.IDrawChildHookBinding {
    public C2288011EaK a;
    public boolean b;
    public C2288041EaN c;
    public int d;
    public int e;
    public boolean f;
    public int g;
    public int h;
    public boolean i;
    public boolean j;
    public ArrayList<InterfaceC2288061EaP> k;
    public IDrawChildHook l;

    /* renamed from: m, reason: collision with root package name */
    public RunnableC2288051EaO f4827m;
    public int n;
    public int o;
    public final int p;
    public int q;

    public int getContentHeight() {
        return this.h;
    }

    public int getContentWidth() {
        return this.g;
    }

    public HorizontalScrollView getHScrollView() {
        return this.c;
    }

    public LinearLayout getLinearLayout() {
        return this.a;
    }

    public int getOrientation() {
        return getOrientation();
    }

    public final void finalize() throws Throwable {
        TimonTransmit.android_view_View_removeCallbacks(this, this.f4827m);
        super.finalize();
    }

    @Override // android.view.ViewGroup
    public final void removeAllViews() {
        if (this.b) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.a);
            return;
        }
        RemoveViewLancet.addHookInfoIfEnabled(this);
        super.removeAllViews();
        this.b = true;
    }

    @Override // com.lynx.tasm.behavior.ui.IDrawChildHook.IDrawChildHookBinding
    public final void bindDrawChildHook(IDrawChildHook iDrawChildHook) {
        this.l = iDrawChildHook;
    }

    public void setOnScrollListener(InterfaceC2288061EaP interfaceC2288061EaP) {
        this.k.add(interfaceC2288061EaP);
    }

    public void setScrollBarEnable(boolean z) {
        setVerticalScrollBarEnabled(z);
        setHorizontalScrollBarEnabled(z);
    }

    public final void LJFF(int i) {
        this.q = i;
        Iterator<InterfaceC2288061EaP> it = this.k.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ();
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    public final void addView(View view) {
        if (this.b) {
            addView(view);
        } else {
            super.addView(view);
            this.b = true;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        if (this.b) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.a, view);
            return;
        }
        RemoveViewLancet.addHookInfoIfEnabled(this, view);
        super.removeView(view);
        this.b = true;
    }

    @Override // android.view.ViewGroup
    public final void removeViewAt(int i) {
        if (this.b) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(this.a, i);
            return;
        }
        RemoveViewLancet.addHookInfoIfEnabled(this);
        super.removeViewAt(i);
        this.b = true;
    }

    public void setOrientation(int i) {
        if (i == 0) {
            setOrientation(0);
            this.f = true;
        } else {
            if (i != 1) {
                return;
            }
            setOrientation(1);
            this.f = false;
        }
    }

    public final void LJ(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.i = true;
            return;
        }
        if (motionEvent.getAction() != 1) {
            return;
        }
        if (this.j) {
            LJFF(2);
            Iterator<InterfaceC2288061EaP> it = this.k.iterator();
            while (it.hasNext()) {
                it.next().onScrollCancel();
            }
        }
        this.j = false;
        this.i = false;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zOnInterceptTouchEvent;
        if (!this.f) {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        } else {
            zOnInterceptTouchEvent = false;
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
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.vie4.childitem.AndroidNestedScrollView", "com_bytedance_ies_xelement_viewpager_childitem_AndroidNestedScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.1EaO] */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.1EaK, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.1EaN, android.view.View] */
    public C2288031EaM(Context context) {
        super(context);
        this.p = 300;
        setVerticalScrollBarEnabled(false);
        setOverScrollMode(2);
        setFadingEdgeLength(0);
        setScrollContainer(false);
        this.k = new ArrayList<>();
        if (this.a == null) {
            ?? r1 = new LinearLayout(getContext()) { // from class: X.1EaK
                @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
                public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
                }

                @Override // android.view.ViewGroup, android.view.View
                public final void dispatchDraw(Canvas canvas) {
                    IDrawChildHook iDrawChildHook = this.a.l;
                    if (iDrawChildHook != null) {
                        iDrawChildHook.beforeDispatchDraw(canvas);
                    }
                    super.dispatchDraw(canvas);
                    IDrawChildHook iDrawChildHook2 = this.a.l;
                    if (iDrawChildHook2 != null) {
                        iDrawChildHook2.afterDispatchDraw(canvas);
                    }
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
                            CatcherTrace.reportThrowable(e, "c.b.ie.xe.vie4.childitem.AndroidNestedScrollView$1", "com_bytedance_ies_xelement_viewpager_childitem_AndroidNestedScrollView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }

                @Override // android.widget.LinearLayout, android.view.View
                public final void onMeasure(int i, int i2) {
                    C2288031EaM c2288031EaM = this.a;
                    setMeasuredDimension(c2288031EaM.g, c2288031EaM.h);
                }

                @Override // android.view.ViewGroup
                public final boolean drawChild(Canvas canvas, View view, long j) {
                    IDrawChildHook iDrawChildHook = this.a.l;
                    if (iDrawChildHook != null) {
                        iDrawChildHook.beforeDrawChild(canvas, view, j);
                    }
                    boolean zDrawChild = super.drawChild(canvas, view, j);
                    IDrawChildHook iDrawChildHook2 = this.a.l;
                    if (iDrawChildHook2 != null) {
                        iDrawChildHook2.afterDrawChild(canvas, view, j);
                    }
                    return zDrawChild;
                }
            };
            this.a = r1;
            r1.setOrientation(1);
            setWillNotDraw(true);
            final Context context2 = getContext();
            ?? r12 = new HorizontalScrollView(context2) { // from class: X.1EaN
                @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
                public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
                    boolean zOnInterceptTouchEvent;
                    if (this.a.f) {
                        zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
                    } else {
                        zOnInterceptTouchEvent = false;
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
                            CatcherTrace.reportThrowable(e, "c.b.ie.xe.vie4.childitem.AndroidNestedScrollView$2", "com_bytedance_ies_xelement_viewpager_childitem_AndroidNestedScrollView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }

                @Override // android.widget.HorizontalScrollView, android.view.View
                public final boolean onTouchEvent(MotionEvent motionEvent) {
                    boolean zOnTouchEvent;
                    C2288031EaM c2288031EaM = this.a;
                    if (c2288031EaM.f) {
                        c2288031EaM.LJ(motionEvent);
                        if (motionEvent.getAction() == 0) {
                            C2288031EaM c2288031EaM2 = this.a;
                            c2288031EaM2.LJFF(c2288031EaM2.q);
                        }
                        if (motionEvent.getAction() == 1) {
                            C2288031EaM c2288031EaM3 = this.a;
                            c2288031EaM3.getClass();
                            c2288031EaM3.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(c2288031EaM3);
                            c2288031EaM3.o = c2288031EaM3.c.getScrollX();
                            TimonTransmit.android_view_View_postDelayed(c2288031EaM3, c2288031EaM3.f4827m, c2288031EaM3.p);
                        }
                        zOnTouchEvent = super.onTouchEvent(motionEvent);
                    } else {
                        zOnTouchEvent = false;
                    }
                    Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
                    if (boolValueOf != null) {
                        boolean zBooleanValue = boolValueOf.booleanValue();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                v2.LIZJ(zBooleanValue, motionEvent, this);
                                return zBooleanValue;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.ie.xe.vie4.childitem.AndroidNestedScrollView$2", "com_bytedance_ies_xelement_viewpager_childitem_AndroidNestedScrollView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }

                @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
                public final void onMeasure(int i, int i2) {
                    super.onMeasure(i, i2);
                }

                @Override // android.view.View
                public final void onScrollChanged(int i, int i2, int i3, int i4) {
                    super.onScrollChanged(i, i2, i3, i4);
                    C2288031EaM c2288031EaM = this.a;
                    if (i == c2288031EaM.e) {
                        return;
                    }
                    if (c2288031EaM.i && !c2288031EaM.j) {
                        c2288031EaM.j = true;
                        c2288031EaM.LJFF(1);
                        Iterator<InterfaceC2288061EaP> it = c2288031EaM.k.iterator();
                        while (it.hasNext()) {
                            it.next().onScrollStart();
                        }
                    } else {
                        c2288031EaM.LJFF(c2288031EaM.q);
                        Iterator<InterfaceC2288061EaP> it2 = c2288031EaM.k.iterator();
                        while (it2.hasNext()) {
                            it2.next().onScrollChanged();
                        }
                    }
                    if (this.a.e != getScrollX()) {
                        this.a.e = getScrollX();
                    }
                }
            };
            this.c = r12;
            r12.setHorizontalScrollBarEnabled(false);
            setOverScrollMode(2);
            setFadingEdgeLength(0);
            setWillNotDraw(true);
            addView(this.a, new FrameLayout.LayoutParams(-1, -1));
            addView(this.c, new FrameLayout.LayoutParams(-2, -2));
        }
        this.f4827m = new Runnable(this) { // from class: X.1EaO
            public CallbackRunnable _d_p;
            public final WeakReference<C2288031EaM> a;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.get() != null) {
                    C2288031EaM c2288031EaM = this.a.get();
                    int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(c2288031EaM);
                    int scrollX = c2288031EaM.c.getScrollX();
                    if (!c2288031EaM.f ? c2288031EaM.n - iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY != 0 : c2288031EaM.o - scrollX != 0) {
                        c2288031EaM.n = iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
                        c2288031EaM.o = scrollX;
                        TimonTransmit.android_view_View_postDelayed(c2288031EaM, this, c2288031EaM.p);
                    } else {
                        c2288031EaM.LJFF(0);
                        Iterator<InterfaceC2288061EaP> it = c2288031EaM.k.iterator();
                        while (it.hasNext()) {
                            it.next().onScrollStop();
                        }
                    }
                }
            }

            {
                this.a = new WeakReference<>(this);
            }
        };
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        if (!this.f) {
            LJ(motionEvent);
            if (motionEvent.getAction() == 0) {
                LJFF(this.q);
            }
            if (motionEvent.getAction() == 1) {
                this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
                this.o = getScrollX();
                TimonTransmit.android_view_View_postDelayed(this, this.f4827m, this.p);
            }
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        } else {
            zOnTouchEvent = false;
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.vie4.childitem.AndroidNestedScrollView", "com_bytedance_ies_xelement_viewpager_childitem_AndroidNestedScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (this.b) {
            addView(view, layoutParams);
        } else {
            super.addView(view, layoutParams);
            this.b = true;
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    public final void addView(View view, int i) {
        if (this.b) {
            addView(view, i);
        } else {
            super.addView(view, i);
            this.b = true;
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, int i2) {
        if (this.b) {
            addView(view, i, i2);
        } else {
            super.addView(view, i, i2);
            this.b = true;
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (this.b) {
            addView(view, i, layoutParams);
        } else {
            super.addView(view, i, layoutParams);
            this.b = true;
        }
    }

    @Override // android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        setPadding(i, i2, i3, i4);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        if (i2 == this.d) {
            return;
        }
        if (this.i && !this.j) {
            this.j = true;
            LJFF(1);
            Iterator<InterfaceC2288061EaP> it = this.k.iterator();
            while (it.hasNext()) {
                it.next().onScrollStart();
            }
        } else {
            LJFF(this.q);
            Iterator<InterfaceC2288061EaP> it2 = this.k.iterator();
            while (it2.hasNext()) {
                it2.next().onScrollChanged();
            }
        }
        if (this.d != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this)) {
            this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
        }
    }
}
