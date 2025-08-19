package com.bytedance.android.ad.sheo.components.swiper.pagetransformer;

import android.view.View;
import androidx.core.math.MathUtils;
import androidx.viewpager2.widget.ViewPager2;

/* loaded from: classes18.dex */
public class ModeCarryTransformer implements ViewPager2.PageTransformer {
    public boolean isVertical;
    public float mNormTranslationFactor = 0.5f;
    public float mMinScaleX = 0.8f;
    public float mMaxScaleX = 1.0f;
    public float mMinScaleY = 0.8f;
    public float mMaxScaleY = 1.0f;

    public ModeCarryTransformer(boolean z) {
        this.isVertical = z;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.PageTransformer
    public void transformPage(View view, float f) {
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        if (view != null && this.mMaxScaleX >= this.mMinScaleX && this.mMaxScaleY >= this.mMinScaleY) {
            float fAbs = Math.abs(f);
            int width = view.getWidth();
            float f7 = this.mMaxScaleX;
            float f8 = this.mMinScaleX;
            float f9 = this.mMaxScaleY;
            float f10 = f9 - ((f9 - this.mMinScaleY) * fAbs);
            float fClamp = MathUtils.clamp(f7 - ((f7 - f8) * fAbs), f8, f7);
            float fClamp2 = MathUtils.clamp(f10, this.mMinScaleY, this.mMaxScaleY);
            view.setScaleX(fClamp);
            view.setScaleY(fClamp2);
            float f11 = this.mNormTranslationFactor;
            if (f11 > 0.0f) {
                if (this.isVertical) {
                    f2 = f11 * width;
                    f3 = 2.0f - this.mMaxScaleY;
                    f4 = this.mMinScaleY;
                } else {
                    f2 = f11 * width;
                    f3 = 2.0f - this.mMaxScaleX;
                    f4 = this.mMinScaleX;
                }
                float f12 = (f2 * (f3 - f4)) / 2.0f;
                float f13 = width;
                float fMin = Math.min(fAbs, f13);
                float f14 = f13 / 2.0f;
                float fAbs2 = 1.0f - (Math.abs(fMin - f14) / f14);
                if (f > 0.0f) {
                    if (fMin >= f14) {
                        f5 = (-f12) + (fAbs2 * 0.5f * f12);
                    } else {
                        f6 = fAbs2 * (-0.5f);
                        f5 = f6 * f12;
                    }
                } else if (fMin <= f14) {
                    f6 = fAbs2 * 0.5f;
                    f5 = f6 * f12;
                } else {
                    f5 = f12 - ((fAbs2 * 0.5f) * f12);
                }
                if (this.isVertical) {
                    view.setTranslationY(f5);
                } else {
                    view.setTranslationX(f5);
                }
            }
        }
    }
}
