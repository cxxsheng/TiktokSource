package X;

import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.imagepipeline.listener.RequestListener;

/* renamed from: X.0z32, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1885170z32<T> extends AbstractC1885160z31<CloseableReference<T>> {
    @Override // com.facebook.datasource.AbstractDataSource, com.facebook.datasource.DataSource
    public CloseableReference<T> getResult() {
        return CloseableReference.cloneOrNull((CloseableReference) super.getResult());
    }

    @Override // com.facebook.datasource.AbstractDataSource
    public final void LIZ(Object obj) {
        CloseableReference.closeSafely((CloseableReference<?>) obj);
    }

    @Override // X.AbstractC1885160z31
    public final void LJFF(Object obj, int i) {
        super.LJFF(CloseableReference.cloneOrNull((CloseableReference) obj), i);
    }

    public C1885170z32(InterfaceC1887230z6M<CloseableReference<T>> interfaceC1887230z6M, C1887420z6f c1887420z6f, RequestListener requestListener) {
        super(interfaceC1887230z6M, c1887420z6f, requestListener);
    }

    public static <T> DataSource<CloseableReference<T>> create(InterfaceC1887230z6M<CloseableReference<T>> interfaceC1887230z6M, C1887420z6f c1887420z6f, RequestListener requestListener) {
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.beginSection("CloseableProducerToDataSourceAdapter#create");
        }
        C1885170z32 c1885170z32 = new C1885170z32(interfaceC1887230z6M, c1887420z6f, requestListener);
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.endSection();
        }
        return c1885170z32;
    }
}
