package X;

import com.facebook.imagepipeline.producers.Consumer;

/* renamed from: X.0z7S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public abstract class AbstractC1887910z7S<I, O> extends AbstractC1887410z6e<I> {
    public final Consumer<O> LIZIZ;

    public Consumer<O> getConsumer() {
        return this.LIZIZ;
    }

    @Override // X.AbstractC1887410z6e
    public void onCancellationImpl() {
        this.LIZIZ.onCancellation();
    }

    public AbstractC1887910z7S(Consumer<O> consumer) {
        this.LIZIZ = consumer;
    }

    @Override // X.AbstractC1887410z6e
    public void LIZ(float f) {
        this.LIZIZ.onProgressUpdate(f);
    }

    @Override // X.AbstractC1887410z6e
    public void onFailureImpl(Throwable th) {
        this.LIZIZ.onFailure(th);
    }
}
