package X;

import android.util.Pair;
import com.facebook.common.internal.Preconditions;
import com.facebook.common.logging.FLog;
import com.facebook.imageformat.ImageFormat;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.producers.Consumer;
import com.facebook.imagepipeline.producers.ProducerContext;
import java.io.Closeable;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.0z8H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public abstract class AbstractC1888420z8H<K, T extends Closeable> implements InterfaceC1887230z6M<T> {
    public final Map<K, AbstractC1888420z8H<K, T>.a> LIZ = new HashMap();
    public final InterfaceC1887230z6M<T> mInputProducer;

    public abstract K LIZIZ(ProducerContext producerContext);

    public abstract T cloneOrNull(T t2);

    public T cloneResultOrNull(T t2) {
        return null;
    }

    public abstract ImageFormat getImageFormat(T t2);

    /* renamed from: X.0z8H$a */
    public class a {
        public final K LIZ;
        public T LIZIZ;
        public float LIZJ;
        public int LIZLLL;
        public AbstractC1888420z8H<K, T>.a.C0001a LJ;
        public final CopyOnWriteArraySet<Pair<Consumer<T>, ProducerContext>> mConsumerContextPairs = new CopyOnWriteArraySet<>();
        public C1885630z3m mMultiplexProducerContext;

        public synchronized List<InterfaceC1885640z3n> updateIsIntermediateResultExpected() {
            C1885630z3m c1885630z3m = this.mMultiplexProducerContext;
            if (c1885630z3m == null) {
                return null;
            }
            return c1885630z3m.setIsIntermediateResultExpectedNoCallbacks(LIZIZ());
        }

        public synchronized List<InterfaceC1885640z3n> updateIsPrefetch() {
            C1885630z3m c1885630z3m = this.mMultiplexProducerContext;
            if (c1885630z3m == null) {
                return null;
            }
            return c1885630z3m.setIsPrefetchNoCallbacks(LIZJ());
        }

        public synchronized List<InterfaceC1885640z3n> updatePriority() {
            C1885630z3m c1885630z3m = this.mMultiplexProducerContext;
            if (c1885630z3m == null) {
                return null;
            }
            return c1885630z3m.setPriorityNoCallbacks(LIZLLL());
        }

        /* renamed from: X.0z8H$a$a, reason: collision with other inner class name */
        public class C0001a extends AbstractC1887410z6e<T> {
            @Override // X.AbstractC1887410z6e
            public final void onCancellationImpl() {
                try {
                    if (C2399681Iq3.isTracing()) {
                        C2399681Iq3.beginSection("MultiplexProducer#onCancellation");
                    }
                    a.this.onCancelled(this);
                } finally {
                    if (C2399681Iq3.isTracing()) {
                        C2399681Iq3.endSection();
                    }
                }
            }

            public C0001a() {
            }

            @Override // X.AbstractC1887410z6e
            public final void LIZ(float f) {
                try {
                    if (C2399681Iq3.isTracing()) {
                        C2399681Iq3.beginSection("MultiplexProducer#onProgressUpdate");
                    }
                    a.this.onProgressUpdate(this, f);
                } finally {
                    if (C2399681Iq3.isTracing()) {
                        C2399681Iq3.endSection();
                    }
                }
            }

            @Override // X.AbstractC1887410z6e
            public final void onFailureImpl(Throwable th) {
                try {
                    if (C2399681Iq3.isTracing()) {
                        C2399681Iq3.beginSection("MultiplexProducer#onFailure");
                    }
                    a.this.onFailure(this, th);
                } finally {
                    if (C2399681Iq3.isTracing()) {
                        C2399681Iq3.endSection();
                    }
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC1887410z6e
            public final void onNewResultImpl(Object obj, int i) {
                Closeable closeable = (Closeable) obj;
                try {
                    if (C2399681Iq3.isTracing()) {
                        C2399681Iq3.beginSection("MultiplexProducer#onNewResult");
                    }
                    a.this.onNextResult(this, closeable, i);
                } finally {
                    if (C2399681Iq3.isTracing()) {
                        C2399681Iq3.endSection();
                    }
                }
            }
        }

        public final synchronized boolean LIZIZ() {
            Iterator<Pair<Consumer<T>, ProducerContext>> it = this.mConsumerContextPairs.iterator();
            while (it.hasNext()) {
                if (((ProducerContext) it.next().second).isIntermediateResultExpected()) {
                    return true;
                }
            }
            return false;
        }

        public final synchronized boolean LIZJ() {
            Iterator<Pair<Consumer<T>, ProducerContext>> it = this.mConsumerContextPairs.iterator();
            while (it.hasNext()) {
                if (!((ProducerContext) it.next().second).isPrefetch()) {
                    return false;
                }
            }
            return true;
        }

        public final synchronized Priority LIZLLL() {
            Priority higherPriority;
            higherPriority = Priority.LOW;
            Iterator<Pair<Consumer<T>, ProducerContext>> it = this.mConsumerContextPairs.iterator();
            while (it.hasNext()) {
                higherPriority = Priority.getHigherPriority(higherPriority, ((ProducerContext) it.next().second).getPriority());
            }
            return higherPriority;
        }

        public void startInputProducerIfHasAttachedConsumers() {
            boolean z;
            synchronized (this) {
                boolean z2 = true;
                if (this.mMultiplexProducerContext == null) {
                    z = true;
                } else {
                    z = false;
                }
                Preconditions.checkArgument(z);
                if (this.LJ != null) {
                    z2 = false;
                }
                Preconditions.checkArgument(z2);
                if (this.mConsumerContextPairs.isEmpty()) {
                    AbstractC1888420z8H.this.removeMultiplexer(this.LIZ, this);
                    return;
                }
                ProducerContext producerContext = (ProducerContext) this.mConsumerContextPairs.iterator().next().second;
                this.mMultiplexProducerContext = new C1885630z3m(producerContext.getImageRequest(), producerContext.getId(), producerContext.getListener(), producerContext.getCallerContext(), producerContext.getLowestPermittedRequestLevel(), LIZJ(), LIZIZ(), LIZLLL());
                AbstractC1888420z8H<K, T>.a.C0001a c0001a = new C0001a();
                this.LJ = c0001a;
                AbstractC1888420z8H.this.mInputProducer.produceResults(c0001a, this.mMultiplexProducerContext);
            }
        }

        public static void LIZ(Closeable closeable) throws IOException {
            if (closeable != null) {
                try {
                    closeable.close();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }

        public void onCancelled(AbstractC1888420z8H<K, T>.a.C0001a c0001a) {
            synchronized (this) {
                if (this.LJ != c0001a) {
                    return;
                }
                this.LJ = null;
                this.mMultiplexProducerContext = null;
                LIZ(this.LIZIZ);
                this.LIZIZ = null;
                startInputProducerIfHasAttachedConsumers();
            }
        }

        public a(K k) {
            this.LIZ = k;
        }

        public void onFailure(AbstractC1888420z8H<K, T>.a.C0001a c0001a, Throwable th) {
            synchronized (this) {
                if (this.LJ != c0001a) {
                    return;
                }
                Iterator<Pair<Consumer<T>, ProducerContext>> it = this.mConsumerContextPairs.iterator();
                this.mConsumerContextPairs.clear();
                AbstractC1888420z8H.this.removeMultiplexer(this.LIZ, this);
                LIZ(this.LIZIZ);
                this.LIZIZ = null;
                while (it.hasNext()) {
                    Pair<Consumer<T>, ProducerContext> next = it.next();
                    synchronized (next) {
                        ((Consumer) next.first).onFailure(th);
                    }
                }
            }
        }

        public void onProgressUpdate(AbstractC1888420z8H<K, T>.a.C0001a c0001a, float f) {
            synchronized (this) {
                if (this.LJ != c0001a) {
                    return;
                }
                this.LIZJ = f;
                Iterator<Pair<Consumer<T>, ProducerContext>> it = this.mConsumerContextPairs.iterator();
                while (it.hasNext()) {
                    Pair<Consumer<T>, ProducerContext> next = it.next();
                    synchronized (next) {
                        ((Consumer) next.first).onProgressUpdate(f);
                    }
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public boolean addNewConsumer(Consumer<T> consumer, ProducerContext producerContext) {
            final Pair<Consumer<T>, ProducerContext> pairCreate = Pair.create(consumer, producerContext);
            synchronized (this) {
                if (AbstractC1888420z8H.this.getExistingMultiplexer(this.LIZ) != this) {
                    return false;
                }
                this.mConsumerContextPairs.add(pairCreate);
                List<InterfaceC1885640z3n> listUpdateIsPrefetch = updateIsPrefetch();
                List<InterfaceC1885640z3n> listUpdatePriority = updatePriority();
                List<InterfaceC1885640z3n> listUpdateIsIntermediateResultExpected = updateIsIntermediateResultExpected();
                Closeable closeableCloneOrNull = this.LIZIZ;
                float f = this.LIZJ;
                int i = this.LIZLLL;
                C1885630z3m.callOnIsPrefetchChanged(listUpdateIsPrefetch);
                C1885630z3m.callOnPriorityChanged(listUpdatePriority);
                C1885630z3m.callOnIsIntermediateResultExpectedChanged(listUpdateIsIntermediateResultExpected);
                synchronized (pairCreate) {
                    synchronized (this) {
                        if (closeableCloneOrNull != this.LIZIZ) {
                            closeableCloneOrNull = null;
                        } else if (closeableCloneOrNull != null) {
                            closeableCloneOrNull = AbstractC1888420z8H.this.cloneOrNull(closeableCloneOrNull);
                        }
                    }
                    if (closeableCloneOrNull != null) {
                        if (f > 0.0f) {
                            consumer.onProgressUpdate(f);
                        }
                        consumer.onNewResult(closeableCloneOrNull, i);
                        LIZ(closeableCloneOrNull);
                    }
                }
                producerContext.addCallbacks(new C1887250z6O() { // from class: X.0z8I
                    @Override // X.C1887250z6O, X.InterfaceC1885640z3n
                    public void onIsIntermediateResultExpectedChanged() {
                        C1885630z3m.callOnIsIntermediateResultExpectedChanged(this.LIZIZ.updateIsIntermediateResultExpected());
                    }

                    @Override // X.C1887250z6O, X.InterfaceC1885640z3n
                    public void onIsPrefetchChanged() {
                        C1885630z3m.callOnIsPrefetchChanged(this.LIZIZ.updateIsPrefetch());
                    }

                    @Override // X.C1887250z6O, X.InterfaceC1885640z3n
                    public void onPriorityChanged() {
                        C1885630z3m.callOnPriorityChanged(this.LIZIZ.updatePriority());
                    }

                    @Override // X.InterfaceC1885640z3n
                    public void onCancellationRequested() {
                        boolean zRemove;
                        List<InterfaceC1885640z3n> list;
                        C1885630z3m c1885630z3m;
                        List<InterfaceC1885640z3n> listUpdatePriority2;
                        List<InterfaceC1885640z3n> listUpdateIsIntermediateResultExpected2;
                        synchronized (this.LIZIZ) {
                            zRemove = this.LIZIZ.mConsumerContextPairs.remove(pairCreate);
                            list = null;
                            if (zRemove) {
                                if (this.LIZIZ.mConsumerContextPairs.isEmpty()) {
                                    c1885630z3m = this.LIZIZ.mMultiplexProducerContext;
                                    listUpdatePriority2 = null;
                                } else {
                                    List<InterfaceC1885640z3n> listUpdateIsPrefetch2 = this.LIZIZ.updateIsPrefetch();
                                    listUpdatePriority2 = this.LIZIZ.updatePriority();
                                    listUpdateIsIntermediateResultExpected2 = this.LIZIZ.updateIsIntermediateResultExpected();
                                    c1885630z3m = null;
                                    list = listUpdateIsPrefetch2;
                                }
                            } else {
                                c1885630z3m = null;
                                listUpdatePriority2 = null;
                            }
                            listUpdateIsIntermediateResultExpected2 = null;
                        }
                        C1885630z3m.callOnIsPrefetchChanged(list);
                        C1885630z3m.callOnPriorityChanged(listUpdatePriority2);
                        C1885630z3m.callOnIsIntermediateResultExpectedChanged(listUpdateIsIntermediateResultExpected2);
                        if (c1885630z3m != null) {
                            c1885630z3m.cancel();
                        }
                        if (zRemove) {
                            ((Consumer) pairCreate.first).onCancellation();
                        }
                    }
                });
                return true;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:28:0x0066 A[Catch: all -> 0x0075, TryCatch #1 {, blocks: (B:20:0x0046, B:22:0x0052, B:25:0x0061, B:26:0x0064, B:32:0x0071, B:33:0x0074, B:28:0x0066, B:29:0x006d, B:24:0x005a), top: B:43:0x0046, inners: #0 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onNextResult(X.AbstractC1888420z8H<K, T>.a.C0001a r6, T r7, int r8) {
            /*
                r5 = this;
                monitor-enter(r5)
                X.0z8H<K, T>$a$a r0 = r5.LJ     // Catch: java.lang.Throwable -> L79
                if (r0 == r6) goto L7
                monitor-exit(r5)     // Catch: java.lang.Throwable -> L79
                return
            L7:
                T extends java.io.Closeable r0 = r5.LIZIZ     // Catch: java.lang.Throwable -> L79
                LIZ(r0)     // Catch: java.lang.Throwable -> L79
                r0 = 0
                r5.LIZIZ = r0     // Catch: java.lang.Throwable -> L79
                java.util.concurrent.CopyOnWriteArraySet<android.util.Pair<com.facebook.imagepipeline.producers.Consumer<T extends java.io.Closeable>, com.facebook.imagepipeline.producers.ProducerContext>> r0 = r5.mConsumerContextPairs     // Catch: java.lang.Throwable -> L79
                java.util.Iterator r4 = r0.iterator()     // Catch: java.lang.Throwable -> L79
                boolean r0 = X.AbstractC1887410z6e.isNotLast(r8)     // Catch: java.lang.Throwable -> L79
                if (r0 == 0) goto L27
                X.0z8H r0 = X.AbstractC1888420z8H.this     // Catch: java.lang.Throwable -> L79
                java.io.Closeable r0 = r0.cloneOrNull(r7)     // Catch: java.lang.Throwable -> L79
                r5.LIZIZ = r0     // Catch: java.lang.Throwable -> L79
                r5.LIZLLL = r8     // Catch: java.lang.Throwable -> L79
            L25:
                monitor-exit(r5)     // Catch: java.lang.Throwable -> L79
                goto L34
            L27:
                java.util.concurrent.CopyOnWriteArraySet<android.util.Pair<com.facebook.imagepipeline.producers.Consumer<T extends java.io.Closeable>, com.facebook.imagepipeline.producers.ProducerContext>> r0 = r5.mConsumerContextPairs     // Catch: java.lang.Throwable -> L79
                r0.clear()     // Catch: java.lang.Throwable -> L79
                X.0z8H r1 = X.AbstractC1888420z8H.this     // Catch: java.lang.Throwable -> L79
                K r0 = r5.LIZ     // Catch: java.lang.Throwable -> L79
                r1.removeMultiplexer(r0, r5)     // Catch: java.lang.Throwable -> L79
                goto L25
            L34:
                r1 = 0
            L35:
                boolean r0 = r4.hasNext()
                if (r0 == 0) goto L78
                java.lang.Object r3 = r4.next()
                android.util.Pair r3 = (android.util.Pair) r3
                monitor-enter(r3)
                int r2 = r1 + 1
                if (r1 == 0) goto L66
                X.0z8H r0 = X.AbstractC1888420z8H.this     // Catch: java.lang.Throwable -> L75
                com.facebook.imageformat.ImageFormat r1 = r0.getImageFormat(r7)     // Catch: java.lang.Throwable -> L75
                com.facebook.imageformat.ImageFormat r0 = X.C1888680z8h.LIZIZ()     // Catch: java.lang.Throwable -> L75
                if (r1 != r0) goto L66
                X.0z8H r0 = X.AbstractC1888420z8H.this     // Catch: java.lang.Throwable -> L75
                java.io.Closeable r1 = r0.cloneResultOrNull(r7)     // Catch: java.lang.Throwable -> L75
                if (r1 == 0) goto L66
                java.lang.Object r0 = r3.first     // Catch: java.lang.Throwable -> L70
                com.facebook.imagepipeline.producers.Consumer r0 = (com.facebook.imagepipeline.producers.Consumer) r0     // Catch: java.lang.Throwable -> L70
                r0.onNewResult(r1, r8)     // Catch: java.lang.Throwable -> L70
                LIZ(r1)     // Catch: java.lang.Throwable -> L75
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L75
                goto L6e
            L66:
                java.lang.Object r0 = r3.first     // Catch: java.lang.Throwable -> L75
                com.facebook.imagepipeline.producers.Consumer r0 = (com.facebook.imagepipeline.producers.Consumer) r0     // Catch: java.lang.Throwable -> L75
                r0.onNewResult(r7, r8)     // Catch: java.lang.Throwable -> L75
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L75
            L6e:
                r1 = r2
                goto L35
            L70:
                r0 = move-exception
                LIZ(r1)     // Catch: java.lang.Throwable -> L75
                throw r0     // Catch: java.lang.Throwable -> L75
            L75:
                r0 = move-exception
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L75
                throw r0
            L78:
                return
            L79:
                r0 = move-exception
                monitor-exit(r5)     // Catch: java.lang.Throwable -> L79
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1888420z8H.a.onNextResult(X.0z8H$a$a, java.io.Closeable, int):void");
        }
    }

    public AbstractC1888420z8H(InterfaceC1887230z6M<T> interfaceC1887230z6M) {
        this.mInputProducer = interfaceC1887230z6M;
    }

    public synchronized AbstractC1888420z8H<K, T>.a getExistingMultiplexer(K k) {
        return (a) ((HashMap) this.LIZ).get(k);
    }

    public final synchronized AbstractC1888420z8H<K, T>.a LIZ(K k) {
        AbstractC1888420z8H<K, T>.a aVar;
        aVar = new a(k);
        ((HashMap) this.LIZ).put(k, aVar);
        return aVar;
    }

    public synchronized void removeMultiplexer(K k, AbstractC1888420z8H<K, T>.a aVar) {
        if (((HashMap) this.LIZ).get(k) == aVar) {
            ((HashMap) this.LIZ).remove(k);
        }
    }

    @Override // X.InterfaceC1887230z6M
    public void produceResults(Consumer<T> consumer, ProducerContext producerContext) {
        AbstractC1888420z8H<K, T>.a existingMultiplexer;
        boolean z;
        try {
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.beginSection("MultiplexProducer#produceResults");
            }
            K kLIZIZ = LIZIZ(producerContext);
            do {
                synchronized (this) {
                    existingMultiplexer = getExistingMultiplexer(kLIZIZ);
                    if (existingMultiplexer == null) {
                        existingMultiplexer = LIZ(kLIZIZ);
                        z = true;
                    } else {
                        z = false;
                    }
                }
            } while (!existingMultiplexer.addNewConsumer(consumer, producerContext));
            if (z) {
                existingMultiplexer.startInputProducerIfHasAttachedConsumers();
            } else if (C1889150z9S.isOptMultiOriginListener()) {
                try {
                    producerContext.getListener().onUltimateProducerReached(producerContext.getId(), this.mInputProducer.getClass().getSimpleName(), true);
                } catch (Exception e) {
                    FLog.e("MultipleProducer", "MultipleProducer exception in produceResults", e);
                }
            }
        } finally {
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.endSection();
            }
        }
    }
}
