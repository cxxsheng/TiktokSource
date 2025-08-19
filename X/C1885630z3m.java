package X;

import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.producers.ProducerContext;
import com.facebook.imagepipeline.producers.ProducerListener;
import com.facebook.imagepipeline.request.ImageRequest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0z3m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1885630z3m implements ProducerContext {
    public final ImageRequest LIZ;
    public final String LIZIZ;
    public final ProducerListener LIZJ;
    public final Object LIZLLL;
    public final ImageRequest.RequestLevel LJ;
    public boolean LJFF;
    public Priority LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public final List<InterfaceC1885640z3n> LJIIIZ = new ArrayList();

    @Override // com.facebook.imagepipeline.producers.ProducerContext
    public Object getCallerContext() {
        return this.LIZLLL;
    }

    @Override // com.facebook.imagepipeline.producers.ProducerContext
    public String getId() {
        return this.LIZIZ;
    }

    @Override // com.facebook.imagepipeline.producers.ProducerContext
    public ImageRequest getImageRequest() {
        return this.LIZ;
    }

    @Override // com.facebook.imagepipeline.producers.ProducerContext
    public ProducerListener getListener() {
        return this.LIZJ;
    }

    @Override // com.facebook.imagepipeline.producers.ProducerContext
    public ImageRequest.RequestLevel getLowestPermittedRequestLevel() {
        return this.LJ;
    }

    public void cancel() {
        callOnCancellationRequested(cancelNoCallbacks());
    }

    @Override // com.facebook.imagepipeline.producers.ProducerContext
    public synchronized Priority getPriority() {
        return this.LJI;
    }

    @Override // com.facebook.imagepipeline.producers.ProducerContext
    public synchronized boolean isIntermediateResultExpected() {
        return this.LJII;
    }

    @Override // com.facebook.imagepipeline.producers.ProducerContext
    public synchronized boolean isPrefetch() {
        return this.LJFF;
    }

    public synchronized List<InterfaceC1885640z3n> cancelNoCallbacks() {
        if (this.LJIIIIZZ) {
            return null;
        }
        this.LJIIIIZZ = true;
        return new ArrayList(this.LJIIIZ);
    }

    public static void callOnCancellationRequested(List<InterfaceC1885640z3n> list) {
        if (list == null) {
            return;
        }
        Iterator<InterfaceC1885640z3n> it = list.iterator();
        while (it.hasNext()) {
            it.next().onCancellationRequested();
        }
    }

    public static void callOnIsIntermediateResultExpectedChanged(List<InterfaceC1885640z3n> list) {
        if (list == null) {
            return;
        }
        Iterator<InterfaceC1885640z3n> it = list.iterator();
        while (it.hasNext()) {
            it.next().onIsIntermediateResultExpectedChanged();
        }
    }

    public static void callOnIsPrefetchChanged(List<InterfaceC1885640z3n> list) {
        if (list == null) {
            return;
        }
        Iterator<InterfaceC1885640z3n> it = list.iterator();
        while (it.hasNext()) {
            it.next().onIsPrefetchChanged();
        }
    }

    public static void callOnPriorityChanged(List<InterfaceC1885640z3n> list) {
        if (list == null) {
            return;
        }
        Iterator<InterfaceC1885640z3n> it = list.iterator();
        while (it.hasNext()) {
            it.next().onPriorityChanged();
        }
    }

    @Override // com.facebook.imagepipeline.producers.ProducerContext
    public void addCallbacks(InterfaceC1885640z3n interfaceC1885640z3n) {
        boolean z;
        synchronized (this) {
            ((ArrayList) this.LJIIIZ).add(interfaceC1885640z3n);
            z = this.LJIIIIZZ;
        }
        if (z) {
            interfaceC1885640z3n.onCancellationRequested();
        }
    }

    public synchronized List<InterfaceC1885640z3n> setIsIntermediateResultExpectedNoCallbacks(boolean z) {
        if (z == this.LJII) {
            return null;
        }
        this.LJII = z;
        return new ArrayList(this.LJIIIZ);
    }

    public synchronized List<InterfaceC1885640z3n> setIsPrefetchNoCallbacks(boolean z) {
        if (z == this.LJFF) {
            return null;
        }
        this.LJFF = z;
        return new ArrayList(this.LJIIIZ);
    }

    public synchronized List<InterfaceC1885640z3n> setPriorityNoCallbacks(Priority priority) {
        if (priority == this.LJI) {
            return null;
        }
        this.LJI = priority;
        return new ArrayList(this.LJIIIZ);
    }

    public C1885630z3m(ImageRequest imageRequest, String str, ProducerListener producerListener, Object obj, ImageRequest.RequestLevel requestLevel, boolean z, boolean z2, Priority priority) {
        this.LIZ = imageRequest;
        this.LIZIZ = str;
        this.LIZJ = producerListener;
        this.LIZLLL = obj;
        this.LJ = requestLevel;
        this.LJFF = z;
        this.LJI = priority;
        this.LJII = z2;
    }
}
