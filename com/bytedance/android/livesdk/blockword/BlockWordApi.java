package com.bytedance.android.livesdk.blockword;

import X.C1430760nE7;
import X.C1IDQ;
import X.C359601Lb;
import X.C547801y5;
import X.C941030aUE;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes49.dex */
public interface BlockWordApi {
    @GET("/webcast/room/add_sensitive_word/")
    Observable<C941030aUE<C359601Lb>> addBlockWord(@Query("word") String str, @Query("sec_anchor_id") String str2, @Query("room_id") long j);

    @GET("/webcast/room/del_sensitive_word/")
    Observable<C941030aUE<Object>> deleteBlockWord(@Query("word_id") int i, @Query("sec_anchor_id") String str, @Query("room_id") long j);

    @GET("/webcast/room/get_sensitive_word/")
    Observable<C1430760nE7<C547801y5, C1IDQ>> getBlockWord(@Query("sec_anchor_id") String str, @Query("room_id") long j);
}
