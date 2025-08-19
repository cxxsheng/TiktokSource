package X;

import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.image.EncodedImage;
import com.facebook.imagepipeline.producers.Consumer;
import com.facebook.imagepipeline.producers.ProducerContext;

/* renamed from: X.0z7O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1887870z7O implements InterfaceC1887230z6M<CloseableReference<PooledByteBuffer>> {
    public final InterfaceC1887230z6M<EncodedImage> LIZ;

    public C1887870z7O(InterfaceC1887230z6M<EncodedImage> interfaceC1887230z6M) {
        this.LIZ = interfaceC1887230z6M;
    }

    @Override // X.InterfaceC1887230z6M
    public void produceResults(final Consumer<CloseableReference<PooledByteBuffer>> consumer, ProducerContext producerContext) {
        this.LIZ.produceResults(new AbstractC1887910z7S<EncodedImage, CloseableReference<PooledByteBuffer>>(consumer) { // from class: X.0z7N
            @Override // X.AbstractC1887410z6e
            public final void onNewResultImpl(Object obj, int i) {
                EncodedImage encodedImage = (EncodedImage) obj;
                CloseableReference<PooledByteBuffer> byteBufferRef = null;
                try {
                    if (EncodedImage.isValid(encodedImage)) {
                        byteBufferRef = encodedImage.getByteBufferRef();
                    }
                    getConsumer().onNewResult(byteBufferRef, i);
                } finally {
                    CloseableReference.closeSafely(byteBufferRef);
                }
            }
        }, producerContext);
    }
}
