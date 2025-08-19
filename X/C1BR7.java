package X;

import Y.ARunnableS45S1200000_46;
import android.view.View;
import dmt.viewpager.DmtViewPager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BR7, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BR7 extends AbstractC2206101BFt {
    public final DmtViewPager LJFF;
    public final View LJI;
    public C1BR8 LJII;

    @Override // X.AbstractC2206101BFt
    public final void LIZJ(ARunnableS45S1200000_46 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // X.AbstractC2206101BFt
    public final void LJ() {
    }

    @Override // X.AbstractC2206101BFt
    public final void LJFF() {
        C1BR8 c1br8 = this.LJII;
        if (c1br8 != null) {
            this.LJFF.LJJIJLIJ(c1br8);
            this.LJII = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.1BR8, androidx.viewpager.widget.ViewPager$OnPageChangeListener] */
    @Override // X.AbstractC2206101BFt
    public final void LIZLLL(final ARunnableS45S1200000_46 callback) {
        DmtViewPager dmtViewPager;
        C2286921EWp c2286921EWpLJIJJLI;
        Intrinsics.checkNotNullParameter(callback, "callback");
        View view = this.LJI;
        if (view != null && (c2286921EWpLJIJJLI = (dmtViewPager = this.LJFF).LJIJJLI(view)) != null && c2286921EWpLJIJJLI.LIZIZ != dmtViewPager.s) {
            LIZ().LJII();
        } else {
            C1BGL.LJIIJ(LIZ());
        }
        ?? r1 = new InterfaceC1660210tCC() { // from class: X.1BR8
            public Integer a;
            public Integer b;

            @Override // X.InterfaceC1660210tCC
            public final String getListenerId() {
                return "DmtViewPagerDetector";
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                DmtViewPager dmtViewPager2;
                C2286921EWp c2286921EWpLJIJJLI2;
                C1BR7 c1br7 = this.c;
                View view2 = c1br7.LJI;
                if (view2 == null || ((c2286921EWpLJIJJLI2 = (dmtViewPager2 = c1br7.LJFF).LJIJJLI(view2)) != null && c2286921EWpLJIJJLI2.LIZIZ != dmtViewPager2.s)) {
                    this.c.LIZ().LJI();
                } else {
                    C1BGL.LJIIJ(this.c.LIZ());
                }
                Integer num = this.a;
                if (num != null && num.intValue() == i) {
                    this.b = null;
                    this.a = null;
                } else {
                    this.a = Integer.valueOf(i);
                    this.b = Integer.valueOf(i);
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
                Integer num = this.b;
                if (num != null && i == num.intValue() && f == 0.0f) {
                    callback.run();
                    this.b = null;
                }
            }
        };
        this.LJFF.LIZJ(r1);
        this.LJII = r1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1BR7(DmtViewPager viewPager, View view) {
        super(viewPager);
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        this.LJFF = viewPager;
        this.LJI = view;
    }
}
