package X;

import com.facebook.common.internal.ImmutableMap;
import com.facebook.common.internal.Preconditions;
import com.facebook.imagepipeline.producers.Consumer;
import com.facebook.imagepipeline.producers.ProducerContext;
import com.facebook.imagepipeline.producers.ProducerListener;
import com.facebook.imagepipeline.producers.ThreadHandoffProducerQueue;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;

/* renamed from: X.0z7q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1888150z7q<T> implements InterfaceC1887230z6M<T> {
    public final InterfaceC1887230z6M<T> mInputProducer;
    public final ThreadHandoffProducerQueue mThreadHandoffProducerQueue;

    public C1888150z7q(InterfaceC1887230z6M<T> interfaceC1887230z6M, ThreadHandoffProducerQueue threadHandoffProducerQueue) {
        Preconditions.checkNotNull(interfaceC1887230z6M);
        this.mInputProducer = interfaceC1887230z6M;
        this.mThreadHandoffProducerQueue = threadHandoffProducerQueue;
    }

    @Override // X.InterfaceC1887230z6M
    public void produceResults(final Consumer<T> consumer, final ProducerContext producerContext) {
        final ProducerListener listener = producerContext.getListener();
        final String id = producerContext.getId();
        final AbstractC1888160z7r<T> abstractC1888160z7r = new AbstractC1888160z7r<T>(consumer, listener, id) { // from class: X.0z7p
            public CallbackRunnable _d_p;

            @Override // X.AbstractRunnableC1238520iE3
            public final void LIZ(T t2) {
            }

            @Override // X.AbstractRunnableC1238520iE3
            public final T LIZIZ() {
                return null;
            }

            @Override // X.AbstractC1888120z7n
            public final Map LJFF() {
                long pendingTime = getPendingTime();
                if (pendingTime > 0) {
                    return ImmutableMap.of("pendingTime", String.valueOf(pendingTime));
                }
                return null;
            }

            @Override // X.AbstractC1888120z7n
            public final Map<String, String> LJI(T t2) {
                long pendingTime = getPendingTime();
                if (pendingTime > 0) {
                    return ImmutableMap.of("pendingTime", String.valueOf(pendingTime));
                }
                return null;
            }

            @Override // X.AbstractC1888120z7n, X.AbstractRunnableC1238520iE3
            public final void LJ(T t2) {
                Map<String, String> mapLJI;
                ProducerListener producerListener = listener;
                String str = id;
                if (producerListener.requiresExtraMap(str)) {
                    mapLJI = LJI(t2);
                } else {
                    mapLJI = null;
                }
                producerListener.onProducerFinishWithSuccess(str, "BackgroundThreadHandoffProducer", mapLJI);
                this.l.mInputProducer.produceResults(consumer, producerContext);
            }
        };
        producerContext.addCallbacks(new C1887250z6O() { // from class: X.0z7s
            @Override // X.InterfaceC1885640z3n
            public void onCancellationRequested() {
                abstractC1888160z7r.cancel();
                this.LIZIZ.mThreadHandoffProducerQueue.remove(abstractC1888160z7r);
            }
        });
        this.mThreadHandoffProducerQueue.addToQueueOrExecute(abstractC1888160z7r);
    }
}
