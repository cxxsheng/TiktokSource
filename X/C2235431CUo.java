package X;

import android.animation.ArgbEvaluator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.HorizontalScrollView;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import java.lang.ref.WeakReference;

/* renamed from: X.1CUo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2235431CUo implements ViewPager.OnPageChangeListener {
    public final WeakReference<DmtTabLayout> a;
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

    public C2235431CUo(DmtTabLayout dmtTabLayout) {
        new DecelerateInterpolator(1.6f);
        this.a = new WeakReference<>(dmtTabLayout);
        this.e = dmtTabLayout.getTabTextColors().getColorForState(HorizontalScrollView.SELECTED_STATE_SET, 0);
        this.d = dmtTabLayout.getTabTextColors().getDefaultColor();
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        boolean z;
        DmtTabLayout dmtTabLayout = this.a.get();
        if (dmtTabLayout != null && dmtTabLayout.getSelectedTabPosition() != i && i < dmtTabLayout.getTabCount()) {
            int i2 = this.c;
            if (i2 == 0 || (i2 == 2 && this.b == 0)) {
                z = true;
            } else {
                z = false;
            }
            dmtTabLayout.LJIIZILJ(dmtTabLayout.getTabAt(i), z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x010e A[PHI: r1
      0x010e: PHI (r1v1 boolean) = (r1v0 boolean), (r1v16 boolean) binds: [B:35:0x010a, B:10:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPageScrolled(int r13, float r14, int r15) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2235431CUo.onPageScrolled(int, float, int):void");
    }
}
