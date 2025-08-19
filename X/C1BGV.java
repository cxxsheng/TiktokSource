package X;

import Y.ARunnableS45S1200000_46;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BGV, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BGV extends AbstractC2206101BFt {
    public final ViewPager LJFF;
    public final View LJI;
    public C1BGW LJII;

    @Override // X.AbstractC2206101BFt
    public final void LJ() {
        C1BGW c1bgw = this.LJII;
        if (c1bgw != null) {
            this.LJFF.removeOnPageChangeListener(c1bgw);
            this.LJII = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.1BGW, androidx.viewpager.widget.ViewPager$OnPageChangeListener] */
    @Override // X.AbstractC2206101BFt
    public final void LIZJ(final ARunnableS45S1200000_46 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ?? r1 = new ViewPager.SimpleOnPageChangeListener() { // from class: X.1BGW
            public Integer a;
            public Integer b;

            @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                if (C2206201BGd.LIZ(this.c.LJI) != i) {
                    this.c.LIZ().LJI();
                    this.b = null;
                    this.a = null;
                    return;
                }
                Integer num = this.a;
                if (num != null && num.intValue() == i) {
                    this.b = null;
                    this.a = null;
                } else {
                    this.a = Integer.valueOf(i);
                    this.b = Integer.valueOf(i);
                    callback.run();
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
                Integer num = this.b;
                if (num != null && i == num.intValue() && f == 0.0f) {
                    C1BGV c1bgv = this.c;
                    boolean z = c1bgv.LIZIZ;
                    c1bgv.LIZIZ = false;
                    callback.run();
                    this.c.LIZIZ = z;
                    this.b = null;
                }
            }
        };
        this.LJFF.addOnPageChangeListener(r1);
        this.LJII = r1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1BGV(ViewPager viewPager, View page) {
        super(viewPager);
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        Intrinsics.checkNotNullParameter(page, "page");
        this.LJFF = viewPager;
        this.LJI = page;
    }
}
