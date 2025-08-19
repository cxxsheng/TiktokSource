package com.bytedance.android.live.room.discovery.drawer;

import X.C12M5;
import com.bytedance.android.live.base.model.moreliveentrance.MoreLiveEntranceData;
import com.bytedance.android.livesdk.message.model.MoreLiveEntranceSyncData;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes25.dex */
public interface DrawerEntranceApi {
    @GET("/webcast/distribution/more_live_entrance/")
    Observable<C12M5<MoreLiveEntranceSyncData>> getEntranceData(@Query("type") int i, @Query("room_id") long j, @Query("author_id") String str, @Query(MiPushMessage.KEY_EXTRA) String str2);

    @GET("/webcast/distribution/more_live_entrance/")
    Call<C12M5<MoreLiveEntranceData>> getMoreEntranceData(@Query("type") int i, @Query("room_id") long j, @Query("author_id") String str, @Query(MiPushMessage.KEY_EXTRA) String str2, @Query("enter_from") String str3);

    @GET("/webcast/distribution/more_live_guide/")
    Call<C12M5<MoreLiveEntranceData>> getMoreEntranceDataNew(@Query("type") int i, @Query("room_id") long j, @Query("author_id") String str, @Query(MiPushMessage.KEY_EXTRA) String str2, @Query("enter_from") String str3, @QueryMap Map<String, Object> map);
}
