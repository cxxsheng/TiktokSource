package X;

import com.facebook.common.internal.Preconditions;
import com.facebook.datasource.AbstractDataSource;
import com.facebook.imagepipeline.listener.BaseRequestListener;
import com.facebook.imagepipeline.listener.RequestListener;
import com.facebook.imagepipeline.request.ImageRequest;

/* renamed from: X.0z31, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public abstract class AbstractC1885160z31<T> extends AbstractDataSource<T> implements InterfaceC1884090z1I {
    public final C1887420z6f LJI;
    public final RequestListener LJII;

    @Override // X.InterfaceC1884090z1I
    public ImageRequest getImageRequest() {
        return this.LJI.getImageRequest();
    }

    public synchronized void onCancellationImpl() {
        Preconditions.checkState(isClosed());
    }

    @Override // com.facebook.datasource.AbstractDataSource, com.facebook.datasource.DataSource
    public boolean close() {
        if (!super.close()) {
            return false;
        }
        if (!isFinished()) {
            this.LJII.onRequestCancellation(this.LJI.getId());
            this.LJI.cancel();
            return true;
        }
        return true;
    }

    public void onFailureImpl(Throwable th) {
        if (LIZJ(th)) {
            this.LJII.onRequestFailure(this.LJI.getImageRequest(), this.LJI.getId(), th, this.LJI.isPrefetch());
        }
    }

    public void LJFF(T t2, int i) {
        boolean zIsLast = AbstractC1887410z6e.isLast(i);
        if (LIZLLL(t2, zIsLast)) {
            if (zIsLast) {
                this.LJII.onRequestSuccess(this.LJI.getImageRequest(), this.LJI.getId(), this.LJI.isPrefetch());
                return;
            }
            RequestListener requestListener = this.LJII;
            if (!(requestListener instanceof BaseRequestListener)) {
                return;
            }
            ((BaseRequestListener) requestListener).onRequestIntermediateResult(this.LJI.getImageRequest(), this.LJI.getId(), this.LJI.isPrefetch());
        }
    }

    public AbstractC1885160z31(InterfaceC1887230z6M<T> interfaceC1887230z6M, C1887420z6f c1887420z6f, RequestListener requestListener) {
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.beginSection("AbstractProducerToDataSourceAdapter()");
        }
        this.LJI = c1887420z6f;
        this.LJII = requestListener;
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.beginSection("AbstractProducerToDataSourceAdapter()->onRequestStart");
        }
        requestListener.onRequestStart(c1887420z6f.getImageRequest(), c1887420z6f.getCallerContext(), c1887420z6f.getId(), c1887420z6f.isPrefetch());
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.endSection();
        }
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.beginSection("AbstractProducerToDataSourceAdapter()->produceResult");
        }
        interfaceC1887230z6M.produceResults(new AbstractC1887410z6e<Object>() { // from class: X.0z34
            @Override // X.AbstractC1887410z6e
            public final void onCancellationImpl() {
                this.LIZIZ.onCancellationImpl();
            }

            @Override // X.AbstractC1887410z6e
            public final void LIZ(float f) {
                this.LIZIZ.setProgress(f);
            }

            @Override // X.AbstractC1887410z6e
            public final void onFailureImpl(Throwable th) {
                this.LIZIZ.onFailureImpl(th);
            }

            @Override // X.AbstractC1887410z6e
            public final void onNewResultImpl(Object obj, int i) {
                this.LIZIZ.LJFF(obj, i);
            }
        }, c1887420z6f);
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.endSection();
        }
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.endSection();
        }
    }
}
