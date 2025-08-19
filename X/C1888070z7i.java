package X;

import android.util.Pair;
import com.facebook.imagepipeline.producers.Consumer;
import com.facebook.imagepipeline.producers.ProducerContext;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* JADX INFO: Add missing generic type declarations: [T] */
/* renamed from: X.0z7i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1888070z7i<T> extends AbstractC1887910z7S<T, T> {
    public final /* synthetic */ C1888060z7h LIZJ;

    @Override // X.AbstractC1887910z7S, X.AbstractC1887410z6e
    public final void onCancellationImpl() {
        getConsumer().onCancellation();
        LIZIZ();
    }

    public final void LIZIZ() {
        final Pair<Consumer<T>, ProducerContext> pairPoll;
        synchronized (this.LIZJ) {
            pairPoll = this.LIZJ.mPendingRequests.poll();
            if (pairPoll == null) {
                C1888060z7h c1888060z7h = this.LIZJ;
                c1888060z7h.mNumCurrentRequests--;
            }
        }
        if (pairPoll != null) {
            this.LIZJ.mExecutor.execute(new Runnable() { // from class: X.0z7j
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    C1888060z7h c1888060z7h2 = this.b.LIZJ;
                    Pair pair = pairPoll;
                    Consumer consumer = (Consumer) pair.first;
                    ProducerContext producerContext = (ProducerContext) pair.second;
                    c1888060z7h2.getClass();
                    producerContext.getListener().onProducerFinishWithSuccess(producerContext.getId(), "ThrottlingProducer", null);
                    c1888060z7h2.LIZ.produceResults(new C1888070z7i(c1888060z7h2, consumer), producerContext);
                }
            });
        }
    }

    @Override // X.AbstractC1887910z7S, X.AbstractC1887410z6e
    public final void onFailureImpl(Throwable th) {
        getConsumer().onFailure(th);
        LIZIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1888070z7i(C1888060z7h c1888060z7h, Consumer consumer) {
        super(consumer);
        this.LIZJ = c1888060z7h;
    }

    @Override // X.AbstractC1887410z6e
    public final void onNewResultImpl(T t2, int i) {
        getConsumer().onNewResult(t2, i);
        if (AbstractC1887410z6e.isLast(i)) {
            LIZIZ();
        }
    }
}
