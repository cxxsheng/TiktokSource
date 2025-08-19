package X;

import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.livesdk.overscroll.adapters.IOverScrollDecoratorAdapter;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;

/* renamed from: X.0AjA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C274850AjA implements IOverScrollDecoratorAdapter, ViewPager.OnPageChangeListener {
    public final LiveVerticalViewPager a;
    public int b;
    public float c = 0.0f;

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
    }

    @Override // com.bytedance.android.livesdk.overscroll.adapters.IOverScrollDecoratorAdapter
    public final View getView() {
        return this.a;
    }

    @Override // com.bytedance.android.livesdk.overscroll.adapters.IOverScrollDecoratorAdapter
    public final boolean LIZIZ() {
        if (this.b == 0 && this.c == 0.0f) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.overscroll.adapters.IOverScrollDecoratorAdapter
    public final boolean LIZ() {
        if (this.b == this.a.getAdapter().getCount() - 1 && this.c == 0.0f) {
            return true;
        }
        return false;
    }

    public C274850AjA(LiveVerticalViewPager liveVerticalViewPager) {
        this.a = liveVerticalViewPager;
        this.b = liveVerticalViewPager.getCurrentItem();
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
        this.b = i;
        this.c = f;
    }
}
