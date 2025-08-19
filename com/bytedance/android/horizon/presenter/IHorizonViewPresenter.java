package com.bytedance.android.horizon.presenter;

import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.horizon.base.HorizonItemViewModelOwner;
import com.bytedance.android.horizon.base.model.HorizonModel;

/* loaded from: classes28.dex */
public interface IHorizonViewPresenter extends ViewPager.OnPageChangeListener, HorizonItemViewModelOwner {
    void bind(HorizonModel horizonModel);

    boolean hasBind();

    void onConfigChanged();

    void onDestroy();

    void onSelected(boolean z);

    void reset();

    void unbind();
}
