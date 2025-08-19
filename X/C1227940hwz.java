package X;

import Y.AUListenerS5S0100001_26;
import android.R;
import android.animation.FloatEvaluator;
import android.content.Context;
import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.swipe.ISwipeBackListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0hwz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1227940hwz implements InterfaceC1228050hxA {
    public static final FloatEvaluator LJJIFFI = new FloatEvaluator();
    public final C1227930hwy LIZ;
    public View LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public int LJ;
    public float LJFF;
    public float LJI;
    public boolean LJII;
    public VelocityTracker LJIIIIZZ;
    public float LJIIIZ;
    public float LJIIJ;
    public float LJIIJJI;
    public float LJIIL;
    public float LJIILIIL;
    public boolean LJIILJJIL;
    public final DecelerateInterpolator LJIILL;
    public boolean LJIILLIIL;
    public boolean LJIIZILJ;
    public final C1228010hx6 LJIJ;
    public boolean LJIJI;
    public float LJIJJ;
    public boolean LJIJJLI;
    public boolean LJIL;
    public String LJJ;
    public Drawable LJJI;

    @Override // X.InterfaceC1228050hxA
    public final void LIZ() {
        if (((!this.LJIILJJIL || !this.LJIJI) && !this.LJIL) || this.LJIJJLI) {
            return;
        }
        if (!this.LJIILLIIL) {
            this.LIZ.getSwipeBackListener().LIZ(ISwipeBackListener.SwipeState.DRAGGING);
        }
        this.LJIILLIIL = true;
        LJ(this.LJIILIIL);
    }

    public final void LIZLLL() {
        if (this.LJIJJLI) {
            return;
        }
        float f = this.LJIILIIL;
        this.LIZ.getSwipeBackListener().LIZ(ISwipeBackListener.SwipeState.SETTLING_TO_CANCEL);
        View view = this.LIZIZ;
        Intrinsics.checkNotNull(view);
        view.animate().translationX(0.0f).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(this.LJIILL).setUpdateListener(new AUListenerS5S0100001_26(f, this, 3)).withEndAction(new Runnable() { // from class: X.0hx2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJI(0.0f);
                this.a.LIZ.getSwipeBackListener().LIZ(ISwipeBackListener.SwipeState.IDLE);
                C1227940hwz c1227940hwz = this.a;
                View view2 = c1227940hwz.LIZIZ;
                Intrinsics.checkNotNull(view2);
                ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
                if (viewPropertyAnimatorAnimate != null) {
                    viewPropertyAnimatorAnimate.cancel();
                }
                View view3 = c1227940hwz.LIZIZ;
                Intrinsics.checkNotNull(view3);
                view3.setTranslationX(0.0f);
                c1227940hwz.LJIILLIIL = false;
            }
        }).start();
    }

    public final void LJFF(boolean z) {
        if (this.LIZ.getParent() != null) {
            this.LIZ.getParent().requestDisallowInterceptTouchEvent(z);
        }
    }

    public final void LJI(float f) {
        Object parent;
        View view;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        View view2 = this.LIZIZ;
        Intrinsics.checkNotNull(view2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.content);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            parent = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getParent();
        } else {
            parent = null;
        }
        if (parent instanceof View) {
            view = (View) parent;
        } else {
            view = null;
        }
        if (f > 0.0f) {
            View view3 = this.LIZIZ;
            Intrinsics.checkNotNull(view3);
            if ((view3 instanceof ViewGroup) && (viewGroup2 = (ViewGroup) view3) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup2, 0)) != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getBackground() != null) {
                this.LJJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getBackground();
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setBackground(new ColorDrawable(0));
            }
            if (view != null) {
                view.setOutlineProvider(new ViewOutlineProvider() { // from class: X.045u
                    @Override // android.view.ViewOutlineProvider
                    public final void getOutline(View view4, Outline outline) {
                        Intrinsics.checkNotNullParameter(view4, "view");
                        Intrinsics.checkNotNullParameter(outline, "outline");
                        outline.setRoundRect(new Rect(0, 0, view4.getWidth(), view4.getHeight()), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    }
                });
                view.setClipToOutline(true);
                return;
            }
            return;
        }
        if (view != null) {
            view.setClipToOutline(false);
        }
        if (this.LJJI == null) {
            return;
        }
        View view4 = this.LIZIZ;
        Intrinsics.checkNotNull(view4);
        if (!(view4 instanceof ViewGroup) || (viewGroup = (ViewGroup) view4) == null) {
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.setBackground(this.LJJI);
        }
        this.LJJI = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(final float r13) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1227940hwz.LJ(float):void");
    }

    @Override // X.InterfaceC1228050hxA
    public final void LIZIZ(String str, boolean z) {
        if (this.LJIL) {
            C1227930hwy c1227930hwy = this.LIZ;
            c1227930hwy.j.LIZ(ISwipeBackListener.SwipeState.FINISHED);
            FragmentActivity fragmentActivity = c1227930hwy.c;
            if (fragmentActivity != null) {
                fragmentActivity.overridePendingTransition(0, com.ss.android.ugc.aweme.R.anim.__res_0x7f01047c);
            }
        }
    }

    public C1227940hwz(Context context, C1227930hwy layout) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layout, "layout");
        this.LIZ = layout;
        this.LJII = true;
        this.LJIJ = new C1228010hx6();
        this.LJIJJ = 0.25f;
        this.LJJ = "";
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.LIZJ = viewConfiguration.getScaledTouchSlop();
        this.LIZLLL = viewConfiguration.getScaledMinimumFlingVelocity();
        this.LJIILL = new DecelerateInterpolator(1.0f);
    }

    public final boolean LIZJ(View view, boolean z, float f, float f2, float f3) {
        if (view instanceof ViewGroup) {
            int scrollX = view.getScrollX();
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view);
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; -1 < childCount; childCount--) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, childCount);
                float f4 = f2 + scrollX;
                if (f4 >= viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft() && f4 < viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getRight()) {
                    float f5 = f3 + iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
                    if (f5 >= viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop() && f5 < viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getBottom()) {
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                        if (LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, true, f, f4 - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft(), f5 - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop())) {
                            return true;
                        }
                    }
                }
            }
        }
        if (z && view.canScrollHorizontally((int) (-f))) {
            return true;
        }
        return false;
    }
}
