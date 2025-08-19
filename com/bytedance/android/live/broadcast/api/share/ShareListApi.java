package com.bytedance.android.live.broadcast.api.share;

import X.C941030aUE;
import com.bytedance.android.live.broadcast.api.model.ShareListResponse;
import com.bytedance.android.live.network.annotation.PbRequest;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes25.dex */
public interface ShareListApi {
    @PbRequest
    @POST("/webcast/room/share/list/")
    Observable<C941030aUE<ShareListResponse>> getAnchorShareList();
}
