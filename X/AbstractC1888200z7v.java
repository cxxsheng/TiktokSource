package X;

import com.facebook.common.internal.Closeables;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.image.EncodedImage;
import com.facebook.imagepipeline.producers.Consumer;
import com.facebook.imagepipeline.producers.ProducerContext;
import com.facebook.imagepipeline.producers.ProducerListener;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Executor;

/* renamed from: X.0z7v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public abstract class AbstractC1888200z7v implements InterfaceC1887230z6M<EncodedImage> {
    public final Executor LIZ;
    public final InterfaceC1888230z7y LIZIZ;

    public abstract EncodedImage LIZIZ(ImageRequest imageRequest);

    public abstract String LIZJ();

    public AbstractC1888200z7v(Executor executor, InterfaceC1888230z7y interfaceC1888230z7y) {
        this.LIZ = executor;
        this.LIZIZ = interfaceC1888230z7y;
    }

    public final EncodedImage LIZ(int i, InputStream inputStream) {
        CloseableReference closeableReferenceOf = null;
        try {
            if (i <= 0) {
                closeableReferenceOf = CloseableReference.of(this.LIZIZ.newByteBuffer(inputStream));
            } else {
                closeableReferenceOf = CloseableReference.of(this.LIZIZ.newByteBuffer(inputStream, i));
            }
            return new EncodedImage((CloseableReference<PooledByteBuffer>) closeableReferenceOf);
        } finally {
            Closeables.closeQuietly(inputStream);
            CloseableReference.closeSafely((CloseableReference<?>) closeableReferenceOf);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0z7u, java.lang.Runnable] */
    @Override // X.InterfaceC1887230z6M
    public void produceResults(final Consumer<EncodedImage> consumer, ProducerContext producerContext) {
        final ProducerListener listener = producerContext.getListener();
        final String id = producerContext.getId();
        final ImageRequest imageRequest = producerContext.getImageRequest();
        final String strLIZJ = LIZJ();
        final ?? r1 = new AbstractC1888120z7n<EncodedImage>(consumer, listener, strLIZJ, id) { // from class: X.0z7u
            public CallbackRunnable _d_p;

            @Override // X.AbstractRunnableC1238520iE3
            public final Object LIZIZ() throws IOException {
                EncodedImage encodedImageLIZIZ = this.i.LIZIZ(imageRequest);
                if (encodedImageLIZIZ == null) {
                    listener.onUltimateProducerReached(id, this.i.LIZJ(), false);
                    return null;
                }
                encodedImageLIZIZ.parseMetaData();
                listener.onUltimateProducerReached(id, this.i.LIZJ(), true);
                return encodedImageLIZIZ;
            }

            @Override // X.AbstractRunnableC1238520iE3
            public final void LIZ(Object obj) {
                EncodedImage.closeSafely((EncodedImage) obj);
            }
        };
        producerContext.addCallbacks(new C1887250z6O() { // from class: X.0z7w
            @Override // X.InterfaceC1885640z3n
            public void onCancellationRequested() {
                r1.cancel();
            }
        });
        this.LIZ.execute(r1);
    }
}
