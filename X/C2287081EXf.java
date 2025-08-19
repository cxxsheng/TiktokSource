package X;

import androidx.viewpager.widget.ViewPager;

/* renamed from: X.1EXf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2287081EXf implements InterfaceC2287261EXx {
    public final ViewPager.OnPageChangeListener a;

    @Override // X.InterfaceC2287261EXx
    public final /* synthetic */ void RR() {
    }

    @Override // X.InterfaceC2287261EXx
    public final /* synthetic */ void onCurrentPageDataChanged() {
    }

    public C2287081EXf(ViewPager.OnPageChangeListener onPageChangeListener) {
        this.a = onPageChangeListener;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        this.a.onPageScrollStateChanged(i);
    }

    @Override // X.InterfaceC2287261EXx, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        this.a.onPageSelected(i);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
        this.a.onPageScrolled(i, f, i2);
    }
}
