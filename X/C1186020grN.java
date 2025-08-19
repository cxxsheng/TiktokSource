package X;

import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.0grN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1186020grN implements ViewPager.OnPageChangeListener {
    public final /* synthetic */ C1186010grM a;

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
    }

    public C1186020grN(C1186010grM c1186010grM) {
        this.a = c1186010grM;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        TimonTransmit.android_view_View_post(this.a, new Runnable() { // from class: X.0grO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1186010grM c1186010grM = this.a.a;
                if (!c1186010grM.isLayoutRequested()) {
                    int childCount = c1186010grM.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(c1186010grM, i2).isLayoutRequested()) {
                            c1186010grM.requestLayout();
                            return;
                        }
                    }
                }
            }
        });
    }
}
