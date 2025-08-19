package X;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.ShootTogetherHelper;
import com.ss.android.ugc.aweme.im.sdk.view.autoscrollviewpager.IMHorizontalViewPagerScroller;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import kotlin.jvm.internal.ALambdaS559S0200000_34;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vcn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1753580vcn implements ViewPager.OnPageChangeListener {
    public boolean a;
    public ViewPager b;
    public final IMHorizontalViewPagerScroller c;
    public ViewPager.OnPageChangeListener d;
    public PthreadTimer e;
    public DuxImageView f;
    public boolean g;
    public int h;
    public final long i;

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
    }

    public final void LIZ() {
        C1753540vcj c1753540vcj;
        ViewGroup viewGroup;
        ViewPager viewPager = this.b;
        if (viewPager != null) {
            ViewParent parent = viewPager.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.f);
                this.g = false;
            }
            PagerAdapter adapter = viewPager.getAdapter();
            if ((adapter instanceof C1753540vcj) && (c1753540vcj = (C1753540vcj) adapter) != null) {
                c1753540vcj.c = true;
            }
        }
    }

    public final void LIZIZ() {
        C1753540vcj c1753540vcj;
        LIZ();
        final ViewPager viewPager = this.b;
        if (viewPager != null) {
            this.e.cancel();
            PagerAdapter adapter = viewPager.getAdapter();
            if ((adapter instanceof C1753540vcj) && (c1753540vcj = (C1753540vcj) adapter) != null && c1753540vcj.LJJ() >= 2) {
                PthreadTimer pthreadTimer = new PthreadTimer("AutoScrollViewPagerManager");
                this.e = pthreadTimer;
                TransmitTimerTask transmitTimerTask = new TransmitTimerTask() { // from class: com.ss.android.ugc.aweme.im.sdk.view.autoscrollviewpager.AutoScrollViewPagerManager$startScroll$1$1
                    public CallbackRunnable _d_p;

                    @Override // java.util.TimerTask, java.lang.Runnable
                    public final void run() {
                        try {
                            StackCarrier.replay(this);
                            NoticeSessionUtilsKt.runOnMain(this, new ALambdaS559S0200000_34(this.b, viewPager, 89));
                        } finally {
                            StackCarrier.restore(this);
                        }
                    }
                };
                long j = this.i;
                pthreadTimer.schedule(transmitTimerTask, j, j);
            }
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        if (i == 1) {
            LIZJ(this, false, 1);
            this.c.LIZJ = false;
        }
    }

    public C1753580vcn(Context context) {
        long jLongValue;
        Long lLJIIL;
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = true;
        this.c = new IMHorizontalViewPagerScroller(context);
        this.e = new PthreadTimer("AutoScrollViewPagerManager");
        ShootTogetherHelper shootTogetherHelper = ShootTogetherHelper.LIZ;
        C0MGZ c0mgzLJFF = ShootTogetherHelper.LJFF();
        if (c0mgzLJFF != null && (lLJIIL = c0mgzLJFF.LJIIL()) != null) {
            jLongValue = lLJIIL.longValue();
        } else {
            jLongValue = 1500;
        }
        this.i = jLongValue;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        int iLJJ;
        C1753540vcj c1753540vcj;
        ViewPager viewPager = this.b;
        PagerAdapter adapter = null;
        if (viewPager != null) {
            adapter = viewPager.getAdapter();
        }
        if ((adapter instanceof C1753540vcj) && (c1753540vcj = (C1753540vcj) adapter) != null) {
            iLJJ = c1753540vcj.LJJ();
        } else {
            iLJJ = 1;
        }
        this.h = i % iLJJ;
        ViewPager.OnPageChangeListener onPageChangeListener = this.d;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageSelected(i);
        }
    }

    public static void LIZJ(C1753580vcn c1753580vcn, boolean z, int i) {
        boolean z2;
        PagerAdapter adapter;
        C1753540vcj c1753540vcj;
        ViewGroup viewGroup;
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        c1753580vcn.e.cancel();
        c1753580vcn.e.purge();
        ViewPager viewPager = c1753580vcn.b;
        if (viewPager != null) {
            adapter = viewPager.getAdapter();
        } else {
            adapter = null;
        }
        if ((adapter instanceof C1753540vcj) && (c1753540vcj = (C1753540vcj) adapter) != null && c1753540vcj.LJJ() >= 2) {
            if (z && !c1753580vcn.g) {
                ViewPager viewPager2 = c1753580vcn.b;
                if (viewPager2 != null) {
                    ViewParent parent = viewPager2.getParent();
                    if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                        Context context = viewPager2.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        DuxImageView duxImageView = new DuxImageView(context, null, 6, 0);
                        c1753580vcn.f = duxImageView;
                        duxImageView.setImageResource(R.drawable.__res_0x7f08422a);
                        DuxImageView duxImageView2 = c1753580vcn.f;
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                        layoutParams.gravity = 17;
                        viewGroup.addView(duxImageView2, layoutParams);
                        c1753580vcn.g = true;
                        return;
                    }
                    return;
                }
                return;
            }
            if (!z2) {
                return;
            }
            c1753580vcn.LIZ();
        }
    }
}
