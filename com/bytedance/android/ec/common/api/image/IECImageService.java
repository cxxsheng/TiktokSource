package com.bytedance.android.ec.common.api.image;

import android.content.Context;
import android.graphics.Bitmap;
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
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes53.dex */
public interface IECImageService {
    void bindCallerContext(GenericDraweeView genericDraweeView, IECImageCallerContext iECImageCallerContext);

    void bindImage(GenericDraweeView genericDraweeView, String str, ImageRequest imageRequest, IECImageCallerContext iECImageCallerContext, Integer num, Integer num2, Bitmap.Config config, Postprocessor postprocessor, ControllerListener<? super ImageInfo> controllerListener, boolean z, Priority priority, Function1<? super DraweeController, Unit> function1);

    void bindImage(GenericDraweeView genericDraweeView, List<String> list, ImageRequest imageRequest, IECImageCallerContext iECImageCallerContext, Integer num, Integer num2, Bitmap.Config config, Postprocessor postprocessor, ControllerListener<? super ImageInfo> controllerListener, boolean z, Priority priority, Function1<? super DraweeController, Unit> function1);

    void fetchImage(String str, IECImageCallerContext iECImageCallerContext, Integer num, Integer num2, Postprocessor postprocessor, Function1<? super Bitmap, Unit> function1);

    void fetchImage(List<String> list, IECImageCallerContext iECImageCallerContext, Integer num, Integer num2, Postprocessor postprocessor, Function1<? super Bitmap, Unit> function1);

    void fetchImageByUrl(ECUrlModel eCUrlModel, Function1<? super Bitmap, Unit> function1);

    IECImageCallerContext generateCallerContext(String str, String str2);

    IECImageCallerContext getCallerContext(Context context);

    IECImageCallerContext getCallerContext(String str);

    void prefetchImageToCache(String str, IECImageCallerContext iECImageCallerContext, Integer num, Integer num2, Priority priority, RequestListener requestListener, Postprocessor postprocessor, boolean z);

    void registerCallerContext(Context context, IECImageCallerContext iECImageCallerContext);

    void registerCallerContext(String str, IECImageCallerContext iECImageCallerContext);

    IECImageCallerContext unregisterCallerContext(Context context);

    IECImageCallerContext unregisterCallerContext(String str);
}
