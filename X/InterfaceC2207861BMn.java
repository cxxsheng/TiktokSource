package X;

import android.content.Context;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;

/* renamed from: X.1BMn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public interface InterfaceC2207861BMn {
    void addOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener);

    Context getContext();

    int getCurrentItem();

    boolean postDelayed(Runnable runnable, long j);

    void removeOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener);

    void setAdapter(PagerAdapter pagerAdapter);

    void setCurrentItem(int i);

    void setCurrentItem(int i, boolean z);
}
