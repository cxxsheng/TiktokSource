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
import t.TimonTransmit;

/* renamed from: X.0QYY, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QYY extends LinearLayout {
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
    public InterfaceC675470QUs l;

    /* renamed from: m, reason: collision with root package name */
    public C0QYL f2030m;
    public boolean n;
    public boolean o;
    public boolean p;
    public String q;
    public final ARunnableS352S0100000_16 r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final ASListenerS9S0100000_16 f2031t;
    public float u;
    public float v;
    public boolean w;

    @Override // android.view.View
    public Handler getHandler() {
        return super.getHandler();
    }

    public final void LJ() {
        this.h.setVisibility(8);
        this.g.setVisibility(4);
        ViewGroup.LayoutParams layoutParams = this.e.getLayoutParams();
        layoutParams.width = (int) UIUtils.dip2Px(C2268221DjV.LIZIZ(), 72.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.e, layoutParams);
        this.p = false;
        this.i = null;
    }

    public final void LJFF() {
        if (LIZLLL(this.g)) {
            return;
        }
        InterfaceC675470QUs interfaceC675470QUs = this.l;
        if (interfaceC675470QUs != null) {
            interfaceC675470QUs.LIZLLL(this.g.getText().toString());
        }
        this.g.setAlpha(0.0f);
        this.g.setVisibility(0);
        this.w = true;
        this.g.setTranslationX(UIUtils.dip2Px(C2268221DjV.LIZIZ(), 20.0f));
        this.j = this.g.animate().translationX(UIUtils.dip2Px(C2268221DjV.LIZIZ(), -16.0f)).alpha(1.0f).setDuration(150L).setStartDelay(150L).setListener(new AnimatorListenerAdapter() { // from class: X.0QYc
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                super.onAnimationCancel(animator);
                C0QYY c0qyy = this.a;
                c0qyy.w = false;
                c0qyy.j = null;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                C0QYY c0qyy = this.a;
                c0qyy.w = false;
                c0qyy.j = null;
            }
        });
    }

    public void setFastScrollListener(InterfaceC675470QUs interfaceC675470QUs) {
        this.l = interfaceC675470QUs;
    }

    public void setSectionIndexer(C0QYL c0qyl) {
        this.f2030m = c0qyl;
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

    public static boolean LIZLLL(View view) {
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

    public final void LIZ(RecyclerView recyclerView) {
        this.f = recyclerView;
        if (getParent() instanceof ViewGroup) {
            setLayoutParams((ViewGroup) getParent());
        } else if (recyclerView.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) recyclerView.getParent();
            viewGroup.addView(this);
            setLayoutParams(viewGroup);
        }
        recyclerView.addOnScrollListener(this.f2031t);
        TimonTransmit.android_view_View_post(this, new ARunnableS352S0100000_16(this, 8));
    }

    public final int LIZIZ(RecyclerView.LayoutManager layoutManager) {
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

    public final float LIZJ(RecyclerView recyclerView) {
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
        float fMin = Math.min(Math.max(0, (int) (f - (measuredHeight / 2))), this.c - measuredHeight);
        this.e.setY(fMin);
        this.g.setY(fMin);
    }

    public C0QYY(Context context) {
        super(context, null, 0);
        this.q = "";
        this.r = new ARunnableS352S0100000_16(this, 7);
        this.s = false;
        this.f2031t = new ASListenerS9S0100000_16(this, 1);
        this.u = 0.0f;
        this.v = 0.0f;
        this.w = false;
        LinearLayout.inflate(context, R.layout.__res_0x7f0d10f1, this);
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
            C0QYL c0qyl = this.f2030m;
            if (c0qyl != null) {
                String string = c0qyl.LJIIL(LIZIZ(this.f.getLayoutManager())).toString();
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
    /* JADX WARN: Removed duplicated region for block: B:58:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01b8  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r15) {
        /*
            Method dump skipped, instructions count: 448
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0QYY.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.c = i2 - ((int) UIUtils.dip2Px(getContext(), 28.0f));
    }
}
