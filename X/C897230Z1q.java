package X;

import com.ss.android.ugc.aweme.search.op.standard.AbstractSearchRequest;
import com.ss.android.ugc.aweme.search.op.standard.SearchNiceRequestTools;
import com.ss.android.ugc.aweme.search.op.standard.SearchToken;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z1q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C897230Z1q<T> extends AbstractCallableC897150Z1i {
    public final AbstractSearchRequest<T> c;

    @Override // X.AbstractCallableC897150Z1i
    public final Object LIZJ() {
        return SearchNiceRequestTools.LIZJ(SearchToken.LIZJ, this.c);
    }

    public C897230Z1q(AbstractSearchRequest<T> requestParams) {
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        this.c = requestParams;
    }
}
