package X;

import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.os.CancellationSignal;
import android.util.Size;
import com.facebook.common.internal.ImmutableMap;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.bitmaps.SimpleBitmapReleaser;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import com.facebook.imagepipeline.image.ImmutableQualityInfo;
import com.facebook.imagepipeline.producers.Consumer;
import com.facebook.imagepipeline.producers.ProducerContext;
import com.facebook.imagepipeline.producers.ProducerListener;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.Executor;

/* renamed from: X.0z7k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1888090z7k implements InterfaceC1887230z6M<CloseableReference<CloseableImage>> {
    public final Executor LIZ;
    public final ContentResolver mContentResolver;

    public C1888090z7k(Executor executor, ContentResolver contentResolver) {
        this.LIZ = executor;
        this.mContentResolver = contentResolver;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0z7m, java.lang.Runnable] */
    @Override // X.InterfaceC1887230z6M
    public void produceResults(final Consumer<CloseableReference<CloseableImage>> consumer, ProducerContext producerContext) {
        final ProducerListener listener = producerContext.getListener();
        final String id = producerContext.getId();
        final ImageRequest imageRequest = producerContext.getImageRequest();
        final CancellationSignal cancellationSignal = new CancellationSignal();
        final ?? r1 = new AbstractC1888120z7n<CloseableReference<CloseableImage>>(consumer, listener, id) { // from class: X.0z7m
            public CallbackRunnable _d_p;

            @Override // X.AbstractC1888120z7n, X.AbstractRunnableC1238520iE3
            public final void LIZJ() {
                super.LIZJ();
                cancellationSignal.cancel();
            }

            @Override // X.AbstractRunnableC1238520iE3
            public final Object LIZIZ() throws IOException {
                Bitmap bitmapLoadThumbnail = this.j.mContentResolver.loadThumbnail(imageRequest.getSourceUri(), new Size(imageRequest.getPreferredWidth(), imageRequest.getPreferredHeight()), cancellationSignal);
                if (bitmapLoadThumbnail == null) {
                    return null;
                }
                return CloseableReference.of(new CloseableStaticBitmap(bitmapLoadThumbnail, SimpleBitmapReleaser.getInstance(), ImmutableQualityInfo.FULL_QUALITY, 0));
            }

            @Override // X.AbstractRunnableC1238520iE3
            public final void LIZ(Object obj) {
                CloseableReference.closeSafely((CloseableReference<?>) obj);
            }

            @Override // X.AbstractC1888120z7n, X.AbstractRunnableC1238520iE3
            public final void LIZLLL(Exception exc) {
                super.LIZLLL(exc);
                listener.onUltimateProducerReached(id, "LocalThumbnailBitmapProducer", false);
            }

            @Override // X.AbstractC1888120z7n
            public final Map LJI(CloseableReference<CloseableImage> closeableReference) {
                boolean z;
                if (closeableReference != null) {
                    z = true;
                } else {
                    z = false;
                }
                return ImmutableMap.of("createdThumbnail", String.valueOf(z));
            }

            @Override // X.AbstractC1888120z7n, X.AbstractRunnableC1238520iE3
            public final void LJ(Object obj) {
                boolean z;
                super.LJ(obj);
                ProducerListener producerListener = listener;
                String str = id;
                if (obj != null) {
                    z = true;
                } else {
                    z = false;
                }
                producerListener.onUltimateProducerReached(str, "LocalThumbnailBitmapProducer", z);
            }
        };
        producerContext.addCallbacks(new C1887250z6O() { // from class: X.0z7l
            @Override // X.InterfaceC1885640z3n
            public void onCancellationRequested() {
                r1.cancel();
            }
        });
        this.LIZ.execute(r1);
    }
}
