package X;

import android.net.Uri;
import com.facebook.common.executors.UiThreadImmediateExecutorService;
import com.facebook.common.internal.Supplier;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.datasource.FirstAvailableDataSourceSupplier;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s08, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1614290s08 {
    public static final /* synthetic */ int LIZ = 0;

    public static DataSource LIZ(String imgUrl, BaseBitmapDataSubscriber baseBitmapDataSubscriber) {
        Intrinsics.checkNotNullParameter(imgUrl, "imgUrl");
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(imgUrl));
        imageRequestBuilderNewBuilderWithSource.setResizeOptions(new ResizeOptions(2560, 2560, 2560.0f));
        ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
        ArrayList arrayList = new ArrayList();
        Supplier<DataSource<CloseableReference<CloseableImage>>> dataSourceSupplier = Fresco.getImagePipeline().getDataSourceSupplier(imageRequestBuild, null, ImageRequest.RequestLevel.FULL_FETCH);
        Intrinsics.checkNotNull(dataSourceSupplier);
        arrayList.add(dataSourceSupplier);
        DataSource dataSource = FirstAvailableDataSourceSupplier.create(arrayList).get();
        dataSource.subscribe(baseBitmapDataSubscriber, UiThreadImmediateExecutorService.getInstance());
        return dataSource;
    }
}
