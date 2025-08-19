package com.bytedance.android.ad.sheo.components.swiper.pagetransformer;

import android.view.View;
import androidx.viewpager2.widget.ViewPager2;

/* loaded from: classes45.dex */
public class CustomPageTransformer implements ViewPager2.PageTransformer {
    @Override // androidx.viewpager2.widget.ViewPager2.PageTransformer
    public void transformPage(View view, float f) {
        view.setTranslationX((-350.0f) * f);
        view.setScaleX(1.0f - (Math.abs(f) * 0.4f));
        view.setScaleY(1.0f - (Math.abs(f) * 0.4f));
    }
}
