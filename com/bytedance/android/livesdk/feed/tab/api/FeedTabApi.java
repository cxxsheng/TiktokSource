package com.bytedance.android.livesdk.feed.tab.api;

import X.C1IFF;
import X.C2284211EMe;
import X.C2284801EOl;
import X.C288390BBy;
import X.C288400BBz;
import com.bytedance.android.live.network.annotation.PbRequest;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes13.dex */
public interface FeedTabApi {
    @PbRequest
    @GET("/webcast/v2/tab/")
    Observable<C288400BBz<C1IFF>> queryNewTab(@Header("x-tt-request-tag") String str);

    @GET("/webcast/tab/")
    Observable<C288390BBy<C2284211EMe, C2284801EOl>> queryTab(@Query("show_location") int i, @Header("x-tt-request-tag") String str);

    @GET("/webcast/openapi/setting/tab/")
    Observable<C288390BBy<C2284211EMe, C2284801EOl>> queryTabForSaas(@Query("show_location") int i);
}
