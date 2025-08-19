package com.bytedance.android.ec.core.utils;

import android.graphics.drawable.Animatable;
import com.facebook.imagepipeline.image.ImageInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public abstract class EComTargetImageLoadListener extends EComImageLoadListener {
    public Function1<? super ImageInfo, Unit> updateImageSize;

    public final Function1<ImageInfo, Unit> getUpdateImageSize() {
        return this.updateImageSize;
    }

    public final void setUpdateImageSize(Function1<? super ImageInfo, Unit> function1) {
        this.updateImageSize = function1;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.ec.core.utils.EComImageLoadListener
    public void onIntermediateImageSet(String str, ImageInfo imageInfo) {
        Function1<? super ImageInfo, Unit> function1 = this.updateImageSize;
        if (function1 != null) {
            function1.invoke(imageInfo);
        }
    }

    @Override // com.bytedance.android.ec.core.utils.EComImageLoadListener, com.facebook.drawee.controller.ControllerListener
    public /* bridge */ /* synthetic */ void onIntermediateImageSet(String str, ImageInfo imageInfo) {
        onIntermediateImageSet(str, imageInfo);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.ec.core.utils.EComImageLoadListener
    public void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable) {
        Function1<? super ImageInfo, Unit> function1 = this.updateImageSize;
        if (function1 != null) {
            function1.invoke(imageInfo);
        }
    }

    @Override // com.bytedance.android.ec.core.utils.EComImageLoadListener, com.facebook.drawee.controller.ControllerListener
    public /* bridge */ /* synthetic */ void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable) {
        onFinalImageSet(str, imageInfo, animatable);
    }
}
