package X;

import com.bytedance.android.shopping.visualsearch.data.remote.VisualSearchRequest;
import com.bytedance.android.shopping.visualsearch.data.remote.VisualSearchResponse;
import com.bytedance.android.shopping.visualsearch.data.remote.api.VisualSearchApi;
import io.reactivex.Single;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E3J, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1E3J implements C1E3L {
    @Override // X.C1E3L
    public final Single<VisualSearchResponse> LIZ(VisualSearchRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        VisualSearchApi.LIZ.getClass();
        return C1E3M.LIZIZ.visualSearchSameStyleProduct(request.getItemId(), request.getSearchType(), request.getSimilarKind(), request.getClickTimestamp(), request.getSessionId());
    }
}
