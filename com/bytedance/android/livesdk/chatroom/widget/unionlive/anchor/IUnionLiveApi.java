package com.bytedance.android.livesdk.chatroom.widget.unionlive.anchor;

import X.C1649306Rc;
import X.C1649406Rd;
import X.C941030aUE;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes34.dex */
public interface IUnionLiveApi {
    public static final C1649406Rd LIZ = C1649406Rd.LIZ;

    @GET("/webcast/show/union_anchors/access/")
    Observable<C941030aUE<C1649306Rc>> getUnionLiveAccess(@Query("anchor_uid") String str, @Query("room_id") long j);
}
