package com.bytedance.android.ad.sheo.components.ratingbar;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.api.IAdImageDepend;
import com.bytedance.android.ad.sdk.api.image.IAdImageDisplayListener;
import com.bytedance.android.ad.sdk.api.image.IAdImageView;
import com.bytedance.android.ad.sdk.model.AdImageInfo;
import com.bytedance.android.ad.sdk.model.AdImageParams;
import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import com.bytedance.android.ad.sheo.SHComponent;
import com.bytedance.android.ad.sheo.SHEngine;
import com.bytedance.android.ad.sheo.utils.SHUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class SHRatingBarComponent extends SHComponent<RatingView> {
    public RatingView mRatingView;

    @Override // com.bytedance.android.ad.sheo.SHComponent
    public RatingView createView() {
        RatingView ratingView = new RatingView(getMContext());
        this.mRatingView = ratingView;
        return ratingView;
    }

    @Override // com.bytedance.android.ad.sheo.SHComponent
    public void renderSelf() {
        RatingView ratingView;
        RatingView ratingView2;
        RatingView ratingView3;
        IAdImageDepend iAdImageDepend;
        final IAdImageView iAdImageViewCreateAdImageView;
        super.renderSelf();
        String str = getStringProperties()[6];
        float f = getFloatProperties()[28];
        float f2 = getFloatProperties()[30];
        float f3 = getFloatProperties()[29];
        String str2 = getStringProperties()[10];
        if (str.length() > 0 && (iAdImageDepend = (IAdImageDepend) BDASdkServiceManager.Companion.getService(IAdImageDepend.class, null)) != null && (iAdImageViewCreateAdImageView = iAdImageDepend.createAdImageView(getMContext())) != null) {
            AdImageParams adImageParams = new AdImageParams();
            adImageParams.LIZ = str;
            iAdImageViewCreateAdImageView.display(adImageParams, new IAdImageDisplayListener() { // from class: com.bytedance.android.ad.sheo.components.ratingbar.SHRatingBarComponent.renderSelf.2
                @Override // com.bytedance.android.ad.sdk.api.image.IAdImageDisplayListener
                public void onFailed(String str3, Throwable th) {
                }

                @Override // com.bytedance.android.ad.sdk.api.image.IAdImageDisplayListener
                public void onSuccess(AdImageInfo imageInfo) {
                    Drawable drawable;
                    Intrinsics.checkNotNullParameter(imageInfo, "imageInfo");
                    RatingView ratingView4 = SHRatingBarComponent.this.mRatingView;
                    if (ratingView4 != null) {
                        ImageView imageView = (ImageView) iAdImageViewCreateAdImageView.getView();
                        if (imageView != null) {
                            drawable = imageView.getDrawable();
                        } else {
                            drawable = null;
                        }
                        ratingView4.setCustomImg(drawable);
                    }
                }
            });
        }
        if (f > 0.0f && (ratingView3 = this.mRatingView) != null) {
            ratingView3.setScore(f);
        }
        if (f2 > 0.0f && (ratingView2 = this.mRatingView) != null) {
            ratingView2.setEmptyOpacity(f2);
        }
        if (f3 > 0.0f && (ratingView = this.mRatingView) != null) {
            ratingView.setSize((int) SHUtils.dp2Px(getMContext(), f3));
        }
        RatingView ratingView4 = this.mRatingView;
        if (ratingView4 != null) {
            ratingView4.setColor(SHUtils.INSTANCE.parseColor(str2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#462E0B")));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SHRatingBarComponent(Context context, SHEngine engine) {
        super(context, engine);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(engine, "engine");
    }
}
