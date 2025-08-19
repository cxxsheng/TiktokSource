package com.bytedance.android.btm.api.viewpager;

import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes30.dex */
public final class ViewPagerTabSelectMonitor {
    public PagerAdapter adapter;
    public boolean attached;
    public int selectedTabPosition = -1;
    public final Set<ViewPagerOnTabSelectedListener> listeners = new LinkedHashSet();

    public final ViewPagerTabSelectMonitor registerListener(ViewPagerOnTabSelectedListener viewPagerOnTabSelectedListener) {
        if (viewPagerOnTabSelectedListener != null) {
            this.listeners.add(viewPagerOnTabSelectedListener);
        }
        return this;
    }

    public final void selectTab(int i) {
        dispatchTabSelected(this.selectedTabPosition, i);
        this.selectedTabPosition = i;
    }

    public final ViewPagerTabSelectMonitor unregisterListener(ViewPagerOnTabSelectedListener viewPagerOnTabSelectedListener) {
        if (viewPagerOnTabSelectedListener != null) {
            this.listeners.remove(viewPagerOnTabSelectedListener);
        }
        return this;
    }

    public final ViewPagerTabSelectMonitor attach(ViewPager viewPager) {
        if (!this.attached) {
            PagerAdapter adapter = viewPager.getAdapter();
            this.adapter = adapter;
            if (adapter != null) {
                this.attached = true;
                viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.bytedance.android.btm.api.viewpager.ViewPagerTabSelectMonitor.attach.3
                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public void onPageScrollStateChanged(int i) {
                    }

                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public void onPageScrolled(int i, float f, int i2) {
                    }

                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public void onPageSelected(int i) {
                        ViewPagerTabSelectMonitor viewPagerTabSelectMonitor = ViewPagerTabSelectMonitor.this;
                        if (viewPagerTabSelectMonitor.selectedTabPosition != i) {
                            PagerAdapter pagerAdapter = viewPagerTabSelectMonitor.adapter;
                            if (pagerAdapter == null) {
                                Intrinsics.throwNpe();
                            }
                            if (i < pagerAdapter.getCount()) {
                                ViewPagerTabSelectMonitor.this.selectTab(i);
                            }
                        }
                    }
                });
                PagerAdapter pagerAdapter = this.adapter;
                if (pagerAdapter == null) {
                    Intrinsics.throwNpe();
                }
                int count = pagerAdapter.getCount();
                if (count > 0) {
                    int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(viewPager.getCurrentItem(), count - 1);
                    if (iCoerceAtMost != this.selectedTabPosition) {
                        selectTab(iCoerceAtMost);
                    }
                }
                return this;
            }
            "ViewPagerTabSelectMonitor cannot get viewPager adapter".toString();
            throw new IllegalStateException("ViewPagerTabSelectMonitor cannot get viewPager adapter");
        }
        "ViewPagerTabSelectMonitor is already attached".toString();
        throw new IllegalStateException("ViewPagerTabSelectMonitor is already attached");
    }

    private final void dispatchTabSelected(int i, int i2) {
        Iterator<T> it = this.listeners.iterator();
        while (it.hasNext()) {
            ((ViewPagerOnTabSelectedListener) it.next()).onTabSelected(i, i2);
        }
    }
}
