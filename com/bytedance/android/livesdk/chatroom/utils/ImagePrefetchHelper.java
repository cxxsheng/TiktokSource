package com.bytedance.android.livesdk.chatroom.utils;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.imagepipeline.cache.DefaultCacheKeyFactory;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.facebook.imagepipeline.request.ImageRequest;

/* loaded from: classes32.dex */
public final class ImagePrefetchHelper {
    public static final ImagePrefetchHelper INSTANCE = new ImagePrefetchHelper();

    public final void tryDownloadImage(IImageModel iImageModel) {
        String uri;
        ImageRequest imageRequest;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[smoothEnterRoom] try download ");
        String uri2 = null;
        if (iImageModel != null) {
            uri = iImageModel.getUri();
        } else {
            uri = null;
        }
        sb.append(uri);
        ALogger.i("ImagePrefetchHelper", StringBuilderCache.release(sb));
        ImageRequest[] imageRequestArrLIZIZ = LiveImageUtils.LIZIZ(-1, iImageModel);
        if (imageRequestArrLIZIZ != null) {
            for (ImageRequest imageRequest2 : imageRequestArrLIZIZ) {
                if (ImagePipelineFactory.getInstance().getMainFileCache().hasKey(DefaultCacheKeyFactory.getInstance().getEncodedCacheKey(imageRequest2, null))) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[smoothEnterRoom] ");
                    if (iImageModel != null) {
                        uri2 = iImageModel.getUri();
                    }
                    sb2.append(uri2);
                    sb2.append(" has downloaded");
                    ALogger.i("ImagePrefetchHelper", StringBuilderCache.release(sb2));
                    return;
                }
            }
        }
        ImageRequest[] imageRequestArrLIZIZ2 = LiveImageUtils.LIZIZ(-1, iImageModel);
        if (imageRequestArrLIZIZ2 != null && (imageRequest = imageRequestArrLIZIZ2[0]) != null) {
            ImagePipelineFactory.getInstance().getImagePipeline().prefetchToDiskCache(imageRequest, null);
        }
    }
}
