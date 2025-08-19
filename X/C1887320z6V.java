package X;

import com.facebook.common.internal.Preconditions;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.producers.Consumer;
import com.facebook.imagepipeline.producers.ProducerContext;
import com.facebook.imagepipeline.producers.ProducerListener;
import com.facebook.imagepipeline.request.Postprocessor;
import java.util.concurrent.Executor;

/* renamed from: X.0z6V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1887320z6V implements InterfaceC1887230z6M<CloseableReference<CloseableImage>> {
    public final InterfaceC1887230z6M<CloseableReference<CloseableImage>> LIZ;
    public final PlatformBitmapFactory mBitmapFactory;
    public final Executor mExecutor;

    @Override // X.InterfaceC1887230z6M
    public void produceResults(Consumer<CloseableReference<CloseableImage>> consumer, ProducerContext producerContext) {
        Consumer<CloseableReference<CloseableImage>> c1887340z6X;
        ProducerListener listener = producerContext.getListener();
        Postprocessor postprocessor = producerContext.getImageRequest().getPostprocessor();
        final C1887210z6K c1887210z6K = new C1887210z6K(this, consumer, listener, producerContext.getId(), postprocessor, producerContext);
        if (postprocessor instanceof InterfaceC1887360z6Z) {
            c1887340z6X = new C1887340z6X(c1887210z6K, (InterfaceC1887360z6Z) postprocessor, producerContext);
        } else {
            c1887340z6X = new AbstractC1887910z7S<CloseableReference<CloseableImage>, CloseableReference<CloseableImage>>(c1887210z6K) { // from class: X.0z6W
                @Override // X.AbstractC1887410z6e
                public final void onNewResultImpl(Object obj, int i) {
                    if (!AbstractC1887410z6e.isNotLast(i)) {
                        getConsumer().onNewResult(obj, i);
                    }
                }
            };
        }
        this.LIZ.produceResults(c1887340z6X, producerContext);
    }

    public C1887320z6V(InterfaceC1887230z6M<CloseableReference<CloseableImage>> interfaceC1887230z6M, PlatformBitmapFactory platformBitmapFactory, Executor executor) {
        Preconditions.checkNotNull(interfaceC1887230z6M);
        this.LIZ = interfaceC1887230z6M;
        this.mBitmapFactory = platformBitmapFactory;
        Preconditions.checkNotNull(executor);
        this.mExecutor = executor;
    }
}
