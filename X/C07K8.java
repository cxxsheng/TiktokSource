package X;

import android.database.DataSetObserver;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;

/* renamed from: X.07K8, reason: invalid class name */
/* loaded from: classes34.dex */
public class C07K8 extends DataSetObserver {
    public final PagerAdapter LIZ;
    public final C07K7 LIZIZ;
    public final /* synthetic */ C07K7 LIZJ;

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        ViewPager viewPager = this.LIZJ.b;
        if (viewPager != null) {
            viewPager.requestLayout();
        }
        this.LIZIZ.setUpViews(this.LIZ);
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        ViewPager viewPager = this.LIZJ.b;
        if (viewPager != null) {
            viewPager.requestLayout();
        }
        this.LIZIZ.setUpViews(this.LIZ);
    }

    public C07K8(C07K7 c07k7, C07K7 c07k72, PagerAdapter pagerAdapter) {
        this.LIZJ = c07k7;
        this.LIZ = pagerAdapter;
        this.LIZIZ = c07k72;
    }
}
