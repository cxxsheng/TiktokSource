package X;

import com.google.common.base.Supplier;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;

/* renamed from: X.0L9R, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L9R<T> implements Supplier {
    public static final C0L9R<T> a = new C0L9R<>();

    @Override // com.google.common.base.Supplier
    public final Object get() {
        return AVExternalServiceImpl.LIZ().abTestService().getMomentFilterPanel();
    }
}
