package com.bytedance.android.live.core.utils;

import android.graphics.drawable.Animatable;
import com.bytedance.android.live.api.IImageModel;
import com.facebook.imagepipeline.image.ImageInfo;

/* loaded from: classes16.dex */
public interface ImageLoadListener {

    /* renamed from: com.bytedance.android.live.core.utils.ImageLoadListener$-CC, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final /* synthetic */ class CC {
        public static void $default$onFailed(ImageLoadListener imageLoadListener, IImageModel iImageModel, Exception exc) {
        }

        public static void $default$onFinalImageSet(ImageLoadListener imageLoadListener, String str, ImageInfo imageInfo, Animatable animatable) {
        }

        public static void $default$onImageInfo(ImageLoadListener imageLoadListener, ImageInfo imageInfo, boolean z) {
        }

        public static void $default$onStarted(IImageModel iImageModel, ImageLoadListener imageLoadListener) {
        }
    }

    void onFailed(IImageModel iImageModel, Exception exc);

    void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable);

    void onImageInfo(ImageInfo imageInfo, boolean z);

    void onStarted(IImageModel iImageModel);

    void onSuccess(IImageModel iImageModel, int i, int i2, boolean z);
}
