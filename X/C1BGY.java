package X;

import Y.ARunnableS45S1200000_46;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1BGY, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BGY extends AbstractC2206101BFt {
    public final ViewPager LJFF;
    public final View LJI;
    public C1BGX LJII;

    @Override // X.AbstractC2206101BFt
    public final void LJ() {
        C1BGX c1bgx = this.LJII;
        if (c1bgx != null) {
            this.LJFF.removeOnPageChangeListener(c1bgx);
            this.LJII = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.1BGX, androidx.viewpager.widget.ViewPager$OnPageChangeListener] */
    @Override // X.AbstractC2206101BFt
    public final void LIZJ(final ARunnableS45S1200000_46 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        TimonTransmit.android_view_View_postOnAnimationDelayed(this.LJFF, new Runnable() { // from class: X.1BGZ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (C2206201BGd.LIZ(this.a.LJI) == this.a.LJFF.getCurrentItem()) {
                    callback.run();
                } else {
                    this.a.LIZ().LJI();
                }
            }
        }, 10L);
        ?? r1 = new ViewPager.SimpleOnPageChangeListener() { // from class: X.1BGX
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
                    C1BGY c1bgy = this.c;
                    boolean z = c1bgy.LIZIZ;
                    c1bgy.LIZIZ = false;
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
    public C1BGY(ViewPager viewPager, View page) {
        super(viewPager);
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        Intrinsics.checkNotNullParameter(page, "page");
        this.LJFF = viewPager;
        this.LJI = page;
    }
}
