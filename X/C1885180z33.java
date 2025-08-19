package X;

import com.facebook.datasource.DataSource;
import com.facebook.imagepipeline.listener.RequestListener;

/* renamed from: X.0z33, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1885180z33<T> extends AbstractC1885160z31<T> {
    public C1885180z33(InterfaceC1887230z6M<T> interfaceC1887230z6M, C1887420z6f c1887420z6f, RequestListener requestListener) {
        super(interfaceC1887230z6M, c1887420z6f, requestListener);
    }

    public static <T> DataSource<T> create(InterfaceC1887230z6M<T> interfaceC1887230z6M, C1887420z6f c1887420z6f, RequestListener requestListener) {
        return new C1885180z33(interfaceC1887230z6M, c1887420z6f, requestListener);
    }
}
