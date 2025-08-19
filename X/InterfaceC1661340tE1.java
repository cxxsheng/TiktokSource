package X;

import android.view.View;
import androidx.viewpager.widget.ViewPager;

/* renamed from: X.0tE1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public interface InterfaceC1661340tE1 extends ViewPager.OnPageChangeListener {
    View getRealView();

    void hB(int i, float f, boolean z, long j);

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    void onPageScrollStateChanged(int i);

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    void onPageScrolled(int i, float f, int i2);

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    void onPageSelected(int i);

    void reset();

    void setPosition(int i);

    void show(int i);
}
