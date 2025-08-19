package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.control;

import X.C12M5;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes34.dex */
public interface MorePanelControlApi {
    @GET("/webcast/room/more_panel/info/")
    Observable<C12M5<MorePanelInfoData>> queryMorePanelControlData(@Query("room_id") long j, @Query("occasion") int i, @Query("common_params") String str);
}
