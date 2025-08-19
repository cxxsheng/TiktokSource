package com.bytedance.android.ad.sheo.components;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.android.ad.sdk.api.IAdImageDepend;
import com.bytedance.android.ad.sdk.api.image.IAdImageDisplayListener;
import com.bytedance.android.ad.sdk.api.image.IAdImageView;
import com.bytedance.android.ad.sdk.model.AdImageInfo;
import com.bytedance.android.ad.sdk.model.AdImageParams;
import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import com.bytedance.android.ad.sheo.SHComponent;
import com.bytedance.android.ad.sheo.SHEngine;
import com.bytedance.android.ad.sheo.SHLogger;
import com.bytedance.android.ad.sheo.model.ExtraParams;
import com.bytedance.android.ad.sheo.utils.SHUtils;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes40.dex */
public final class SHImageComponent extends SHComponent<View> {
    public static final Companion Companion = new Companion();
    public float imageHeight;
    public float imageWidth;
    public IAdImageView mAdImageView;
    public String previousSrc;
    public final boolean useSystemImageInBase64;

    public static final class Companion {
    }

    @Override // com.bytedance.android.ad.sheo.SHComponent
    public float[] getContentSize() {
        super.getContentSize();
        return new float[]{this.imageWidth, this.imageHeight};
    }

    @Override // com.bytedance.android.ad.sheo.SHComponent
    public void renderSelf() {
        super.renderSelf();
        String str = getStringProperties()[6];
        if (str.length() == 0) {
            return;
        }
        if (getView() instanceof RoundImageView) {
            renderSystemImage(str);
        } else {
            renderAdImage(str);
        }
    }

    @Override // com.bytedance.android.ad.sheo.SHComponent
    public View createView() {
        IAdImageView iAdImageViewCreateAdImageView;
        if (this.useSystemImageInBase64) {
            RoundImageView roundImageView = new RoundImageView(getMContext());
            roundImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            return roundImageView;
        }
        IAdImageDepend iAdImageDepend = (IAdImageDepend) BDASdkServiceManager.Companion.getService(IAdImageDepend.class, null);
        if (iAdImageDepend != null && (iAdImageViewCreateAdImageView = iAdImageDepend.createAdImageView(getMContext())) != null) {
            this.mAdImageView = iAdImageViewCreateAdImageView;
            iAdImageViewCreateAdImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            return iAdImageViewCreateAdImageView.getView();
        }
        RoundImageView roundImageView2 = new RoundImageView(getMContext());
        roundImageView2.setScaleType(ImageView.ScaleType.CENTER_CROP);
        return roundImageView2;
    }

    private final void renderAdImage(String str) {
        IAdImageView iAdImageView;
        float f = getFloatProperties()[19];
        if (f != 0.0f && (iAdImageView = this.mAdImageView) != null) {
            iAdImageView.setCornersRadius(SHUtils.dp2Px(getMContext(), f));
        }
        if (!Intrinsics.areEqual(this.previousSrc, str)) {
            this.previousSrc = str;
            SHLogger sHLogger = SHLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Display image: ");
            sb.append(str);
            sHLogger.alogI(StringBuilderCache.release(sb));
            IAdImageView iAdImageView2 = this.mAdImageView;
            if (iAdImageView2 != null) {
                AdImageParams adImageParams = new AdImageParams();
                adImageParams.LIZIZ = Uri.parse(str);
                iAdImageView2.display(adImageParams, new IAdImageDisplayListener() { // from class: com.bytedance.android.ad.sheo.components.SHImageComponent.renderAdImage.2
                    @Override // com.bytedance.android.ad.sdk.api.image.IAdImageDisplayListener
                    public void onSuccess(AdImageInfo imageInfo) {
                        Intrinsics.checkNotNullParameter(imageInfo, "imageInfo");
                        SHLogger sHLogger2 = SHLogger.INSTANCE;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Display image success, width: ");
                        sb2.append(imageInfo.LIZ);
                        sb2.append(", height: ");
                        sb2.append(imageInfo.LIZIZ);
                        sHLogger2.logI(StringBuilderCache.release(sb2));
                        SHImageComponent sHImageComponent = SHImageComponent.this;
                        SHUtils sHUtils = SHUtils.INSTANCE;
                        sHImageComponent.imageWidth = sHUtils.px2dp(sHImageComponent.getMContext(), imageInfo.LIZ);
                        SHImageComponent sHImageComponent2 = SHImageComponent.this;
                        sHImageComponent2.imageHeight = sHUtils.px2dp(sHImageComponent2.getMContext(), imageInfo.LIZIZ);
                        SHImageComponent.this.markDirty();
                    }

                    @Override // com.bytedance.android.ad.sdk.api.image.IAdImageDisplayListener
                    public void onFailed(String str2, Throwable th) {
                        SHLogger sHLogger2 = SHLogger.INSTANCE;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Display image failed: ");
                        sb2.append(str2);
                        sHLogger2.alogE(StringBuilderCache.release(sb2));
                    }
                });
            }
        }
    }

    private final void renderSystemImage(String str) {
        View view = getView();
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.ad.sheo.components.RoundImageView");
        RoundImageView roundImageView = (RoundImageView) view;
        float f = getFloatProperties()[19];
        if (f != 0.0f) {
            roundImageView.setRadius((int) SHUtils.dp2Px(getMContext(), f));
        }
        if (!StringsKt__StringsJVMKt.startsWith$default(str, "htt", false, 2, null)) {
            if (!Intrinsics.areEqual(this.previousSrc, str)) {
                this.previousSrc = str;
                SHLogger sHLogger = SHLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Display Image: ");
                sb.append(str);
                sHLogger.alogI(StringBuilderCache.release(sb));
                if (StringsKt__StringsJVMKt.startsWith$default(str, "data:image", false, 2, null)) {
                    roundImageView.setImageBitmap(SHUtils.INSTANCE.decodeBase64Image(str));
                    return;
                } else {
                    roundImageView.setImageURI(Uri.parse(str));
                    return;
                }
            }
            return;
        }
        throw new IllegalArgumentException("System image only support local image");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SHImageComponent(Context context, SHEngine engine) {
        super(context, engine);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(engine, "engine");
        ExtraParams extraConfig$sheo_core_release = engine.getExtraConfig$sheo_core_release();
        boolean z = false;
        if (extraConfig$sheo_core_release != null && extraConfig$sheo_core_release.getUseSystemImage()) {
            z = true;
        }
        this.useSystemImageInBase64 = z;
    }
}
