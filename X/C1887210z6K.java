package X;

import com.facebook.common.internal.Preconditions;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import com.facebook.imagepipeline.producers.Consumer;
import com.facebook.imagepipeline.producers.ProducerContext;
import com.facebook.imagepipeline.producers.ProducerListener;
import com.facebook.imagepipeline.request.Postprocessor;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0z6K, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1887210z6K extends AbstractC1887910z7S<CloseableReference<CloseableImage>, CloseableReference<CloseableImage>> {
    public final ProducerListener LIZJ;
    public final String LIZLLL;
    public final Postprocessor LJ;
    public final ProducerContext LJFF;
    public boolean LJI;
    public boolean LJII;
    public final /* synthetic */ C1887320z6V LJIIIIZZ;
    public boolean mIsDirty;
    public CloseableReference<CloseableImage> mSourceImageRef;
    public int mStatus;

    @Override // X.AbstractC1887910z7S, X.AbstractC1887410z6e
    public final void onCancellationImpl() {
        maybeNotifyOnCancellation();
    }

    public void maybeNotifyOnCancellation() {
        if (close()) {
            getConsumer().onCancellation();
        }
    }

    public final synchronized boolean LJ() {
        if (!this.LJI && this.mIsDirty && !this.LJII && CloseableReference.isValid(this.mSourceImageRef)) {
            this.LJII = true;
            return true;
        }
        return false;
    }

    public final boolean close() {
        synchronized (this) {
            if (this.LJI) {
                return false;
            }
            CloseableReference<CloseableImage> closeableReference = this.mSourceImageRef;
            this.mSourceImageRef = null;
            this.LJI = true;
            CloseableReference.closeSafely(closeableReference);
            return true;
        }
    }

    public void clearRunningAndStartIfDirty() {
        boolean zLJ;
        synchronized (this) {
            this.LJII = false;
            zLJ = LJ();
        }
        if (zLJ) {
            this.LJIIIIZZ.mExecutor.execute(new C1887220z6L(this, Priority.getIntPriorityValue(this.LJFF.getPriority())));
        }
    }

    @Override // X.AbstractC1887910z7S, X.AbstractC1887410z6e
    public final void onFailureImpl(Throwable th) {
        if (close()) {
            getConsumer().onFailure(th);
        }
    }

    public final void LIZJ(int i, CloseableReference closeableReference) {
        boolean z;
        if (!AbstractC1887410z6e.isLast(i)) {
            synchronized (this) {
                z = this.LJI;
            }
            if (z) {
                return;
            }
        } else if (!close()) {
            return;
        }
        getConsumer().onNewResult(closeableReference, i);
    }

    @Override // X.AbstractC1887410z6e
    public final void onNewResultImpl(Object obj, int i) {
        CloseableReference closeableReference = (CloseableReference) obj;
        if (!CloseableReference.isValid(closeableReference)) {
            if (AbstractC1887410z6e.isLast(i)) {
                LIZJ(i, null);
                return;
            }
            return;
        }
        synchronized (this) {
            if (!this.LJI) {
                CloseableReference<CloseableImage> closeableReference2 = this.mSourceImageRef;
                this.mSourceImageRef = CloseableReference.cloneOrNull(closeableReference);
                this.mStatus = i;
                this.mIsDirty = true;
                boolean zLJ = LJ();
                CloseableReference.closeSafely(closeableReference2);
                if (!zLJ) {
                    return;
                }
                this.LJIIIIZZ.mExecutor.execute(new C1887220z6L(this, Priority.getIntPriorityValue(this.LJFF.getPriority())));
            }
        }
    }

    public void doPostprocessing(CloseableReference<CloseableImage> closeableReference, int i) {
        Preconditions.checkArgument(CloseableReference.isValid(closeableReference));
        if (!(closeableReference.get() instanceof CloseableStaticBitmap)) {
            LIZJ(i, closeableReference);
            return;
        }
        HashMap map = new HashMap();
        this.LIZJ.onProducerStart(this.LIZLLL, "PostprocessorProducer");
        try {
            try {
                try {
                    CloseableReference<CloseableImage> closeableReferenceLIZLLL = LIZLLL(closeableReference.get(), map);
                    ProducerListener producerListener = this.LIZJ;
                    String str = this.LIZLLL;
                    producerListener.onProducerFinishWithSuccess(str, "PostprocessorProducer", LIZIZ(producerListener, str, this.LJ, map));
                    LIZJ(i, closeableReferenceLIZLLL);
                    CloseableReference.closeSafely(closeableReferenceLIZLLL);
                } catch (Exception e) {
                    ProducerListener producerListener2 = this.LIZJ;
                    String str2 = this.LIZLLL;
                    producerListener2.onProducerFinishWithFailure(str2, "PostprocessorProducer", e, LIZIZ(producerListener2, str2, this.LJ, map));
                    if (close()) {
                        getConsumer().onFailure(e);
                    }
                    CloseableReference.closeSafely((CloseableReference<?>) null);
                }
            } catch (OutOfMemoryError e2) {
                AbstractC1887630z70 strategy = AbstractC1887630z70.getStrategy();
                if (strategy != null && strategy.isEnablePostProcessorOOMOpt()) {
                    ProducerListener producerListener3 = this.LIZJ;
                    String str3 = this.LIZLLL;
                    producerListener3.onProducerFinishWithSuccess(str3, "PostprocessorProducer", LIZIZ(producerListener3, str3, this.LJ, map));
                    LIZJ(i, closeableReference);
                    strategy.optMemoryWhenPostProcessorOOM();
                    CloseableReference.closeSafely((CloseableReference<?>) null);
                    return;
                }
                throw e2;
            }
        } catch (Throwable th) {
            CloseableReference.closeSafely((CloseableReference<?>) null);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006c A[PHI: r4 r5
      0x006c: PHI (r4v6 int) = (r4v4 int), (r4v3 int) binds: [B:26:0x006a, B:15:0x0040] A[DONT_GENERATE, DONT_INLINE]
      0x006c: PHI (r5v4 int) = (r5v2 int), (r5v1 int) binds: [B:26:0x006a, B:15:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00fd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.facebook.common.references.CloseableReference<com.facebook.imagepipeline.image.CloseableImage> LIZLLL(com.facebook.imagepipeline.image.CloseableImage r14, java.util.Map<java.lang.String, java.lang.String> r15) {
        /*
            Method dump skipped, instructions count: 345
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1887210z6K.LIZLLL(com.facebook.imagepipeline.image.CloseableImage, java.util.Map):com.facebook.common.references.CloseableReference");
    }

    public static Map LIZIZ(ProducerListener producerListener, String str, Postprocessor postprocessor, Map map) {
        if (!producerListener.requiresExtraMap(str)) {
            return null;
        }
        ((HashMap) map).put("Postprocessor", postprocessor.getName());
        return Collections.unmodifiableMap(map);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1887210z6K(C1887320z6V c1887320z6V, Consumer<CloseableReference<CloseableImage>> consumer, ProducerListener producerListener, String str, Postprocessor postprocessor, ProducerContext producerContext) {
        super(consumer);
        this.LJIIIIZZ = c1887320z6V;
        this.LIZJ = producerListener;
        this.LIZLLL = str;
        this.LJ = postprocessor;
        this.LJFF = producerContext;
        producerContext.addCallbacks(new C1887250z6O() { // from class: X.0z6N
            @Override // X.InterfaceC1885640z3n
            public void onCancellationRequested() {
                this.LIZ.maybeNotifyOnCancellation();
            }
        });
    }
}
