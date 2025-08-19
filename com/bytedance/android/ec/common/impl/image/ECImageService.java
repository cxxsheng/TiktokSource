package com.bytedance.android.ec.common.impl.image;

import X.C1886380z4z;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.common.api.image.IECImageService;
import com.bytedance.android.ec.core.imagex.ImageCallerContextRegistry;
import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.shopping.api.image.IECImageCallerContext;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.drawee.view.GenericDraweeView;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.listener.RequestListener;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.Postprocessor;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes53.dex */
public final class ECImageService implements IECImageService {
    public ECImageService() {
        ECServiceManager.INSTANCE.registerService(IECImageService.class, this);
    }

    @Override // com.bytedance.android.ec.common.api.image.IECImageService
    public IECImageCallerContext unregisterCallerContext(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return ImageCallerContextRegistry.LIZJ(context);
    }

    @Override // com.bytedance.android.ec.common.api.image.IECImageService
    public IECImageCallerContext getCallerContext(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        ImageCallerContextRegistry imageCallerContextRegistry = ImageCallerContextRegistry.INSTANCE;
        return (C1886380z4z) ((ConcurrentHashMap) ImageCallerContextRegistry.LIZIZ).get(id);
    }

    @Override // com.bytedance.android.ec.common.api.image.IECImageService
    public IECImageCallerContext unregisterCallerContext(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        ImageCallerContextRegistry imageCallerContextRegistry = ImageCallerContextRegistry.INSTANCE;
        return (C1886380z4z) ((ConcurrentHashMap) ImageCallerContextRegistry.LIZIZ).remove(id);
    }

    @Override // com.bytedance.android.ec.common.api.image.IECImageService
    public IECImageCallerContext getCallerContext(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ImageCallerContextRegistry imageCallerContextRegistry = ImageCallerContextRegistry.INSTANCE;
        Map<String, C1886380z4z> map = ImageCallerContextRegistry.LIZIZ;
        ImageCallerContextRegistry.INSTANCE.getClass();
        Activity activityFindActivity = ECUIExtensionsKt.findActivity(context);
        if (activityFindActivity != null) {
            context = activityFindActivity;
        }
        return (C1886380z4z) ((ConcurrentHashMap) map).get(String.valueOf(context.hashCode()));
    }

    @Override // com.bytedance.android.ec.common.api.image.IECImageService
    public void fetchImageByUrl(ECUrlModel eCUrlModel, Function1<? super Bitmap, Unit> function1) {
        ImageHelper.LJI(eCUrlModel, null, function1);
    }

    @Override // com.bytedance.android.ec.common.api.image.IECImageService
    public IECImageCallerContext generateCallerContext(String bizTag, String sceneTag) {
        Intrinsics.checkNotNullParameter(bizTag, "bizTag");
        Intrinsics.checkNotNullParameter(sceneTag, "sceneTag");
        return new C1886380z4z(bizTag, sceneTag);
    }

    @Override // com.bytedance.android.ec.common.api.image.IECImageService
    public void bindCallerContext(GenericDraweeView genericDraweeView, IECImageCallerContext iECImageCallerContext) {
        C1886380z4z c1886380z4z;
        Intrinsics.checkNotNullParameter(genericDraweeView, "genericDraweeView");
        if (iECImageCallerContext instanceof C1886380z4z) {
            c1886380z4z = (C1886380z4z) iECImageCallerContext;
        } else {
            c1886380z4z = null;
        }
        ImageExtensionsKt.LJJIIZ(genericDraweeView, c1886380z4z);
    }

    @Override // com.bytedance.android.ec.common.api.image.IECImageService
    public void registerCallerContext(Context context, IECImageCallerContext callerContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callerContext, "callerContext");
        if (!(callerContext instanceof C1886380z4z)) {
            return;
        }
        ImageCallerContextRegistry.LIZIZ(context, (C1886380z4z) callerContext);
    }

    @Override // com.bytedance.android.ec.common.api.image.IECImageService
    public void registerCallerContext(String id, IECImageCallerContext callerContext) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(callerContext, "callerContext");
        if (!(callerContext instanceof C1886380z4z)) {
            return;
        }
        ImageCallerContextRegistry imageCallerContextRegistry = ImageCallerContextRegistry.INSTANCE;
        if (!StringsKt__StringsKt.isBlank(id)) {
            ((ConcurrentHashMap) ImageCallerContextRegistry.LIZIZ).put(id, callerContext);
        }
    }

    @Override // com.bytedance.android.ec.common.api.image.IECImageService
    public void fetchImage(String url, IECImageCallerContext iECImageCallerContext, Integer num, Integer num2, Postprocessor postprocessor, Function1<? super Bitmap, Unit> function1) {
        C1886380z4z c1886380z4z;
        Intrinsics.checkNotNullParameter(url, "url");
        if (iECImageCallerContext instanceof C1886380z4z) {
            c1886380z4z = (C1886380z4z) iECImageCallerContext;
        } else {
            c1886380z4z = null;
        }
        ImageExtensionsKt.LJFF(url, c1886380z4z, num, num2, postprocessor, function1, 96);
    }

    @Override // com.bytedance.android.ec.common.api.image.IECImageService
    public void fetchImage(List<String> urlList, IECImageCallerContext iECImageCallerContext, Integer num, Integer num2, Postprocessor postprocessor, Function1<? super Bitmap, Unit> function1) {
        C1886380z4z c1886380z4z;
        Intrinsics.checkNotNullParameter(urlList, "urlList");
        if (iECImageCallerContext instanceof C1886380z4z) {
            c1886380z4z = (C1886380z4z) iECImageCallerContext;
        } else {
            c1886380z4z = null;
        }
        ImageExtensionsKt.LJI(urlList, c1886380z4z, num, num2, postprocessor, function1);
    }

    @Override // com.bytedance.android.ec.common.api.image.IECImageService
    public void prefetchImageToCache(String url, IECImageCallerContext iECImageCallerContext, Integer num, Integer num2, Priority priority, RequestListener requestListener, Postprocessor postprocessor, boolean z) {
        C1886380z4z c1886380z4z;
        Intrinsics.checkNotNullParameter(url, "url");
        if (iECImageCallerContext instanceof C1886380z4z) {
            c1886380z4z = (C1886380z4z) iECImageCallerContext;
        } else {
            c1886380z4z = null;
        }
        ImageExtensionsKt.LJJIFFI(num, num2, c1886380z4z, url, postprocessor, priority, null, requestListener, z);
    }

    @Override // com.bytedance.android.ec.common.api.image.IECImageService
    public void bindImage(GenericDraweeView genericDraweeView, String url, ImageRequest imageRequest, IECImageCallerContext iECImageCallerContext, Integer num, Integer num2, Bitmap.Config config, Postprocessor postprocessor, ControllerListener<? super ImageInfo> controllerListener, boolean z, Priority priority, Function1<? super DraweeController, Unit> function1) {
        C1886380z4z c1886380z4z;
        Intrinsics.checkNotNullParameter(genericDraweeView, "genericDraweeView");
        Intrinsics.checkNotNullParameter(url, "url");
        if (iECImageCallerContext instanceof C1886380z4z) {
            c1886380z4z = (C1886380z4z) iECImageCallerContext;
        } else {
            c1886380z4z = null;
        }
        ImageExtensionsKt.LJIIZILJ(genericDraweeView, url, imageRequest, c1886380z4z, num, num2, config, postprocessor, controllerListener, z, priority, function1, null);
    }

    @Override // com.bytedance.android.ec.common.api.image.IECImageService
    public void bindImage(GenericDraweeView genericDraweeView, List<String> urlList, ImageRequest imageRequest, IECImageCallerContext iECImageCallerContext, Integer num, Integer num2, Bitmap.Config config, Postprocessor postprocessor, ControllerListener<? super ImageInfo> controllerListener, boolean z, Priority priority, Function1<? super DraweeController, Unit> function1) {
        C1886380z4z c1886380z4z;
        Intrinsics.checkNotNullParameter(genericDraweeView, "genericDraweeView");
        Intrinsics.checkNotNullParameter(urlList, "urlList");
        if (iECImageCallerContext instanceof C1886380z4z) {
            c1886380z4z = (C1886380z4z) iECImageCallerContext;
        } else {
            c1886380z4z = null;
        }
        ImageExtensionsKt.LJIJ(genericDraweeView, urlList, imageRequest, c1886380z4z, num, num2, config, postprocessor, controllerListener, z, priority, function1, null, null);
    }
}
