package com.bytedance.android.gamecp.business.api.edit;

import X.AbstractC19782212Lh;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes25.dex */
public interface GameCommentEditApi {
    @GET("/webcast/gamecp/comment_entrance/")
    Observable<AbstractC19782212Lh<CommentEntranceInfoResponse>> getCommentEditLimit(@Query("game_id") String str);
}
