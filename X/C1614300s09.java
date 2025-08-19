package X;

import android.graphics.Bitmap;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.gift.util.GiftImageLoader;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.datasource.FirstAvailableDataSourceSupplier;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.ImageRequest;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s09, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1614300s09<T> implements SingleOnSubscribe {
    public final /* synthetic */ IImageModel LIZ;
    public final /* synthetic */ ResizeOptions LIZIZ;
    public final /* synthetic */ String LIZJ;

    public C1614300s09(IImageModel iImageModel, ResizeOptions resizeOptions, String str) {
        this.LIZ = iImageModel;
        this.LIZIZ = resizeOptions;
        this.LIZJ = str;
    }

    @Override // io.reactivex.SingleOnSubscribe
    public final void subscribe(final SingleEmitter<Bitmap> it) {
        DataSource<T> dataSource;
        Intrinsics.checkNotNullParameter(it, "it");
        GiftImageLoader giftImageLoader = GiftImageLoader.LIZ;
        IImageModel iImageModel = this.LIZ;
        ResizeOptions resizeOptions = this.LIZIZ;
        String callerContext = this.LIZJ;
        giftImageLoader.getClass();
        Intrinsics.checkNotNullParameter(callerContext, "callerContext");
        List listLIZJ = GiftImageLoader.LIZJ(iImageModel, resizeOptions, null);
        if (!listLIZJ.isEmpty()) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZJ, 10));
            Iterator<T> it2 = listLIZJ.iterator();
            while (it2.hasNext()) {
                arrayList.add(Fresco.getImagePipeline().getDataSourceSupplier((ImageRequest) it2.next(), callerContext, ImageRequest.RequestLevel.FULL_FETCH));
            }
            if (!arrayList.isEmpty() && (dataSource = FirstAvailableDataSourceSupplier.create(arrayList).get()) != null) {
                final IImageModel iImageModel2 = this.LIZ;
                dataSource.subscribe(new BaseBitmapDataSubscriber() { // from class: X.0LEy
                    @Override // com.facebook.datasource.BaseDataSubscriber
                    public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource2) {
                        Intrinsics.checkNotNullParameter(dataSource2, "dataSource");
                        if (!it.isDisposed()) {
                            SingleEmitter<Bitmap> singleEmitter = it;
                            Throwable failureCause = dataSource2.getFailureCause();
                            if (failureCause == null) {
                                failureCause = new IllegalStateException("load failed");
                            }
                            singleEmitter.onError(failureCause);
                        }
                    }

                    @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
                    public final void onNewResultImpl(Bitmap bitmap) {
                        if (!it.isDisposed()) {
                            if (bitmap == null) {
                                SingleEmitter<Bitmap> singleEmitter = it;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("No bitmap loaded for imageModel: ");
                                sb.append(iImageModel2);
                                singleEmitter.onError(new IllegalStateException(StringBuilderCache.release(sb)));
                                return;
                            }
                            Bitmap.Config config = bitmap.getConfig();
                            if (config == null) {
                                config = Bitmap.Config.ARGB_8888;
                            }
                            it.onSuccess(bitmap.copy(config, false));
                        }
                    }

                    @Override // com.facebook.datasource.BaseDataSubscriber, com.facebook.datasource.DataSubscriber
                    public final void onProgressUpdate(DataSource<CloseableReference<CloseableImage>> dataSource2) {
                        Float fValueOf;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("loadFirstAvailableImageBitmap onProgressUpdate, progress=");
                        if (dataSource2 != null) {
                            fValueOf = Float.valueOf(dataSource2.getProgress());
                        } else {
                            fValueOf = null;
                        }
                        sb.append(fValueOf);
                        ALogger.d("GiftImageLoader", StringBuilderCache.release(sb));
                    }
                }, TTExecutors.getNormalExecutor());
                ALogger.d("GiftImageLoader", "loadFirstAvailableImageBitmap subscribe");
                return;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Cannot build requests from imageModel: ");
        sb.append(this.LIZ);
        it.onError(new IllegalArgumentException(StringBuilderCache.release(sb)));
    }
}
