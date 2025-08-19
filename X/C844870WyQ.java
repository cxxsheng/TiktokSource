package X;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.app.ComponentActivity;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WyQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C844870WyQ extends NestedScrollView {
    public final LinearLayout a;
    public boolean b;
    public final C844900WyT c;
    public ArrayList<C844880WyR> d;
    public boolean e;
    public Function2<? super Integer, ? super Integer, Unit> f;
    public final List<NestedScrollView.OnScrollChangeListener> g;

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        ComponentActivity componentActivity;
        Lifecycle lifecycle;
        super.onAttachedToWindow();
        Context context = getContext();
        if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null && (lifecycle = componentActivity.getLifecycle()) != null) {
            lifecycle.addObserver(this.c);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ComponentActivity componentActivity;
        Lifecycle lifecycle;
        super.onDetachedFromWindow();
        Context context = getContext();
        if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null && (lifecycle = componentActivity.getLifecycle()) != null) {
            lifecycle.removeObserver(this.c);
        }
    }

    public final ArrayList<C844880WyR> getStickyViews() {
        ArrayList<C844880WyR> arrayList = this.d;
        if (arrayList != null) {
            Intrinsics.checkNotNull(arrayList);
            return arrayList;
        }
        this.d = new ArrayList<>(2);
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
            LJIIIIZZ(0, childAt);
        }
        ArrayList<C844880WyR> arrayList2 = this.d;
        Intrinsics.checkNotNull(arrayList2);
        return arrayList2;
    }

    public final void LJ() {
        LinearLayout.LayoutParams layoutParams;
        if (!this.b) {
            return;
        }
        Iterator<C844880WyR> it = getStickyViews().iterator();
        int i = 0;
        while (it.hasNext()) {
            int i2 = i + 1;
            C844880WyR next = it.next();
            int iLJII = LJII(i);
            View view = next.LIZ;
            int childCount = this.a.getChildCount();
            int i3 = 0;
            while (true) {
                if (i3 < childCount) {
                    if (this.a.getChildAt(i3) == view) {
                        break;
                    } else {
                        i3++;
                    }
                } else {
                    i3 = -1;
                    break;
                }
            }
            if (iLJII > 0) {
                if (i3 >= 0) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(next.LIZLLL, next.LJ);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.a, next.LIZ);
                    next.LIZJ.height = next.LIZ.getHeight();
                    next.LIZLLL.addView(next.LIZ, next.LIZIZ, next.LIZJ);
                }
            } else if (i3 < 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(next.LIZLLL, next.LIZ);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.a, next.LJ);
                next.LIZJ.height = next.LIZ.getHeight();
                next.LIZLLL.addView(next.LJ, next.LIZIZ, next.LIZJ);
                ViewGroup.LayoutParams layoutParams2 = next.LIZJ;
                if (layoutParams2 instanceof LinearLayout.LayoutParams) {
                    Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    layoutParams = new LinearLayout.LayoutParams((ViewGroup.MarginLayoutParams) layoutParams2);
                    layoutParams.gravity = ((LinearLayout.LayoutParams) layoutParams2).gravity;
                } else if (layoutParams2 instanceof FrameLayout.LayoutParams) {
                    Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    layoutParams = new LinearLayout.LayoutParams((ViewGroup.MarginLayoutParams) layoutParams2);
                    layoutParams.gravity = ((FrameLayout.LayoutParams) layoutParams2).gravity;
                } else if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                    layoutParams = new LinearLayout.LayoutParams((ViewGroup.MarginLayoutParams) layoutParams2);
                } else {
                    layoutParams = new LinearLayout.LayoutParams(layoutParams2);
                }
                layoutParams.leftMargin += LJFF(next.LIZLLL);
                this.a.addView(next.LIZ, layoutParams);
            }
            Function2<? super Integer, ? super Integer, Unit> function2 = this.f;
            if (function2 != null) {
                function2.invoke(Integer.valueOf(i), Integer.valueOf(iLJII));
            }
            i = i2;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        LJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0WyT] */
    public C844870WyQ(LinearLayout innerLinearLayout) {
        super(innerLinearLayout.getContext());
        Intrinsics.checkNotNullParameter(innerLinearLayout, "innerLinearLayout");
        this.a = innerLinearLayout;
        this.b = true;
        this.c = new ByteXGenericLifecycleObserver() { // from class: X.0WyT
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_RESUME) {
                    onResume();
                } else if (event == Lifecycle.Event.ON_PAUSE) {
                    onPause();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
            public final void onPause() {
                this.a.b = false;
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void onResume() {
                this.a.b = true;
            }
        };
        this.g = new ArrayList();
    }

    public final int LJFF(View view) {
        if (view != null && !Intrinsics.areEqual(view, this)) {
            int left = view.getLeft();
            Object parent = view.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
            return left + LJFF((View) parent);
        }
        return 0;
    }

    public final int LJI(View view) {
        if (view != null && !Intrinsics.areEqual(view, this)) {
            int top = view.getTop();
            Object parent = view.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
            return top + LJI((View) parent);
        }
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        int action = ev.getAction();
        if (action != 0) {
            if (action == 1 || action == 3) {
                this.e = false;
            }
        } else {
            this.e = true;
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.ui.v.stikcy.ClassroomStickyNestedScrollLayout$ChildScrollView", "com_bytedance_ies_ugc_aweme_classroom_ui_view_stikcy_ClassroomStickyNestedScrollLayout$ChildScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final int LJII(int i) {
        if (i < 0 || i >= getStickyViews().size()) {
            return 0;
        }
        C844880WyR c844880WyR = getStickyViews().get(i);
        Intrinsics.checkNotNullExpressionValue(c844880WyR, "get(...)");
        C844880WyR c844880WyR2 = c844880WyR;
        View childAt = c844880WyR2.LIZLLL.getChildAt(c844880WyR2.LIZIZ);
        Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
        int iLJI = LJI(childAt);
        if (childAt.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            iLJI -= ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
        }
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = ((iLJI - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this)) + getPaddingTop()) - this.a.getHeight();
        View view = c844880WyR2.LIZ;
        int childCount = this.a.getChildCount();
        int i2 = 0;
        while (true) {
            if (i2 >= childCount) {
                break;
            }
            if (this.a.getChildAt(i2) == view) {
                if (i2 >= 0) {
                    ViewGroup.LayoutParams layoutParams2 = c844880WyR2.LIZ.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) layoutParams2;
                    iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY += c844880WyR2.LIZ.getHeight() + layoutParams3.topMargin + layoutParams3.bottomMargin;
                }
            } else {
                i2++;
            }
        }
        return Math.max(iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY, 0);
    }

    public final void LJIIIIZZ(int i, View view) {
        if (!Intrinsics.areEqual("sticky", view.getTag()) && !Intrinsics.areEqual("sticky", view.getTag(R.id.dub))) {
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = viewGroup.getChildAt(i2);
                    Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                    LJIIIIZZ(i2, childAt);
                }
                return;
            }
            return;
        }
        C844880WyR c844880WyR = new C844880WyR(view, i);
        if (!getStickyViews().contains(c844880WyR)) {
            getStickyViews().add(c844880WyR);
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        LJ();
        Iterator<NestedScrollView.OnScrollChangeListener> it = this.g.iterator();
        while (it.hasNext()) {
            it.next().onScrollChange(this, i, i2, i3, i4);
        }
    }

    @Override // androidx.core.widget.NestedScrollView, androidx.core.view.NestedScrollingParent2
    public final void onNestedPreScroll(View target, int i, int i2, int[] consumed, int i3) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        if (i2 > 0 && canScrollVertically(1)) {
            int iLJII = LJII(getStickyViews().size() - 1);
            if (iLJII > 0) {
                i2 = Math.min(i2, iLJII);
            }
            consumed[1] = consumed[1] + i2;
            scrollBy(0, i2);
            return;
        }
        super.onNestedPreScroll(target, i, i2, consumed, i3);
    }

    @Override // androidx.core.widget.NestedScrollView, androidx.core.view.NestedScrollingParent3
    public final void onNestedScroll(View target, int i, int i2, int i3, int i4, int i5, int[] consumed) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        if (this.e && i5 != 0) {
            return;
        }
        super.onNestedScroll(target, i, i2, i3, i4, i5, consumed);
    }
}
