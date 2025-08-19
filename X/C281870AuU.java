package X;

import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.search.common.viewpager.customview.ECLazyRtlViewPager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.0AuU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C281870AuU implements ViewPager.OnPageChangeListener {
    public final /* synthetic */ ECLazyRtlViewPager a;

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
    }

    public C281870AuU(ECLazyRtlViewPager eCLazyRtlViewPager) {
        this.a = eCLazyRtlViewPager;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        TimonTransmit.android_view_View_post(this.a, new Runnable() { // from class: X.0AuV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ECLazyRtlViewPager eCLazyRtlViewPager = this.a.a;
                if (!eCLazyRtlViewPager.isLayoutRequested()) {
                    int childCount = eCLazyRtlViewPager.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(eCLazyRtlViewPager, i2).isLayoutRequested()) {
                            eCLazyRtlViewPager.requestLayout();
                            return;
                        }
                    }
                }
            }
        });
    }
}
