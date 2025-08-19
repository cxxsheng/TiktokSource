package X;

import androidx.viewpager.widget.ViewPager;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tyv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1690420tyv implements ViewPager.OnPageChangeListener {
    public final VerticalViewPager a;
    public final AbstractFeedAdapter b;
    public int c;
    public float d;
    public int e;

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        if (i == 0) {
            this.c = 0;
            this.d = 0.0f;
            this.e = -1;
        }
    }

    public C1690420tyv(VerticalViewPager vvp, AbstractFeedAdapter adapter) {
        Intrinsics.checkNotNullParameter(vvp, "vvp");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.a = vvp;
        this.b = adapter;
        this.e = -1;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
        int i3;
        float f2 = this.d;
        if (0.0f != f2) {
            if (f2 - f < 0.0f) {
                i3 = i + 1;
            } else {
                i3 = i;
            }
            if (i3 != this.e) {
                this.b.LJJII(i3, this.a);
                this.e = i3;
            }
        }
        this.d = f;
        if (this.c == 0 && f > 0.0f) {
            if (this.a.getCurrentItem() == i) {
                i++;
            }
            if (i != this.e) {
                this.b.LJJII(i, this.a);
                this.c = 1;
                this.e = i;
            }
        }
    }
}
