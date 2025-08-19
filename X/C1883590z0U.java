package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.utils.LoadParams;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0z0U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1883590z0U {
    public static void LIZIZ(LoadParams loadParams) {
        boolean z;
        if (loadParams != null && loadParams.LIZ != null && Fresco.hasBeenInitialized()) {
            UrlModel urlModel = loadParams.LIZIZ;
            String str = loadParams.LIZJ;
            if (urlModel != null && urlModel.getUrlList() != null && !urlModel.getUrlList().isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            String str2 = "";
            if (z) {
                ArrayList arrayList = new ArrayList();
                List<String> urlList = urlModel.getUrlList();
                if (urlList != null && !urlList.isEmpty()) {
                    for (int i = 0; i < urlList.size(); i++) {
                        arrayList.add(LIZ(urlModel.getUrlList().get(i), loadParams));
                    }
                }
                ImageRequest[] imageRequestArr = (ImageRequest[]) arrayList.toArray(new ImageRequest[arrayList.size()]);
                if (imageRequestArr.length == 0) {
                    return;
                }
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(loadParams.LIZ.getController());
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(imageRequestArr);
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(loadParams.LJI);
                String str3 = loadParams.LJIIJ;
                if (str3 != null) {
                    str2 = str3;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str2);
                sb.append("%%from=emoji");
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setCallerContext((Object) StringBuilderCache.release(sb));
                BaseControllerListener<ImageInfo> baseControllerListener = loadParams.LJIIL;
                if (baseControllerListener != null) {
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(baseControllerListener);
                }
                loadParams.LIZ.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
                return;
            }
            if (!TextUtils.isEmpty(str)) {
                ImageRequest imageRequestLIZ = LIZ(str, loadParams);
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder2 = Fresco.newDraweeControllerBuilder();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setOldController(loadParams.LIZ.getController());
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setImageRequest(imageRequestLIZ);
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setAutoPlayAnimations(loadParams.LJI);
                String str4 = loadParams.LJIIJ;
                if (str4 != null) {
                    str2 = str4;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str2);
                sb2.append("%%from=emoji");
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setCallerContext((Object) StringBuilderCache.release(sb2));
                BaseControllerListener<ImageInfo> baseControllerListener2 = loadParams.LJIIL;
                if (baseControllerListener2 != null) {
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setControllerListener(baseControllerListener2);
                }
                loadParams.LIZ.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.build());
                return;
            }
            Integer num = loadParams.LJIIIZ;
            if (num != null) {
                loadParams.LIZ.setImageURI(ImageRequestBuilder.newBuilderWithResourceId(num.intValue()).build().getSourceUri());
            }
        }
    }

    public static ImageRequest LIZ(String str, LoadParams loadParams) {
        int i;
        ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
        imageDecodeOptionsBuilder.setBitmapConfig(loadParams.LJIIIIZZ);
        imageDecodeOptionsBuilder.setPreDecodeFrameCount(1);
        imageDecodeOptionsBuilder.setDecodeAllFrames(false);
        ImageDecodeOptions imageDecodeOptions = new ImageDecodeOptions(imageDecodeOptionsBuilder);
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
        imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageDecodeOptions);
        int i2 = loadParams.LIZLLL;
        if (i2 > 0 && (i = loadParams.LJ) > 0) {
            imageRequestBuilderNewBuilderWithSource.setResizeOptions(new ResizeOptions(i2, i));
        }
        imageRequestBuilderNewBuilderWithSource.setRequestListener(loadParams.LJFF);
        if (loadParams.LJIILLIIL) {
            imageRequestBuilderNewBuilderWithSource.setCacheChoice(ImageRequest.CacheChoice.CUSTOM);
            imageRequestBuilderNewBuilderWithSource.setCustomCacheName("im_fresco_cache");
        } else {
            imageRequestBuilderNewBuilderWithSource.setCacheChoice(ImageRequest.CacheChoice.DEFAULT);
        }
        Priority priority = loadParams.LJIILIIL;
        if (priority != null) {
            imageRequestBuilderNewBuilderWithSource.setRequestPriority(priority);
        }
        return imageRequestBuilderNewBuilderWithSource.build();
    }
}
