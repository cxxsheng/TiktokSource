package X;

import Y.ARunnableS352S0100000_16;
import Y.ASListenerS9S0100000_16;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;

/* renamed from: X.0QZD, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QZD extends LinearLayout {
    public float a;
    public int b;
    public int c;
    public int d;
    public View e;
    public RecyclerView f;
    public DmtTextView g;
    public View h;
    public ViewPropertyAnimator i;
    public ViewPropertyAnimator j;
    public ValueAnimator k;
    public C0QZK l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f2032m;
    public int n;
    public boolean o;
    public boolean p;
    public String q;
    public final ARunnableS352S0100000_16 r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final ASListenerS9S0100000_16 f2033t;
    public float u;
    public float v;
    public boolean w;

    public void setFastScrollListener(C0QZC c0qzc) {
    }

    @Override // android.view.View
    public Handler getHandler() {
        return super.getHandler();
    }

    public final void LIZLLL() {
        this.h.setVisibility(8);
        this.g.setVisibility(4);
        ViewGroup.LayoutParams layoutParams = this.e.getLayoutParams();
        layoutParams.width = (int) UIUtils.dip2Px(getContext(), 72.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.e, layoutParams);
        this.p = false;
        this.i = null;
    }

    public final void LJ() {
        if (LIZJ(this.g)) {
            return;
        }
        this.g.setAlpha(0.0f);
        this.g.setVisibility(0);
        this.w = true;
        this.g.setTranslationX(UIUtils.dip2Px(getContext(), 20.0f));
        ViewPropertyAnimator listener = this.g.animate().translationX(UIUtils.dip2Px(getContext(), -16.0f)).alpha(1.0f).setDuration(150L).setStartDelay(150L).setListener(new AnimatorListenerAdapter() { // from class: X.0QZH
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                super.onAnimationCancel(animator);
                C0QZD c0qzd = this.a;
                c0qzd.w = false;
                c0qzd.j = null;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                C0QZD c0qzd = this.a;
                c0qzd.w = false;
                c0qzd.j = null;
            }
        });
        this.j = listener;
        listener.start();
    }

    public void setSectionIndexer(C0QZK c0qzk) {
        this.l = c0qzk;
    }

    private void setHandleSelected(boolean z) {
        this.e.setSelected(z);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        int i;
        super.setEnabled(z);
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        setVisibility(i);
    }

    public static boolean LIZJ(View view) {
        if (view != null && view.getVisibility() == 0 && view.getAlpha() != 0.0f) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        layoutParams.width = -1;
        if (Looper.getMainLooper() != Looper.myLooper()) {
            synchronized (C818160VwR.g) {
                super.setLayoutParams(layoutParams);
            }
            return;
        }
        super.setLayoutParams(layoutParams);
    }

    public final int LIZ(RecyclerView.LayoutManager layoutManager) {
        int iFindFirstVisibleItemPosition;
        if (layoutManager instanceof LinearLayoutManager) {
            iFindFirstVisibleItemPosition = ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition();
        } else if (layoutManager instanceof StaggeredGridLayoutManager) {
            iFindFirstVisibleItemPosition = ((StaggeredGridLayoutManager) layoutManager).findFirstVisibleItemPositions(null)[0];
        } else {
            iFindFirstVisibleItemPosition = 0;
        }
        if (this.f.getAdapter() != null) {
            int itemCount = this.f.getAdapter().getItemCount();
            int i = iFindFirstVisibleItemPosition + 2;
            if (i < itemCount) {
                return i;
            }
            int i2 = iFindFirstVisibleItemPosition + 1;
            if (i2 < itemCount) {
                return i2;
            }
        }
        return iFindFirstVisibleItemPosition;
    }

    public final float LIZIZ(RecyclerView recyclerView) {
        if (recyclerView == null) {
            return 0.0f;
        }
        this.b = this.e.getMeasuredHeight();
        int iComputeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
        int iComputeVerticalScrollRange = recyclerView.computeVerticalScrollRange();
        int i = this.c;
        int i2 = this.b;
        float f = (iComputeVerticalScrollRange - i) + i2;
        float f2 = iComputeVerticalScrollOffset;
        if (f <= 0.0f) {
            f = 1.0f;
        }
        return ((i - i2) * (f2 / f)) + (i2 / 2.0f);
    }

    public void setViewPositions(float f) {
        int measuredHeight = this.e.getMeasuredHeight();
        this.b = measuredHeight;
        int iMin = Math.min(Math.max(0, (int) (f - (measuredHeight / 2))), this.c - measuredHeight);
        if (iMin > 1200) {
            iMin -= this.n;
        }
        float f2 = iMin;
        this.e.setY(f2);
        this.g.setY(f2);
    }

    public C0QZD(Context context) {
        super(context, null, 0);
        this.q = "";
        this.r = new ARunnableS352S0100000_16(this, 10);
        this.s = false;
        this.f2033t = new ASListenerS9S0100000_16(this, 3);
        this.u = 0.0f;
        this.v = 0.0f;
        this.w = false;
        LinearLayout.inflate(context, R.layout.__res_0x7f0d10f0, this);
        setClipChildren(false);
        setOrientation(0);
        this.g = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ibn);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ibo);
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ibp);
    }

    private void setRecyclerViewPosition(float f) {
        RecyclerView recyclerView = this.f;
        if (recyclerView != null && recyclerView.getAdapter() != null && this.f.getLayoutManager() != null) {
            int itemCount = this.f.getAdapter().getItemCount();
            float f2 = 0.0f;
            if (this.e.getY() != 0.0f) {
                float y = this.e.getY() + this.b;
                int i = this.c;
                if (y >= i - 5) {
                    f2 = 1.0f;
                } else {
                    f2 = f / i;
                }
            }
            this.f.getLayoutManager().scrollToPosition(Math.min(Math.max(0, Math.round(f2 * itemCount)), itemCount - 1));
            C0QZK c0qzk = this.l;
            if (c0qzk != null) {
                String string = c0qzk.LJIIL(LIZ(this.f.getLayoutManager())).toString();
                if (!this.q.equals(string)) {
                    this.q = string;
                    this.g.setText(string);
                }
            }
        }
    }

    public void setLayoutParams(ViewGroup viewGroup) {
        int id;
        RecyclerView recyclerView = this.f;
        if (recyclerView != null) {
            id = recyclerView.getId();
        } else {
            id = -1;
        }
        int iDip2Px = (int) UIUtils.dip2Px(viewGroup.getContext(), 28.0f);
        if (id != -1) {
            if (viewGroup instanceof FrameLayout) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
                layoutParams.height = -1;
                layoutParams.gravity = 8388613;
                layoutParams.setMargins(0, iDip2Px, 0, 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.g.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                this.e.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                this.b = this.e.getMeasuredHeight();
                return;
            }
            throw new IllegalArgumentException("Parent ViewGroup must be a ConstraintLayout, CoordinatorLayout, FrameLayout, or RelativeLayout");
        }
        throw new IllegalArgumentException("RecyclerView must have a view ID");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x019d  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r15) {
        /*
            Method dump skipped, instructions count: 421
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0QZD.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.c = i2 - ((int) UIUtils.dip2Px(getContext(), 28.0f));
    }
}
