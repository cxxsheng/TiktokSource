package com.bytedance.android.horizon.api;

import X.InterfaceC1661310tDy;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.horizon.base.IHorizonContext;
import com.bytedance.android.horizon.base.IPlayController;
import com.bytedance.android.horizon.base.model.HorizonStruct;
import com.bytedance.android.horizon.progress.IHorizonProgressEnable;
import com.bytedance.android.horizon.progress.IProgressCallback;
import com.bytedance.android.horizon.ui.IHorizonPagerInterceptor;
import com.bytedance.android.horizon.ui.ScrollInterceptor;

/* loaded from: classes28.dex */
public interface IHorizonView extends IPlayController, IHorizonContext, IHorizonLoopState {
    void addOnAttachStateChangeListener(View.OnAttachStateChangeListener onAttachStateChangeListener);

    void addOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener);

    void addProgressCallback(IProgressCallback iProgressCallback);

    int getCurrentItem();

    int getCurrentPosition();

    HorizonStruct getCurrentStruct();

    InterfaceC1661310tDy getHorizonListPlayer();

    void handleProgressSwitch(boolean z);

    void removeOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener);

    void removeProgressCallback(IProgressCallback iProgressCallback);

    void setCurrentPosition(int i, boolean z, long j);

    void setIHorizonProgressEnable(IHorizonProgressEnable iHorizonProgressEnable);

    void setIsSelected(boolean z);

    void setScrollInterceptor(ScrollInterceptor scrollInterceptor);

    void setViewPagerInterceptor(IHorizonPagerInterceptor iHorizonPagerInterceptor);
}
