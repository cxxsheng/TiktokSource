package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.imagepipeline.cache.DefaultCacheKeyFactory;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.facebook.imagepipeline.request.ImageRequest;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0z40, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1885770z40 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(IImageModel imageModel) {
        ImageRequest imageRequest;
        Intrinsics.checkNotNullParameter(imageModel, "imageModel");
        ImageRequest[] imageRequestArrLIZIZ = LiveImageUtils.LIZIZ(-1, imageModel);
        if (imageRequestArrLIZIZ != null) {
            for (ImageRequest imageRequest2 : imageRequestArrLIZIZ) {
                if (ImagePipelineFactory.getInstance().getMainFileCache().hasKey(DefaultCacheKeyFactory.getInstance().getEncodedCacheKey(imageRequest2, null))) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(imageModel.getUri());
                    sb.append(" has downloaded");
                    ALogger.i("interact_emoji", StringBuilderCache.release(sb));
                    return;
                }
            }
        }
        ImageRequest[] imageRequestArrLIZIZ2 = LiveImageUtils.LIZIZ(-1, imageModel);
        if (imageRequestArrLIZIZ2 != null && (imageRequest = imageRequestArrLIZIZ2[0]) != null) {
            ImagePipelineFactory.getInstance().getImagePipeline().prefetchToDiskCache(imageRequest, null);
        }
    }
}
