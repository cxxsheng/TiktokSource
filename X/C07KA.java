package X;

import android.database.DataSetObserver;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import dmt.viewpager.DmtRtlViewPager;

/* renamed from: X.07KA, reason: invalid class name */
/* loaded from: classes34.dex */
public class C07KA extends DataSetObserver {
    public final PagerAdapter LIZ;
    public final C07K9 LIZIZ;
    public final /* synthetic */ C07K9 LIZJ;

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        ViewPager viewPager = this.LIZJ.b;
        if (viewPager != null) {
            viewPager.requestLayout();
        }
        DmtRtlViewPager dmtRtlViewPager = this.LIZJ.c;
        if (dmtRtlViewPager != null) {
            dmtRtlViewPager.requestLayout();
        }
        this.LIZIZ.setUpViews(this.LIZ);
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        ViewPager viewPager = this.LIZJ.b;
        if (viewPager != null) {
            viewPager.requestLayout();
        }
        DmtRtlViewPager dmtRtlViewPager = this.LIZJ.c;
        if (dmtRtlViewPager != null) {
            dmtRtlViewPager.requestLayout();
        }
        this.LIZIZ.setUpViews(this.LIZ);
    }

    public C07KA(C07K9 c07k9, C07K9 c07k92, PagerAdapter pagerAdapter) {
        this.LIZJ = c07k9;
        this.LIZ = pagerAdapter;
        this.LIZIZ = c07k92;
    }
}
