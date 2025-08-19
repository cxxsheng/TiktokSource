package X;

import androidx.viewpager.widget.ViewPager;
import com.ss.android.ugc.aweme.commerce.sdk.gallery.view.indicator.NumberIndicator;
import java.util.Locale;

/* renamed from: X.0BO0, reason: invalid class name */
/* loaded from: classes52.dex */
public class C0BO0 implements ViewPager.OnPageChangeListener {
    public final /* synthetic */ NumberIndicator a;

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
    }

    public C0BO0(NumberIndicator numberIndicator) {
        this.a = numberIndicator;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        if (this.a.a.getAdapter() != null) {
            NumberIndicator numberIndicator = this.a;
            if (numberIndicator.b > 0) {
                numberIndicator.setText(String.format(Locale.getDefault(), "%s/%s", Integer.valueOf((i % this.a.b) + 1), Integer.valueOf(this.a.b)));
            }
        }
    }
}
