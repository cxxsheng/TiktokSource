package X;

import android.graphics.Bitmap;
import android.net.Uri;
import androidx.core.util.Consumer;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.common.executors.CallerThreadExecutor;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.core.ImagePipeline;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.ImageRequest;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s2l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1615920s2l {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String str) {
        if (str != null && str.length() != 0) {
            Uri uri = Uri.parse(str);
            if (uri != null && Fresco.getImagePipeline().isInBitmapMemoryCache(uri)) {
                return;
            }
            ImageRequest imageRequestFromUri = ImageRequest.fromUri(uri);
            Intrinsics.checkNotNullExpressionValue(imageRequestFromUri, "fromUri(...)");
            ImagePipeline imagePipeline = ImagePipelineFactory.getInstance().getImagePipeline();
            Intrinsics.checkNotNullExpressionValue(imagePipeline, "getImagePipeline(...)");
            imagePipeline.prefetchToBitmapCache(imageRequestFromUri, null);
        }
    }

    public static void LIZ(LifecycleOwner lifecycleOwner, String str, final C1066550dkg consumer, final C1066540dkf errorConsumer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        Intrinsics.checkNotNullParameter(errorConsumer, "errorConsumer");
        if (str.length() == 0) {
            return;
        }
        Uri uri = Uri.parse(str);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        ImageRequest imageRequestFromUri = ImageRequest.fromUri(uri);
        Intrinsics.checkNotNullExpressionValue(imageRequestFromUri, "fromUri(...)");
        ImagePipeline imagePipeline = ImagePipelineFactory.getInstance().getImagePipeline();
        Intrinsics.checkNotNullExpressionValue(imagePipeline, "getImagePipeline(...)");
        DataSource<CloseableReference<CloseableImage>> dataSourceFetchDecodedImage = imagePipeline.fetchDecodedImage(imageRequestFromUri, null);
        dataSourceFetchDecodedImage.subscribe(new BaseBitmapDataSubscriber() { // from class: X.0s2k
            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                Throwable failureCause;
                Consumer<Throwable> consumer2 = errorConsumer;
                if (dataSource != null) {
                    failureCause = dataSource.getFailureCause();
                } else {
                    failureCause = null;
                }
                consumer2.accept(failureCause);
                if (dataSource != null) {
                    dataSource.close();
                }
            }

            @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
            public final void onNewResultImpl(Bitmap bitmap) {
                Bitmap bitmapCopy;
                if (bitmap != null) {
                    bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, bitmap.isMutable());
                } else {
                    bitmapCopy = null;
                }
                consumer.accept(bitmapCopy);
            }
        }, CallerThreadExecutor.getInstance());
        C895003Uz.LIZIZ(lifecycleOwner, new ALambdaS863S0100000_32(dataSourceFetchDecodedImage, (DataSource<CloseableReference<CloseableImage>>) 383));
    }
}
