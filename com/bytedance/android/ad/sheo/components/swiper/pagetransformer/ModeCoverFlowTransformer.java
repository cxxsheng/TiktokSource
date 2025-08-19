package com.bytedance.android.ad.sheo.components.swiper.pagetransformer;

import android.view.View;
import androidx.core.math.MathUtils;
import androidx.viewpager2.widget.ViewPager2;

/* loaded from: classes40.dex */
public class ModeCoverFlowTransformer implements ViewPager2.PageTransformer {
    public boolean isVertical;

    public ModeCoverFlowTransformer(boolean z) {
        this.isVertical = z;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.PageTransformer
    public void transformPage(View view, float f) {
        if (view != null) {
            float fClamp = MathUtils.clamp(f * 9.0f, -9.0f, 9.0f);
            view.setCameraDistance(1280.0f);
            if (this.isVertical) {
                view.setRotationX(fClamp);
            } else {
                view.setRotationY(-fClamp);
            }
        }
    }
}
