package X;

import androidx.core.view.ViewCompat;
import androidx.viewpager.widget.ViewPager;
import com.ss.android.ugc.aweme.shortvideo.sticker.widget.tablayout.TabLayout;
import com.ss.android.ugc.tools.view.style.StyleTabLayout;
import java.lang.ref.WeakReference;

/* renamed from: X.0lZr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class C1367360lZr implements ViewPager.OnPageChangeListener {
    public final WeakReference<TabLayout> a;
    public int b;
    public int c;
    public int d;
    public final boolean e;

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        this.b = this.c;
        this.c = i;
    }

    public C1367360lZr(StyleTabLayout styleTabLayout) {
        this.a = new WeakReference<>(styleTabLayout);
        this.e = ViewCompat.getLayoutDirection(styleTabLayout) == 1;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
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

    /* JADX WARN: Removed duplicated region for block: B:19:0x004c A[PHI: r8
      0x004c: PHI (r8v1 boolean) = (r8v0 boolean), (r8v3 boolean) binds: [B:17:0x0049, B:12:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPageScrolled(final int r11, float r12, int r13) {
        /*
            r10 = this;
            r4 = r10
            java.lang.ref.WeakReference<com.ss.android.ugc.aweme.shortvideo.sticker.widget.tablayout.TabLayout> r0 = r4.a
            java.lang.Object r7 = r0.get()
            com.ss.android.ugc.aweme.shortvideo.sticker.widget.tablayout.TabLayout r7 = (com.ss.android.ugc.aweme.shortvideo.sticker.widget.tablayout.TabLayout) r7
            int r0 = r4.d
            r6 = r11
            if (r0 != r6) goto Lf
            return
        Lf:
            if (r7 == 0) goto L47
            int r3 = r4.c
            r2 = 1
            r1 = 2
            if (r3 != r1) goto L48
            int r0 = r4.b
            if (r0 == r2) goto L48
            r8 = 0
        L1c:
            int r0 = r4.b
            if (r0 != 0) goto L4c
            r9 = 0
        L21:
            float[] r0 = new float[r1]
            r0 = {x004e: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
            android.animation.ValueAnimator r2 = android.animation.ValueAnimator.ofFloat(r0)
            r0 = 200(0xc8, double:9.9E-322)
            android.animation.ValueAnimator r1 = r2.setDuration(r0)
            int r5 = r4.d
            X.0lZs r3 = new X.0lZs
            r3.<init>()
            r1.addUpdateListener(r3)
            r4.d = r6
            X.0lZt r0 = new X.0lZt
            r0.<init>()
            t.TimonTransmit.android_animation_Animator_addListener(r1, r0)
            r1.start()
        L47:
            return
        L48:
            r8 = 1
            if (r3 != r1) goto L4c
            goto L1c
        L4c:
            r9 = 1
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1367360lZr.onPageScrolled(int, float, int):void");
    }
}
