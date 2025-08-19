package com.bytedance.alligator.tools.now.camera.ui;

import X.C0BCK;
import X.C0XNL;
import X.C1795780wir;
import X.C706770RhA;
import X.InterfaceC1771890w6K;
import X.InterfaceC1772820w7p;
import X.InterfaceC1774740wAv;
import X.InterfaceC1775460wC5;
import X.InterfaceC1775470wC6;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Scroller;
import android.widget.TextView;
import androidx.core.math.MathUtils;
import com.GlobalProxyLancet;
import com.bytedance.alligator.tools.now.camera.ui.TabHost;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes30.dex */
public class TabHost extends FrameLayout implements View.OnTouchListener {
    public int a;
    public int b;
    public boolean c;
    public List<Integer> d;
    public Scroller e;
    public LinearLayout f;
    public GestureDetector g;
    public InterfaceC1775460wC5 h;
    public final ArrayList<OnTabIndexChangedListener> i;
    public final ArrayList<InterfaceC1772820w7p> j;
    public InterfaceC1775470wC6 k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public float f5252m;
    public float n;
    public float o;
    public float p;
    public View q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f5253t;
    public int u;
    public Boolean v;
    public FrameLayout w;
    public VelocityTracker x;
    public boolean y;
    public boolean z;

    public interface OnTabIndexChangedListener {

        /* renamed from: com.bytedance.alligator.tools.now.camera.ui.TabHost$OnTabIndexChangedListener$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            public static boolean $default$blockSelected(OnTabIndexChangedListener onTabIndexChangedListener, int i, int i2) {
                return false;
            }
        }

        void LIZ(int i, int i2, int i3, boolean z);

        boolean blockSelected(int i, int i2);
    }

    public void setOnCurrentTabClickListener(InterfaceC1774740wAv interfaceC1774740wAv) {
    }

    public int getCurrentIndex() {
        return this.a;
    }

    public int getTabCount() {
        LinearLayout linearLayout = this.f;
        if (linearLayout == null) {
            return 0;
        }
        return linearLayout.getChildCount();
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.container);
    }

    public final void LJII() {
        boolean z;
        int i;
        int iIntValue;
        int i2;
        int iIntValue2;
        if (this.f5252m < this.n) {
            z = true;
        } else {
            z = false;
        }
        float scrollX = this.f.getScrollX() + ((Integer) ((ArrayList) this.d).get(0)).intValue();
        int size = ((ArrayList) this.d).size();
        if (z) {
            i2 = size - 1;
            i = 0;
            while (i2 >= 0) {
                if (i2 > 0) {
                    iIntValue2 = (int) ((((Integer) ((ArrayList) this.d).get(i2)).intValue() - ((Integer) ((ArrayList) this.d).get(i2 - 1)).intValue()) * 0.5d);
                } else {
                    iIntValue2 = 0;
                }
                if (((Integer) ((ArrayList) this.d).get(i2)).intValue() - iIntValue2 < scrollX) {
                    break;
                }
                i = i2;
                i2--;
            }
            i2 = i;
        } else {
            i = 0;
            for (int i3 = 0; i3 < size; i3++) {
                if (i3 < size - 1) {
                    iIntValue = (int) ((((Integer) ((ArrayList) this.d).get(i3 + 1)).intValue() - ((Integer) ((ArrayList) this.d).get(i3)).intValue()) * 0.5d);
                } else {
                    iIntValue = 0;
                }
                if (((Integer) ((ArrayList) this.d).get(i3)).intValue() + iIntValue >= scrollX) {
                    i2 = i3;
                    break;
                }
                i = i3;
            }
            i2 = i;
        }
        LIZLLL(i2, 2);
    }

    private void setIndexValueActual(int i) {
        this.a = i;
    }

    public void setAdjustLayout(Boolean bool) {
        this.v = bool;
    }

    public void setEditContainerView(FrameLayout frameLayout) {
        this.w = frameLayout;
    }

    public void setIndexValue(int i) {
        setIndexValueActual(i);
    }

    public void setScrollEnabled(boolean z) {
        this.c = z;
    }

    public void setScrollFlyingOptimize(boolean z) {
        this.y = z;
    }

    public void setTabHostGestureListener(InterfaceC1775460wC5 interfaceC1775460wC5) {
        this.h = interfaceC1775460wC5;
    }

    public void setTouchEventWrapper(InterfaceC1775470wC6 interfaceC1775470wC6) {
        this.k = interfaceC1775470wC6;
    }

    public void setNormalTextColor(int i) {
        this.s = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), i);
    }

    public void setSelectedTextColor(int i) {
        this.r = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), i);
    }

    public void setStartMargin(int i) {
        this.u = i;
        LinearLayout linearLayout = this.f;
        if (linearLayout != null && (linearLayout instanceof ScrollableLinearLayout)) {
            ((ScrollableLinearLayout) linearLayout).setCanMeasureExtra(i);
        }
    }

    private void setNextOrPrev(boolean z) {
        int i;
        int currentIndex = getCurrentIndex();
        if (z) {
            i = currentIndex + 1;
        } else {
            i = currentIndex - 1;
        }
        if (i < ((ArrayList) this.d).size() && i >= 0) {
            LIZLLL(i, 2);
        } else {
            LIZLLL(currentIndex, 2);
        }
    }

    public void setTabTextColor(int i) {
        if (this.f == null) {
            return;
        }
        for (int i2 = 0; i2 < this.f.getChildCount(); i2++) {
            LJI(i2, i);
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
                CatcherTrace.reportThrowable(e, "c.b.all1.t.now.cam1.ui.tab24", "com_bytedance_alligator_tools_now_camera_ui_TabHost_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setTabTextSize(int i) {
        LinearLayout linearLayout = this.f;
        if (linearLayout == null) {
            return;
        }
        int childCount = linearLayout.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = this.f.getChildAt(i2);
            if (childAt != null) {
                if (childAt instanceof C0BCK) {
                    ((C0BCK) childAt).setTabTextSize(i);
                } else if (childAt instanceof TextView) {
                    ((TextView) childAt).setTextSize(i);
                }
            }
        }
    }

    public final void LIZJ(final int i) {
        List<Integer> list = this.d;
        if (list != null && !((ArrayList) list).isEmpty() && this.f != null && i >= 0 && i < ((ArrayList) this.d).size()) {
            final int iIntValue = ((Integer) ((ArrayList) this.d).get(i)).intValue() - ((Integer) ((ArrayList) this.d).get(0)).intValue();
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.f.getScrollX(), iIntValue);
            valueAnimatorOfInt.setDuration(150L);
            valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0wC4
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    int i2;
                    TabHost tabHost = this.a;
                    int i3 = i;
                    int i4 = iIntValue;
                    List<Integer> list2 = tabHost.d;
                    if (list2 != null && !((ArrayList) list2).isEmpty()) {
                        int iIntValue2 = ((Integer) ((ArrayList) tabHost.d).get(i3)).intValue() - ((Integer) ((ArrayList) tabHost.d).get(0)).intValue();
                        if (i4 != iIntValue2) {
                            i2 = iIntValue2 - i4;
                        } else {
                            i2 = 0;
                        }
                        tabHost.f.scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue() + i2, 0);
                    }
                }
            });
            valueAnimatorOfInt.start();
        }
    }

    public final void LJ(int i) {
        int i2;
        int i3 = this.a;
        if (LIZ(i3, i)) {
            InterfaceC1771890w6K monitorService = C1795780wir.LIZ().getMonitorService();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("the set index is ");
            sb.append(i);
            sb.append(" mCurIndex:");
            sb.append(this.a);
            monitorService.i("TabHost", StringBuilderCache.release(sb));
            return;
        }
        InterfaceC1771890w6K monitorService2 = C1795780wir.LIZ().getMonitorService();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("the set index is ");
        sb2.append(i);
        sb2.append(" mCurIndex:");
        sb2.append(this.a);
        monitorService2.i("TabHost", StringBuilderCache.release(sb2));
        setIndexValueActual(i);
        for (int i4 = 0; i4 < this.f.getChildCount(); i4++) {
            if (i4 == i) {
                i2 = this.r;
            } else {
                i2 = this.s;
            }
            LJI(i4, i2);
            if (this.f != null) {
                for (int i5 = 0; i5 < this.f.getChildCount(); i5++) {
                    if (i5 != i) {
                        LJFF(i5, false);
                    }
                }
                LJFF(i, true);
            }
        }
        LIZIZ(i3, i, 0, true);
        requestLayout();
    }

    public final void LJFF(int i, boolean z) {
        View childAt;
        LinearLayout linearLayout = this.f;
        if (linearLayout == null || (childAt = linearLayout.getChildAt(i)) == null) {
            return;
        }
        if (childAt instanceof C0BCK) {
            ((C0BCK) childAt).a.setSelected(z);
        } else {
            if (!(childAt instanceof TextView)) {
                return;
            }
            childAt.setSelected(z);
        }
    }

    public final boolean LIZ(int i, int i2) {
        if (this.j.isEmpty()) {
            return false;
        }
        Iterator<InterfaceC1772820w7p> it = this.j.iterator();
        while (it.hasNext()) {
            if (it.next().intercept()) {
                return true;
            }
        }
        return false;
    }

    public TabHost(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.c = true;
        this.i = new ArrayList<>();
        this.j = new ArrayList<>();
        this.r = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f061be9);
        this.s = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f061bec);
        this.v = Boolean.FALSE;
        this.y = false;
        this.z = false;
        this.f5253t = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.d = new ArrayList();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, this);
        this.e = new Scroller(getContext());
        this.x = VelocityTracker.obtain();
        Context context2 = getContext();
        GestureDetector.OnGestureListener onGestureListener = new GestureDetector.OnGestureListener() { // from class: X.0wC3
            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onDown(MotionEvent motionEvent) {
                return true;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final void onLongPress(MotionEvent motionEvent) {
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final void onShowPress(MotionEvent motionEvent) {
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onSingleTapUp(MotionEvent motionEvent) {
                TabHost tabHost = this.a;
                if (!tabHost.equals(tabHost.q)) {
                    TabHost tabHost2 = this.a;
                    if (!tabHost2.f.equals(tabHost2.q)) {
                        TabHost tabHost3 = this.a;
                        int i = tabHost3.a;
                        int i2 = tabHost3.l;
                        if (i != i2 && !tabHost3.i.isEmpty()) {
                            Iterator<TabHost.OnTabIndexChangedListener> it = tabHost3.i.iterator();
                            while (it.hasNext()) {
                                if (it.next().blockSelected(i, i2)) {
                                    return false;
                                }
                            }
                        }
                        InterfaceC1775460wC5 interfaceC1775460wC5 = this.a.h;
                        if (interfaceC1775460wC5 != null) {
                            interfaceC1775460wC5.LJIILJJIL();
                        }
                        TabHost tabHost4 = this.a;
                        tabHost4.LIZLLL(tabHost4.l, 1);
                    }
                }
                return false;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                TabHost tabHost = this.a;
                if (!tabHost.c) {
                    return false;
                }
                if (f2 < 20.0f) {
                    f2 = 20.0f;
                }
                tabHost.f.scrollBy((int) ((f * 20.0f) / f2), 0);
                this.a.invalidate();
                return true;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                TabHost tabHost = this.a;
                if (tabHost.c && f2 < 20.0f) {
                    Scroller scroller = tabHost.e;
                    scroller.fling(scroller.getFinalX(), this.a.e.getFinalY(), (int) f2, 0, LivePhotoEditExperiments.DEFAULT, (int) f, 0, this.a.getHeight());
                }
                return false;
            }
        };
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TabHost_init");
        this.g = new GestureDetector(context2, onGestureListener, transmitHandler);
    }

    public final void LJI(int i, int i2) {
        View childAt;
        LinearLayout linearLayout = this.f;
        if (linearLayout == null || (childAt = linearLayout.getChildAt(i)) == null) {
            return;
        }
        int i3 = 0;
        if (childAt instanceof C0BCK) {
            C0BCK c0bck = (C0BCK) childAt;
            c0bck.setTextColor(i2);
            int iAlpha = Color.alpha(i2);
            if (c0bck.getTextView() != null) {
                Drawable[] compoundDrawables = c0bck.getTextView().getCompoundDrawables();
                int length = compoundDrawables.length;
                while (i3 < length) {
                    Drawable drawable = compoundDrawables[i3];
                    if (drawable == null) {
                        return;
                    }
                    drawable.setAlpha(iAlpha);
                    i3++;
                }
                return;
            }
            return;
        }
        if (childAt instanceof TextView) {
            TextView textView = (TextView) childAt;
            textView.setTextColor(i2);
            int iAlpha2 = Color.alpha(i2);
            Drawable[] compoundDrawables2 = textView.getCompoundDrawables();
            int length2 = compoundDrawables2.length;
            while (i3 < length2) {
                Drawable drawable2 = compoundDrawables2[i3];
                if (drawable2 == null) {
                    return;
                }
                drawable2.setAlpha(iAlpha2);
                i3++;
            }
        }
    }

    public final void LIZLLL(int i, int i2) {
        int i3;
        int i4 = this.a;
        if (LIZ(i4, i)) {
            InterfaceC1771890w6K monitorService = C1795780wir.LIZ().getMonitorService();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("blocked withoutAnim the set index is ");
            sb.append(i);
            sb.append(" mCurIndex:");
            sb.append(this.a);
            monitorService.i("TabHost", StringBuilderCache.release(sb));
            LIZJ(i4);
            return;
        }
        InterfaceC1771890w6K monitorService2 = C1795780wir.LIZ().getMonitorService();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("withoutAnim the set index is ");
        sb2.append(i);
        sb2.append(" mCurIndex:");
        sb2.append(this.a);
        monitorService2.i("TabHost", StringBuilderCache.release(sb2));
        setIndexValueActual(i);
        for (int i5 = 0; i5 < this.f.getChildCount(); i5++) {
            if (i5 == i) {
                i3 = this.r;
            } else {
                i3 = this.s;
            }
            LJI(i5, i3);
            if (this.f != null) {
                for (int i6 = 0; i6 < this.f.getChildCount(); i6++) {
                    if (i6 != i) {
                        LJFF(i6, false);
                    }
                }
                LJFF(i, true);
            }
        }
        if (i4 != i) {
            LIZIZ(i4, i, i2, false);
        }
        this.b = i4;
        LIZJ(i);
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z = false;
        if (motionEvent.getAction() == 0) {
            getParent().requestDisallowInterceptTouchEvent(true);
            this.f5252m = motionEvent.getX();
            this.o = motionEvent.getY();
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            LinearLayout linearLayout = this.f;
            if (linearLayout != null) {
                int childCount = linearLayout.getChildCount();
                int scrollX = this.f.getScrollX() + ((this.f.getWidth() - getWidth()) / 2);
                int i = 0;
                while (true) {
                    if (i < childCount) {
                        View childAt = this.f.getChildAt(i);
                        if (x < (childAt.getRight() + this.u) - scrollX && x > (childAt.getLeft() + this.u) - scrollX && y < childAt.getBottom() && y > childAt.getTop()) {
                            this.l = i;
                            this.q = childAt;
                            break;
                        }
                        i++;
                    } else {
                        this.q = this.f;
                        break;
                    }
                }
            }
        }
        InterfaceC1775470wC6 interfaceC1775470wC6 = this.k;
        if (interfaceC1775470wC6 != null) {
            interfaceC1775470wC6.onWrapTouchEvent(motionEvent);
        }
        if (this.y) {
            this.x.addMovement(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action != 1) {
            if (action != 2) {
                if (action == 3) {
                    LIZLLL(this.a, 0);
                    InterfaceC1775460wC5 interfaceC1775460wC5 = this.h;
                    if (interfaceC1775460wC5 != null) {
                        interfaceC1775460wC5.LJIILIIL(motionEvent);
                    }
                }
            } else {
                float x2 = motionEvent.getX() - this.f5252m;
                float y2 = motionEvent.getY() - this.o;
                if (Math.abs(x2) > this.f5253t && Math.abs(x2) > Math.abs(y2)) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                } else {
                    getParent().requestDisallowInterceptTouchEvent(false);
                }
                InterfaceC1775460wC5 interfaceC1775460wC52 = this.h;
                if (interfaceC1775460wC52 != null) {
                    interfaceC1775460wC52.onMove(motionEvent);
                }
            }
        } else {
            this.n = motionEvent.getX();
            this.p = motionEvent.getY();
            if (Math.abs(this.n - this.f5252m) >= this.f5253t * 2 && Math.abs(this.p - this.o) <= C706770RhA.LJI(getContext()) / 4) {
                if (this.z) {
                    if (this.n < this.f5252m) {
                        z = true;
                    }
                    setNextOrPrev(z);
                } else if (this.y) {
                    int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.x.computeCurrentVelocity(1000, 10000.0f);
                    float xVelocity = this.x.getXVelocity(pointerId);
                    if (Math.abs(xVelocity) > 6000.0f) {
                        if (xVelocity < 0.0f) {
                            z = true;
                        }
                        setNextOrPrev(z);
                        InterfaceC1771890w6K monitorService = C1795780wir.LIZ().getMonitorService();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("new ");
                        sb.append(xVelocity);
                        monitorService.i("TabHost", StringBuilderCache.release(sb));
                    } else {
                        LJII();
                        InterfaceC1775460wC5 interfaceC1775460wC53 = this.h;
                        if (interfaceC1775460wC53 != null && this.b != this.a) {
                            interfaceC1775460wC53.LJIILJJIL();
                        }
                        InterfaceC1771890w6K monitorService2 = C1795780wir.LIZ().getMonitorService();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Old ");
                        sb2.append(xVelocity);
                        monitorService2.i("TabHost", StringBuilderCache.release(sb2));
                    }
                    this.x.clear();
                } else {
                    LJII();
                    InterfaceC1775460wC5 interfaceC1775460wC54 = this.h;
                    if (interfaceC1775460wC54 != null && this.b != this.a) {
                        interfaceC1775460wC54.LJIILJJIL();
                    }
                }
            } else {
                LIZLLL(this.a, 0);
            }
            InterfaceC1775460wC5 interfaceC1775460wC55 = this.h;
            if (interfaceC1775460wC55 != null) {
                interfaceC1775460wC55.LJIILIIL(motionEvent);
            }
        }
        return this.g.onTouchEvent(motionEvent);
    }

    public final void LIZIZ(int i, int i2, int i3, boolean z) {
        if (this.i.isEmpty()) {
            return;
        }
        Iterator<OnTabIndexChangedListener> it = this.i.iterator();
        while (it.hasNext()) {
            it.next().LIZ(i, i2, i3, z);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int width;
        int width2;
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        int childCount = this.f.getChildCount();
        ((ArrayList) this.d).clear();
        int width3 = i;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = this.f.getChildAt(i6);
            if (childAt != null) {
                if (i6 == 0) {
                    if (this.v.booleanValue()) {
                        width2 = (this.f.getWidth() / 2) - (childAt.getWidth() / 2);
                        i5 = this.u;
                    } else {
                        width2 = (width3 + ((i3 - i) / 2)) - (childAt.getWidth() / 2);
                        i5 = this.u;
                    }
                    width3 = width2 - i5;
                }
                if (childAt instanceof C0BCK) {
                    C0BCK c0bck = (C0BCK) childAt;
                    int paddingLeft = c0bck.getTextView().getPaddingLeft() + (((c0bck.getTextView().getWidth() - c0bck.getTextView().getPaddingLeft()) - c0bck.getTextView().getPaddingRight()) / 2);
                    if (c0bck.getCoverView() != null && c0bck.getCoverView().getVisibility() != 8 && paddingLeft < (width = c0bck.getCoverView().getWidth() / 2)) {
                        paddingLeft = width;
                    }
                    ((ArrayList) this.d).add(Integer.valueOf(paddingLeft + width3));
                } else if (childAt instanceof TextView) {
                    ((ArrayList) this.d).add(Integer.valueOf((childAt.getWidth() / 2) + width3));
                }
                childAt.layout(width3, childAt.getTop(), childAt.getWidth() + width3, childAt.getBottom());
                width3 += childAt.getWidth();
            }
        }
        InterfaceC1771890w6K monitorService = C1795780wir.LIZ().getMonitorService();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("the xPivots size is ");
        sb.append(childCount);
        sb.append(" mCurIndex:");
        sb.append(this.a);
        monitorService.i("TabHost", StringBuilderCache.release(sb));
        int iClamp = MathUtils.clamp(this.a, 0, childCount - 1);
        try {
            if (((ArrayList) this.d).size() > 0) {
                this.f.scrollTo(((Integer) ((ArrayList) this.d).get(iClamp)).intValue() - ((Integer) ((ArrayList) this.d).get(0)).intValue(), 0);
            }
            if (this.a > iClamp) {
                InterfaceC1771890w6K monitorService2 = C1795780wir.LIZ().getMonitorService();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("mCurIndex is dangerous， modify it !!! safeIndex: ");
                sb2.append(iClamp);
                sb2.append(" mCurIndex:");
                sb2.append(this.a);
                monitorService2.i("TabHost", StringBuilderCache.release(sb2));
                setIndexValueActual(iClamp);
            }
        } catch (IndexOutOfBoundsException e) {
            CatcherTrace.reportThrowable(e, "c.b.all1.t.now.cam1.ui.tab24", "dis2lay", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
            StringBuilder sb3 = new StringBuilder();
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt2 = this.f.getChildAt(i7);
                sb3.append("index ");
                sb3.append(i7);
                sb3.append(' ');
                sb3.append(childAt2.getClass());
                sb3.append(' ');
                sb3.append(childAt2.getTag());
                sb3.append('\n');
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("Inconsistency detected. children are ");
            sb4.append((Object) sb3);
            throw new IllegalStateException(StringBuilderCache.release(sb4), e);
        }
    }
}
