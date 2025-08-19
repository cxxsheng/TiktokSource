package com.bytedance.android.horizon.base;

import android.view.View;
import com.bytedance.android.horizon.adapter.HorizonPagerAdapter;
import com.bytedance.android.horizon.view.HandyViewPager;

/* loaded from: classes28.dex */
public interface IHorizonContext extends HorizonItemViewModelOwner {
    HorizonPagerAdapter.Holder getChildViewHolder(View view);

    int getClipCount();

    HorizonPagerAdapter.Holder getCurrentViewHolder();

    HandyViewPager getHandyViewPager();
}
