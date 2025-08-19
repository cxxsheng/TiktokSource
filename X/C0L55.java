package X;

import com.bytedance.android.live.api.IImageModel;
import com.facebook.imagepipeline.cache.DefaultCacheKeyFactory;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.facebook.imagepipeline.request.ImageRequest;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L55, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L55 {
    public static String LIZ(IImageModel imageModel) {
        Intrinsics.checkNotNullParameter(imageModel, "imageModel");
        List<String> urls = imageModel.getUrls();
        Object obj = null;
        if (urls == null) {
            return null;
        }
        Iterator<T> it = urls.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String str = (String) next;
            Intrinsics.checkNotNull(str);
            if (ImagePipelineFactory.getInstance().getMainFileCache().hasKey(DefaultCacheKeyFactory.getInstance().getEncodedCacheKey(ImageRequest.fromUri(str), null))) {
                obj = next;
                break;
            }
        }
        return (String) obj;
    }
}
