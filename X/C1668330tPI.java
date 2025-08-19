package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.facebook.imagepipeline.cache.DefaultCacheKeyFactory;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.facebook.imagepipeline.request.ImageRequest;
import java.util.LinkedHashSet;

/* renamed from: X.0tPI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1668330tPI {
    public static final LinkedHashSet<String> LIZ = new LinkedHashSet<>();

    public static void LIZIZ(Context context, Uri uri) {
        if (uri == null) {
            return;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLIZJ = Lighten.LIZJ(uri);
        lightenImageRequestBuilderLIZJ.with(context);
        lightenImageRequestBuilderLIZJ.bitmapConfig(Bitmap.Config.ARGB_8888);
        lightenImageRequestBuilderLIZJ.LJJJJZI = true;
        lightenImageRequestBuilderLIZJ.LIZ();
        lightenImageRequestBuilderLIZJ.loadBitmap(new DummyImageLoadListener() { // from class: X.0tPJ
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th) {
            }
        });
    }

    public static boolean LIZ(Context context, Uri uri) {
        if (context == null || uri == null) {
            return false;
        }
        LinkedHashSet<String> linkedHashSet = LIZ;
        if (linkedHashSet.contains(uri.toString())) {
            return true;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLIZJ = Lighten.LIZJ(uri);
        lightenImageRequestBuilderLIZJ.with(context);
        lightenImageRequestBuilderLIZJ.bitmapConfig(Bitmap.Config.ARGB_8888);
        lightenImageRequestBuilderLIZJ.LIZ();
        boolean zHasKey = ImagePipelineFactory.getInstance().getMainFileCache().hasKey(DefaultCacheKeyFactory.getInstance().getEncodedCacheKey(ImageRequest.fromUri(uri), null));
        if (zHasKey) {
            linkedHashSet.add(uri.toString());
        }
        return zHasKey;
    }
}
