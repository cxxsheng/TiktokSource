package X;

import android.util.Pair;
import com.facebook.common.internal.Preconditions;
import com.facebook.imagepipeline.producers.Consumer;
import com.facebook.imagepipeline.producers.ProducerContext;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;

/* renamed from: X.0z7h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1888060z7h<T> implements InterfaceC1887230z6M<T> {
    public final InterfaceC1887230z6M<T> LIZ;
    public final int LIZIZ;
    public final Executor mExecutor;
    public int mNumCurrentRequests;
    public final ConcurrentLinkedQueue<Pair<Consumer<T>, ProducerContext>> mPendingRequests;

    @Override // X.InterfaceC1887230z6M
    public void produceResults(Consumer<T> consumer, ProducerContext producerContext) {
        boolean z;
        producerContext.getListener().onProducerStart(producerContext.getId(), "ThrottlingProducer");
        synchronized (this) {
            int i = this.mNumCurrentRequests;
            z = true;
            if (i >= this.LIZIZ) {
                this.mPendingRequests.add(Pair.create(consumer, producerContext));
            } else {
                this.mNumCurrentRequests = i + 1;
                z = false;
            }
        }
        if (!z) {
            producerContext.getListener().onProducerFinishWithSuccess(producerContext.getId(), "ThrottlingProducer", null);
            this.LIZ.produceResults(new C1888070z7i(this, consumer), producerContext);
        }
    }

    public C1888060z7h(int i, Executor executor, InterfaceC1887230z6M<T> interfaceC1887230z6M) {
        this.LIZIZ = i;
        Preconditions.checkNotNull(executor);
        this.mExecutor = executor;
        Preconditions.checkNotNull(interfaceC1887230z6M);
        this.LIZ = interfaceC1887230z6M;
        this.mPendingRequests = new ConcurrentLinkedQueue<>();
        this.mNumCurrentRequests = 0;
    }
}
