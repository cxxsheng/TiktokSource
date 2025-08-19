package X;

import Y.ASListenerS3S0100000_7;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ct6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public class C331970Ct6 extends NestedScrollView {
    public static final /* synthetic */ int g = 0;
    public final AnonymousClass0451 a;
    public RecyclerView b;
    public RecyclerView c;
    public boolean d;
    public Pair<? extends Object, Integer> e;
    public final ASListenerS3S0100000_7 f;

    public final RecyclerView getRvBottom() {
        return this.c;
    }

    public final RecyclerView getRvTop() {
        return this.b;
    }

    public final void setRvBottom(RecyclerView recyclerView) {
        this.c = recyclerView;
    }

    public final void setRvTop(RecyclerView recyclerView) {
        this.b = recyclerView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C331970Ct6(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = new ASListenerS3S0100000_7(this, 15);
        AnonymousClass0451 anonymousClass0451 = new AnonymousClass0451(context);
        this.a = anonymousClass0451;
        addView(anonymousClass0451, -1, -2);
    }

    public static void LJ(RecyclerView recyclerView) {
        RecyclerView.Adapter adapter;
        if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
            recyclerView.scrollToPosition(Integer.valueOf(adapter.getItemCount() - 1).intValue());
        }
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        RecyclerView recyclerView;
        boolean zCanScrollVertically = super.canScrollVertically(i);
        if (i < 0 && !zCanScrollVertically && this.d) {
            RecyclerView recyclerView2 = this.c;
            if ((recyclerView2 != null && recyclerView2.canScrollVertically(i)) || ((recyclerView = this.b) != null && recyclerView.canScrollVertically(i))) {
                return true;
            }
            return zCanScrollVertically;
        }
        return zCanScrollVertically;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (Boolean.FALSE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZIZ(false, ev, this);
                    return false;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.wid.BasePdpNestedScrollView", "com_bytedance_android_shopping_anchorv4_widgets_BasePdpNestedScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return false;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.wid.BasePdpNestedScrollView", "com_bytedance_android_shopping_anchorv4_widgets_BasePdpNestedScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.core.widget.NestedScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.a.a = Integer.valueOf((View.MeasureSpec.getSize(i2) - getPaddingTop()) - getPaddingBottom());
        super.onMeasure(i, i2);
    }

    @Override // androidx.core.widget.NestedScrollView, androidx.core.view.NestedScrollingParent2
    public final void onNestedScrollAccepted(View child, View target, int i, int i2) {
        Object first;
        Pair<? extends Object, Integer> pair;
        Object first2;
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        if (i2 == 0) {
            Pair<? extends Object, Integer> pair2 = this.e;
            if (pair2 != null) {
                first = pair2.getFirst();
            } else {
                first = null;
            }
            if (!Intrinsics.areEqual(first, target) && (pair = this.e) != null && pair.getSecond().intValue() == 2) {
                Pair<? extends Object, Integer> pair3 = this.e;
                if (pair3 != null) {
                    first2 = pair3.getFirst();
                } else {
                    first2 = null;
                }
                if ((first2 instanceof RecyclerView) && (recyclerView = (RecyclerView) first2) != null) {
                    recyclerView.stopScroll();
                }
                this.e = null;
            }
        }
        super.onNestedScrollAccepted(child, target, i, i2);
    }

    @Override // androidx.core.widget.NestedScrollView, androidx.core.view.NestedScrollingParent2
    public final void onNestedPreScroll(View target, int i, int i2, int[] consumed, int i3) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        Pair<? extends Object, Integer> pair = this.e;
        Object first = null;
        if (pair != null) {
            first = pair.getFirst();
        }
        if (!Intrinsics.areEqual(first, target)) {
            consumed[1] = i2;
            if ((target instanceof RecyclerView) && (recyclerView = (RecyclerView) target) != null) {
                recyclerView.stopScroll();
                return;
            }
            return;
        }
        this.d = true;
        super.onNestedPreScroll(target, i, i2, consumed, i3);
        this.d = false;
        int i4 = i2 - consumed[1];
        if (i4 < 0) {
            if (Intrinsics.areEqual(target, this.b) && canScrollVertically(-1)) {
                int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
                scrollBy(0, i4);
                consumed[1] = consumed[1] + (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) - iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(target, this.c) || !canScrollVertically(1)) {
            return;
        }
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
        scrollBy(0, i4);
        consumed[1] = consumed[1] + (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) - iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY2);
    }

    @Override // androidx.core.widget.NestedScrollView, androidx.core.view.NestedScrollingParent3
    public final void onNestedScroll(View target, int i, int i2, int i3, int i4, int i5, int[] consumed) {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        super.onNestedScroll(target, i, i2, i3, i4, i5, consumed);
        int i6 = i4 - consumed[1];
        if (Intrinsics.areEqual(target, this.b) && i6 > 0 && (recyclerView2 = this.c) != null && recyclerView2.canScrollVertically(i6)) {
            RecyclerView recyclerView3 = this.c;
            if (recyclerView3 != null) {
                recyclerView3.scrollBy(0, i6);
            }
            consumed[1] = consumed[1] + i6;
            return;
        }
        if (!Intrinsics.areEqual(target, this.c) || i6 >= 0 || (recyclerView = this.b) == null || !recyclerView.canScrollVertically(i6)) {
            return;
        }
        RecyclerView recyclerView4 = this.b;
        if (recyclerView4 != null) {
            recyclerView4.scrollBy(0, i6);
        }
        consumed[1] = consumed[1] + i6;
    }
}
