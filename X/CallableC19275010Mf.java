package X;

import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.im.sdk.chat.location.impoi.IMSearchPoiRequestData;
import com.ss.android.ugc.aweme.im.sdk.chat.location.impoi.IMSearchPoiResponse;
import com.ss.android.ugc.aweme.im.sdk.chat.location.utils.LocationApi;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Mf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class CallableC19275010Mf<V> implements Callable {
    public final /* synthetic */ C19274910Me a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c = 20;
    public final /* synthetic */ IMSearchPoiRequestData d;

    public CallableC19275010Mf(C19274910Me c19274910Me, int i, IMSearchPoiRequestData iMSearchPoiRequestData) {
        this.a = c19274910Me;
        this.b = i;
        this.d = iMSearchPoiRequestData;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws ExecutionException, InterruptedException {
        ListenableFuture<IMSearchPoiResponse> listenableFutureSearchPoi;
        C19274910Me c19274910Me = this.a;
        int i = this.b;
        int i2 = this.c;
        IMSearchPoiRequestData request = this.d;
        LocationApi locationApi = C19275310Mi.LIZ;
        Intrinsics.checkNotNullParameter(request, "request");
        LocationApi locationApi2 = C19275310Mi.LIZ;
        if (locationApi2 != null) {
            String keyword = request.getKeyword();
            if (keyword == null) {
                keyword = "";
            }
            listenableFutureSearchPoi = locationApi2.searchPoi(keyword, C522410KUa.LIZ(request.getLongitude()), C522410KUa.LIZ(request.getLatitude()), request.getSearchType(), i, i2, C522410KUa.LIZ(request.getCandidateLoc()));
        } else {
            listenableFutureSearchPoi = null;
        }
        c19274910Me.b = listenableFutureSearchPoi;
        ListenableFuture<IMSearchPoiResponse> listenableFuture = this.a.b;
        if (listenableFuture == null) {
            return null;
        }
        IMSearchPoiRequestData iMSearchPoiRequestData = this.d;
        IMSearchPoiResponse iMSearchPoiResponse = listenableFuture.get();
        iMSearchPoiResponse.d = iMSearchPoiRequestData.getKeyword();
        return iMSearchPoiResponse;
    }
}
