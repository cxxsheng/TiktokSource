package com.bytedance.android.live.core.utils;

import android.graphics.drawable.Animatable;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.ImageLoadListener;
import com.facebook.imagepipeline.image.ImageInfo;

/* loaded from: classes34.dex */
public abstract class ImageLoadListenerAdapter implements ImageLoadListener {
    @Override // com.bytedance.android.live.core.utils.ImageLoadListener
    public /* synthetic */ void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable) {
        ImageLoadListener.CC.$default$onFinalImageSet(this, str, imageInfo, animatable);
    }

    @Override // com.bytedance.android.live.core.utils.ImageLoadListener
    public /* synthetic */ void onImageInfo(ImageInfo imageInfo, boolean z) {
        ImageLoadListener.CC.$default$onImageInfo(this, imageInfo, z);
    }

    public void onLoadFailed(IImageModel iImageModel, Exception exc) {
    }

    public void onLoadStarted(IImageModel iImageModel) {
    }

    public void onLoadSuccess(IImageModel iImageModel, int i, int i2, boolean z) {
    }

    @Override // com.bytedance.android.live.core.utils.ImageLoadListener
    public void onStarted(IImageModel iImageModel) {
        onLoadStarted(iImageModel);
    }

    @Override // com.bytedance.android.live.core.utils.ImageLoadListener
    public void onFailed(IImageModel iImageModel, Exception exc) {
        onLoadFailed(iImageModel, exc);
    }

    @Override // com.bytedance.android.live.core.utils.ImageLoadListener
    public void onSuccess(IImageModel iImageModel, int i, int i2, boolean z) {
        onLoadSuccess(iImageModel, i, i2, z);
    }
}
