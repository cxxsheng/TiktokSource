package X;

import android.graphics.Bitmap;
import android.net.Uri;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qb3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C677500Qb3 {
    public static ImageRequest LIZ(String url, ResizeOptions resizeOptions, Priority priority, Bitmap.Config config, int i) {
        if ((i & 2) != 0) {
            resizeOptions = null;
        }
        if ((i & 4) != 0) {
            priority = Priority.MEDIUM;
        }
        if ((i & 16) != 0) {
            config = Bitmap.Config.ARGB_8888;
        }
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(priority, "priority");
        ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
        imageDecodeOptionsBuilder.setBitmapConfig(config);
        imageDecodeOptionsBuilder.setPreDecodeFrameCount(1);
        imageDecodeOptionsBuilder.setDecodeAllFrames(false);
        ImageDecodeOptions imageDecodeOptions = new ImageDecodeOptions(imageDecodeOptionsBuilder);
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(url));
        imageRequestBuilderNewBuilderWithSource.setRequestPriority(priority);
        imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageDecodeOptions);
        if (resizeOptions != null) {
            imageRequestBuilderNewBuilderWithSource.setResizeOptions(resizeOptions);
        }
        ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
        Intrinsics.checkNotNullExpressionValue(imageRequestBuild, "build(...)");
        return imageRequestBuild;
    }
}
