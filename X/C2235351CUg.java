package X;

import android.animation.ArgbEvaluator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.HorizontalScrollView;
import androidx.viewpager.widget.ViewPager;
import com.ss.android.ugc.aweme.shortvideo.sticker.widget.tablayout.TabLayout;
import java.lang.ref.WeakReference;

/* renamed from: X.1CUg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2235351CUg implements ViewPager.OnPageChangeListener {
    public final WeakReference<TabLayout> a;
    public int b;
    public int c;
    public final int d;
    public final int e;
    public final ArgbEvaluator f = new ArgbEvaluator();
    public final AccelerateInterpolator g = new AccelerateInterpolator();

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        this.b = this.c;
        this.c = i;
    }

    public C2235351CUg(TabLayout tabLayout) {
        new DecelerateInterpolator(1.6f);
        this.a = new WeakReference<>(tabLayout);
        this.e = tabLayout.getTabTextColors().getColorForState(HorizontalScrollView.SELECTED_STATE_SET, 0);
        this.d = tabLayout.getTabTextColors().getDefaultColor();
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i) {
        boolean z;
        TabLayout tabLayout = this.a.get();
        if (tabLayout != null && tabLayout.getSelectedTabPosition() != i && i < tabLayout.getTabCount()) {
            int i2 = this.c;
            if (i2 == 0 || (i2 == 2 && this.b == 0)) {
                z = true;
            } else {
                z = false;
            }
            tabLayout.selectTab(tabLayout.getTabAt(i), z, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x011c A[PHI: r1
      0x011c: PHI (r1v1 boolean) = (r1v0 boolean), (r1v16 boolean) binds: [B:40:0x0118, B:10:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPageScrolled(int r13, float r14, int r15) {
        /*
            Method dump skipped, instructions count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2235351CUg.onPageScrolled(int, float, int):void");
    }
}
