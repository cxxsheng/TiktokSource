package X;

import android.content.Context;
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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wzf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C845640Wzf extends NestedScrollView {
    public final LinearLayout a;
    public boolean b;
    public final C845660Wzh c;
    public ArrayList<C845650Wzg> d;
    public boolean e;
    public Function3<? super Integer, ? super Integer, ? super Integer, Unit> f;
    public List<NestedScrollView.OnScrollChangeListener> g;

    public static /* synthetic */ void get_stickyViews$annotations() {
    }

    public final LinearLayout getInnerLinearLayout() {
        return this.a;
    }

    public final Function3<Integer, Integer, Integer, Unit> getListener() {
        return this.f;
    }

    public final List<NestedScrollView.OnScrollChangeListener> getScrollListener() {
        return this.g;
    }

    public final ArrayList<C845650Wzg> get_stickyViews() {
        return this.d;
    }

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

    public final ArrayList<C845650Wzg> getStickyViews() {
        ArrayList<C845650Wzg> arrayList = this.d;
        if (arrayList != null) {
            Intrinsics.checkNotNull(arrayList);
            return arrayList;
        }
        this.d = new ArrayList<>(2);
        if (getChildCount() > 0) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "getChildAt(...)");
            LJII(0, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
        }
        ArrayList<C845650Wzg> arrayList2 = this.d;
        Intrinsics.checkNotNull(arrayList2);
        return arrayList2;
    }

    public final void setListener(Function3<? super Integer, ? super Integer, ? super Integer, Unit> function3) {
        this.f = function3;
    }

    public final void setResume(boolean z) {
        this.b = z;
    }

    public final void set_stickyViews(ArrayList<C845650Wzg> arrayList) {
        this.d = arrayList;
    }

    public final void setScrollListener(List<NestedScrollView.OnScrollChangeListener> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.g = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0Wzh] */
    public C845640Wzf(LinearLayout innerLinearLayout) {
        super(innerLinearLayout.getContext());
        Intrinsics.checkNotNullParameter(innerLinearLayout, "innerLinearLayout");
        this.a = innerLinearLayout;
        this.b = true;
        this.c = new ByteXGenericLifecycleObserver() { // from class: X.0Wzh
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
                this.a.setResume(false);
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void onResume() {
                this.a.setResume(true);
            }
        };
        this.g = new ArrayList();
    }

    public final int LJ(View view) {
        if (view != null && !Intrinsics.areEqual(view, this)) {
            int left = view.getLeft();
            Object parent = view.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
            return left + LJ((View) parent);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ui.sti14", "com_ss_android_ugc_aweme_ui_StickyNestedScrollLayout$MyScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        int action = ev.getAction();
        boolean zDispatchTouchEvent = false;
        if (action != 0) {
            if (action == 1 || action == 3) {
                this.e = false;
            }
        } else {
            this.e = true;
        }
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        if (Intrinsics.areEqual(C092D.LIZIZ((FragmentActivity) context).b.getValue(), Boolean.TRUE)) {
            return false;
        }
        try {
            zDispatchTouchEvent = super.dispatchTouchEvent(ev);
            return zDispatchTouchEvent;
        } catch (ArrayIndexOutOfBoundsException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ui.sti14", "dis2toe", "java/lang/ArrayIndexOutOfBoundsException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return zDispatchTouchEvent;
        } catch (IllegalArgumentException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ui.sti14", "dis2toe", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return zDispatchTouchEvent;
        }
    }

    public final int LJFF(int i) {
        if (i < 0 || i >= getStickyViews().size()) {
            return 0;
        }
        C845650Wzg c845650Wzg = getStickyViews().get(i);
        Intrinsics.checkNotNullExpressionValue(c845650Wzg, "get(...)");
        C845650Wzg c845650Wzg2 = c845650Wzg;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(c845650Wzg2.LIZLLL, c845650Wzg2.LIZIZ);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "getChildAt(...)");
        int iLJI = LJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            iLJI -= ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
        }
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = ((iLJI - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this)) + getPaddingTop()) - this.a.getHeight();
        View view = c845650Wzg2.LIZ;
        int childCount = this.a.getChildCount();
        int i2 = 0;
        while (true) {
            if (i2 >= childCount) {
                break;
            }
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.a, i2) == view) {
                if (i2 >= 0) {
                    ViewGroup.LayoutParams layoutParams2 = c845650Wzg2.LIZ.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) layoutParams2;
                    iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY += c845650Wzg2.LIZ.getHeight() + layoutParams3.topMargin + layoutParams3.bottomMargin;
                }
            } else {
                i2++;
            }
        }
        return Math.max(iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY, 0);
    }

    public final void LJII(int i, View view) {
        if (!Intrinsics.areEqual("sticky", view.getTag()) && !Intrinsics.areEqual("sticky", view.getTag(R.id.zzi))) {
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i2);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "getChildAt(...)");
                    LJII(i2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                }
                return;
            }
            return;
        }
        C845650Wzg c845650Wzg = new C845650Wzg(view, i);
        if (!getStickyViews().contains(c845650Wzg)) {
            getStickyViews().add(c845650Wzg);
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        LinearLayout.LayoutParams layoutParams;
        super.onScrollChanged(i, i2, i3, i4);
        if (this.b) {
            Iterator<C845650Wzg> it = getStickyViews().iterator();
            int i5 = 0;
            while (it.hasNext()) {
                int i6 = i5 + 1;
                C845650Wzg next = it.next();
                int iLJFF = LJFF(i5);
                View view = next.LIZ;
                int childCount = this.a.getChildCount();
                int i7 = 0;
                while (true) {
                    if (i7 < childCount) {
                        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.a, i7) == view) {
                            break;
                        } else {
                            i7++;
                        }
                    } else {
                        i7 = -1;
                        break;
                    }
                }
                if (iLJFF > 1) {
                    if (i7 >= 0) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(next.LIZLLL, next.LJ);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.a, next.LIZ);
                        next.LIZJ.height = next.LIZ.getHeight();
                        next.LIZLLL.addView(next.LIZ, next.LIZIZ, next.LIZJ);
                    }
                } else if (i7 < 0) {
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
                    layoutParams.leftMargin += LJ(next.LIZLLL);
                    this.a.addView(next.LIZ, layoutParams);
                }
                Function3<? super Integer, ? super Integer, ? super Integer, Unit> function3 = this.f;
                if (function3 != null) {
                    function3.invoke(Integer.valueOf(i5), Integer.valueOf(iLJFF), Integer.valueOf(i7));
                }
                i5 = i6;
            }
        }
        Iterator<T> it2 = this.g.iterator();
        while (it2.hasNext()) {
            ((NestedScrollView.OnScrollChangeListener) it2.next()).onScrollChange(this, i, i2, i3, i4);
        }
    }

    @Override // androidx.core.widget.NestedScrollView, androidx.core.view.NestedScrollingParent2
    public final void onNestedPreScroll(View target, int i, int i2, int[] consumed, int i3) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        if (i2 > 0 && canScrollVertically(1)) {
            int iLJFF = LJFF(getStickyViews().size() - 1);
            if (iLJFF > 0) {
                i2 = Math.min(i2, iLJFF);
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
