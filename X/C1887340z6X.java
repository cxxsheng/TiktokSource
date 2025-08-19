package X;

import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.producers.ProducerContext;

/* renamed from: X.0z6X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1887340z6X extends AbstractC1887910z7S<CloseableReference<CloseableImage>, CloseableReference<CloseableImage>> implements InterfaceC1887370z6a {
    public boolean LIZJ;
    public CloseableReference<CloseableImage> LIZLLL;

    @Override // X.AbstractC1887910z7S, X.AbstractC1887410z6e
    public final void onCancellationImpl() {
        if (close()) {
            getConsumer().onCancellation();
        }
    }

    public boolean close() {
        synchronized (this) {
            if (this.LIZJ) {
                return false;
            }
            CloseableReference<CloseableImage> closeableReference = this.LIZLLL;
            this.LIZLLL = null;
            this.LIZJ = true;
            CloseableReference.closeSafely(closeableReference);
            return true;
        }
    }

    public final void LIZIZ() {
        synchronized (this) {
            if (this.LIZJ) {
                return;
            }
            CloseableReference<CloseableImage> closeableReferenceCloneOrNull = CloseableReference.cloneOrNull(this.LIZLLL);
            try {
                getConsumer().onNewResult(closeableReferenceCloneOrNull, 0);
            } finally {
                CloseableReference.closeSafely(closeableReferenceCloneOrNull);
            }
        }
    }

    @Override // X.AbstractC1887910z7S, X.AbstractC1887410z6e
    public final void onFailureImpl(Throwable th) {
        if (close()) {
            getConsumer().onFailure(th);
        }
    }

    @Override // X.AbstractC1887410z6e
    public final void onNewResultImpl(Object obj, int i) {
        CloseableReference closeableReference = (CloseableReference) obj;
        if (!AbstractC1887410z6e.isNotLast(i)) {
            synchronized (this) {
                if (!this.LIZJ) {
                    CloseableReference<CloseableImage> closeableReference2 = this.LIZLLL;
                    this.LIZLLL = CloseableReference.cloneOrNull(closeableReference);
                    CloseableReference.closeSafely(closeableReference2);
                }
            }
            LIZIZ();
        }
    }

    public C1887340z6X(C1887210z6K c1887210z6K, InterfaceC1887360z6Z interfaceC1887360z6Z, ProducerContext producerContext) {
        super(c1887210z6K);
        interfaceC1887360z6Z.setCallback(this);
        producerContext.addCallbacks(new C1887250z6O() { // from class: X.0z6Y
            @Override // X.InterfaceC1885640z3n
            public void onCancellationRequested() {
                if (this.LIZ.close()) {
                    this.LIZ.getConsumer().onCancellation();
                }
            }
        });
    }
}
