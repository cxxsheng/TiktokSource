package X;

import X.C1631530sRw;
import X.InterfaceC1606760rnz;
import Y.AConsumerS119S0100000_32;
import Y.AFunctionS464S0100000_32;
import android.net.Uri;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.facebook.common.executors.UiThreadImmediateExecutorService;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.BaseDataSubscriber;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS1S0400001_32;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rnx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1606740rnx {
    public static void LIZ(final DmtTextView dmtTextView, String url, final InterfaceC1606760rnz interfaceC1606760rnz) {
        Intrinsics.checkNotNullParameter(url, "url");
        final C1606750rny c1606750rny = new C1606750rny();
        if (url.length() != 0) {
            c1606750rny.LIZIZ = url;
            final float f = 0.0f;
            Fresco.getImagePipeline().fetchEncodedImage(ImageRequestBuilder.newBuilderWithSource(Uri.parse(url)).build(), null).subscribe(new BaseDataSubscriber<CloseableReference<PooledByteBuffer>>() { // from class: com.ss.android.ugc.aweme.discover.commodity.util.ninepatch.ResizableImageLoader$loadResizableImage$2
                @Override // com.facebook.datasource.BaseDataSubscriber
                public final void onFailureImpl(DataSource<CloseableReference<PooledByteBuffer>> dataSource) {
                    c1606750rny.LIZ("dataSource  onFailureImpl");
                    InterfaceC1606760rnz interfaceC1606760rnz2 = interfaceC1606760rnz;
                    if (interfaceC1606760rnz2 != null) {
                        interfaceC1606760rnz2.onFail();
                    }
                }

                @Override // com.facebook.datasource.BaseDataSubscriber
                public final void onNewResultImpl(DataSource<CloseableReference<PooledByteBuffer>> dataSource) {
                    CloseableReference<PooledByteBuffer> result;
                    if (dataSource != null && dataSource.isFinished() && dataSource.getResult() != null && (result = dataSource.getResult()) != null && result.get() != null) {
                        CloseableReference<PooledByteBuffer> result2 = dataSource.getResult();
                        Intrinsics.checkNotNull(result2);
                        Observable.just(result2.get()).subscribeOn(Schedulers.io()).map(new AFunctionS464S0100000_32((Function1) AFLambdaS365S0000000_12.get$arr$(236), 54)).compose(new C1631530sRw()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS1S0400001_32(c1606750rny, dmtTextView, f, this, interfaceC1606760rnz, 1), 435), new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(c1606750rny, interfaceC1606760rnz, 264), 435));
                    }
                }
            }, UiThreadImmediateExecutorService.getInstance());
        }
    }
}
