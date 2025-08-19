package X;

import android.animation.ArgbEvaluator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.HorizontalScrollView;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.dux.tabs.DuxTabLayout;
import java.lang.ref.WeakReference;

/* renamed from: X.1CUL, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1CUL implements ViewPager.OnPageChangeListener {
    public final WeakReference<DuxTabLayout> a;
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

    public C1CUL(DuxTabLayout duxTabLayout) {
        new DecelerateInterpolator(1.6f);
        this.a = new WeakReference<>(duxTabLayout);
        this.e = duxTabLayout.getTabTextColors().getColorForState(HorizontalScrollView.SELECTED_STATE_SET, 0);
        this.d = duxTabLayout.getTabTextColors().getDefaultColor();
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        boolean z;
        DuxTabLayout duxTabLayout = this.a.get();
        if (duxTabLayout != null && duxTabLayout.getSelectedTabPosition() != i && i < duxTabLayout.getTabCount()) {
            int i2 = this.c;
            if (i2 == 0 || (i2 == 2 && this.b == 0)) {
                z = true;
            } else {
                z = false;
            }
            duxTabLayout.LJIILJJIL(duxTabLayout.LJIIJ(i), z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0118 A[PHI: r1
      0x0118: PHI (r1v1 boolean) = (r1v0 boolean), (r1v16 boolean) binds: [B:38:0x0114, B:10:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPageScrolled(int r13, float r14, int r15) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1CUL.onPageScrolled(int, float, int):void");
    }
}
