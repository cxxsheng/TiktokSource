package com.bytedance.android.ec.sdk.helper;

import android.app.Activity;
import android.graphics.Bitmap;
import android.net.Uri;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.host.api.fresco.DownloadImageCallback;
import com.bytedance.android.ec.host.api.fresco.DownloadImageToCacheCallback;
import com.bytedance.android.ec.host.api.fresco.FrescoCallback;
import com.bytedance.android.ec.host.api.fresco.IECHostFrescoService;
import com.bytedance.android.ec.model.ECUrlModel;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.drawee.view.GenericDraweeView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.Postprocessor;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "see ECFrescoHelper", replaceWith = @ReplaceWith(expression = "ECFrescoHelper", imports = {"com.bytedance.android.ec.core.utils"}))
/* loaded from: classes32.dex */
public final class ECFrescoService implements IECHostFrescoService {
    public static final ECFrescoService INSTANCE = new ECFrescoService();

    @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
    public Postprocessor getHostSRProcess() {
        return IECHostFrescoService.DefaultImpls.getHostSRProcess(this);
    }

    @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
    public Boolean hostSupport64Cpu() {
        return IECHostFrescoService.DefaultImpls.hostSupport64Cpu(this);
    }

    private final IECHostFrescoService getService() {
        Object iECHostFrescoService = ECBaseHostService.INSTANCE.getIECHostFrescoService();
        if (iECHostFrescoService == null) {
            iECHostFrescoService = ECServiceManager.INSTANCE.getService(IECHostFrescoService.class);
        }
        return (IECHostFrescoService) iECHostFrescoService;
    }

    @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
    public String getImageFilePath(String imageUrl) {
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        return getService().getImageFilePath(imageUrl);
    }

    @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
    public boolean isDownloaded(Uri uri) {
        return getService().isDownloaded(uri);
    }

    @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
    public void bindImage(SimpleDraweeView draweeView, ECUrlModel eCUrlModel) {
        Intrinsics.checkNotNullParameter(draweeView, "draweeView");
        getService().bindImage(draweeView, eCUrlModel);
    }

    @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
    public void createImageRequests(ECUrlModel eCUrlModel, FrescoCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        getService().createImageRequests(eCUrlModel, callback);
    }

    @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
    public void requestImage(ECUrlModel eCUrlModel, FrescoCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        getService().requestImage(eCUrlModel, callback);
    }

    @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
    public void bindImage(SimpleDraweeView draweeView, String str) {
        Intrinsics.checkNotNullParameter(draweeView, "draweeView");
        getService().bindImage(draweeView, str);
    }

    @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
    public void downloadImage(Activity context, String url, DownloadImageCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(callback, "callback");
        getService().downloadImage(context, url, callback);
    }

    @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
    public void downloadImageToCache(Activity context, String url, DownloadImageToCacheCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(callback, "callback");
        getService().downloadImageToCache(context, url, callback);
    }

    @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
    public void setCallerContext(GenericDraweeView draweeView, String bizTag, String sceneTag) {
        Intrinsics.checkNotNullParameter(draweeView, "draweeView");
        Intrinsics.checkNotNullParameter(bizTag, "bizTag");
        Intrinsics.checkNotNullParameter(sceneTag, "sceneTag");
        getService().setCallerContext(draweeView, bizTag, sceneTag);
    }

    @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
    public void bindImage(SimpleDraweeView draweeView, ECUrlModel eCUrlModel, Postprocessor postprocessor) {
        Intrinsics.checkNotNullParameter(draweeView, "draweeView");
        getService().bindImage(draweeView, eCUrlModel, postprocessor);
    }

    @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
    public void loadBitmapSynchronized(ECUrlModel eCUrlModel, int i, int i2, Function1<? super Bitmap, Unit> postRunnable) {
        Intrinsics.checkNotNullParameter(postRunnable, "postRunnable");
        getService().loadBitmapSynchronized(eCUrlModel, i, i2, postRunnable);
    }

    @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
    public void bindImage(SimpleDraweeView draweeView, ECUrlModel eCUrlModel, int i, int i2) {
        Intrinsics.checkNotNullParameter(draweeView, "draweeView");
        getService().bindImage(draweeView, eCUrlModel, i, i2);
    }

    @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
    public void bindImage(GenericDraweeView draweeView, ECUrlModel eCUrlModel, int i, int i2) {
        Intrinsics.checkNotNullParameter(draweeView, "draweeView");
        getService().bindImage(draweeView, eCUrlModel, i, i2);
    }

    @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
    public void bindImage(SimpleDraweeView draweeView, String str, int i, int i2) {
        Intrinsics.checkNotNullParameter(draweeView, "draweeView");
        getService().bindImage(draweeView, str, i, i2);
    }

    @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
    public void bindImage(SimpleDraweeView draweeView, String str, int i, int i2, Bitmap.Config config, ControllerListener<ImageInfo> controllerListener) {
        Intrinsics.checkNotNullParameter(draweeView, "draweeView");
        getService().bindImage(draweeView, str, i, i2, config, controllerListener);
    }

    @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
    public void bindImage(SimpleDraweeView draweeView, ECUrlModel eCUrlModel, int i, int i2, Postprocessor postprocessor, ControllerListener<ImageInfo> controllerListener) {
        Intrinsics.checkNotNullParameter(draweeView, "draweeView");
        getService().bindImage(draweeView, eCUrlModel, i, i2, postprocessor, controllerListener);
    }
}
