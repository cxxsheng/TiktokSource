package com.bytedance.android.ec.host.api.fresco;

import android.app.Activity;
import android.graphics.Bitmap;
import android.net.Uri;
import com.bytedance.android.ec.model.ECUrlModel;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.drawee.view.GenericDraweeView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.Postprocessor;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public interface IECHostFrescoService {
    void bindImage(GenericDraweeView genericDraweeView, ECUrlModel eCUrlModel, int i, int i2);

    void bindImage(SimpleDraweeView simpleDraweeView, ECUrlModel eCUrlModel);

    void bindImage(SimpleDraweeView simpleDraweeView, ECUrlModel eCUrlModel, int i, int i2);

    void bindImage(SimpleDraweeView simpleDraweeView, ECUrlModel eCUrlModel, int i, int i2, Postprocessor postprocessor, ControllerListener<ImageInfo> controllerListener);

    void bindImage(SimpleDraweeView simpleDraweeView, ECUrlModel eCUrlModel, Postprocessor postprocessor);

    void bindImage(SimpleDraweeView simpleDraweeView, String str);

    void bindImage(SimpleDraweeView simpleDraweeView, String str, int i, int i2);

    void bindImage(SimpleDraweeView simpleDraweeView, String str, int i, int i2, Bitmap.Config config, ControllerListener<ImageInfo> controllerListener);

    void createImageRequests(ECUrlModel eCUrlModel, FrescoCallback frescoCallback);

    @Deprecated(message = "Do not use on xigua or toutiao")
    void downloadImage(Activity activity, String str, DownloadImageCallback downloadImageCallback);

    void downloadImageToCache(Activity activity, String str, DownloadImageToCacheCallback downloadImageToCacheCallback);

    Postprocessor getHostSRProcess();

    String getImageFilePath(String str);

    Boolean hostSupport64Cpu();

    boolean isDownloaded(Uri uri);

    void loadBitmapSynchronized(ECUrlModel eCUrlModel, int i, int i2, Function1<? super Bitmap, Unit> function1);

    void requestImage(ECUrlModel eCUrlModel, FrescoCallback frescoCallback);

    void setCallerContext(GenericDraweeView genericDraweeView, String str, String str2);

    public static final class DefaultImpls {
        public static void bindImage(IECHostFrescoService iECHostFrescoService, GenericDraweeView draweeView, ECUrlModel eCUrlModel, int i, int i2) {
            Intrinsics.checkNotNullParameter(draweeView, "draweeView");
        }

        public static Postprocessor getHostSRProcess(IECHostFrescoService iECHostFrescoService) {
            return null;
        }

        public static Boolean hostSupport64Cpu(IECHostFrescoService iECHostFrescoService) {
            return null;
        }

        public static void setCallerContext(IECHostFrescoService iECHostFrescoService, GenericDraweeView draweeView, String bizTag, String sceneTag) {
            Intrinsics.checkNotNullParameter(draweeView, "draweeView");
            Intrinsics.checkNotNullParameter(bizTag, "bizTag");
            Intrinsics.checkNotNullParameter(sceneTag, "sceneTag");
        }

        public static void bindImage(IECHostFrescoService iECHostFrescoService, SimpleDraweeView draweeView, String str) {
            Intrinsics.checkNotNullParameter(draweeView, "draweeView");
            bindImage$default(iECHostFrescoService, draweeView, str, -1, -1, null, null, 32, null);
        }

        public static void bindImage(IECHostFrescoService iECHostFrescoService, SimpleDraweeView draweeView, ECUrlModel eCUrlModel) {
            Intrinsics.checkNotNullParameter(draweeView, "draweeView");
            iECHostFrescoService.bindImage(draweeView, eCUrlModel, -1, -1, (Postprocessor) null, (ControllerListener<ImageInfo>) null);
        }

        public static void bindImage(IECHostFrescoService iECHostFrescoService, SimpleDraweeView draweeView, ECUrlModel eCUrlModel, Postprocessor postprocessor) {
            Intrinsics.checkNotNullParameter(draweeView, "draweeView");
            iECHostFrescoService.bindImage(draweeView, eCUrlModel, -1, -1, postprocessor, (ControllerListener<ImageInfo>) null);
        }

        public static void bindImage(IECHostFrescoService iECHostFrescoService, SimpleDraweeView draweeView, String str, int i, int i2) {
            Intrinsics.checkNotNullParameter(draweeView, "draweeView");
            bindImage$default(iECHostFrescoService, draweeView, str, i, i2, null, null, 32, null);
        }

        public static void bindImage(IECHostFrescoService iECHostFrescoService, SimpleDraweeView draweeView, ECUrlModel eCUrlModel, int i, int i2) {
            Intrinsics.checkNotNullParameter(draweeView, "draweeView");
            iECHostFrescoService.bindImage(draweeView, eCUrlModel, i, i2, (Postprocessor) null, (ControllerListener<ImageInfo>) null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void bindImage$default(IECHostFrescoService iECHostFrescoService, SimpleDraweeView simpleDraweeView, String str, int i, int i2, Bitmap.Config config, ControllerListener controllerListener, int i3, Object obj) {
            if (obj == null) {
                if ((i3 & 32) != 0) {
                    controllerListener = null;
                }
                iECHostFrescoService.bindImage(simpleDraweeView, str, i, i2, config, (ControllerListener<ImageInfo>) controllerListener);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: bindImage");
        }
    }
}
