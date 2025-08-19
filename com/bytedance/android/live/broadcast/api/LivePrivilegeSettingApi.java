package com.bytedance.android.live.broadcast.api;

import X.AbstractC19783912Ly;
import X.C941030aUE;
import com.bytedance.android.live.broadcast.api.model.FansClubSwitchResponse;
import com.bytedance.android.live.broadcast.api.model.ScreenChatSettingGetResponse;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;
import kotlin.Unit;

/* loaded from: classes51.dex */
public interface LivePrivilegeSettingApi {
    @POST("/webcast/privilege/screen_chat/setting/get/")
    Observable<C941030aUE<ScreenChatSettingGetResponse>> getPrivilegeBarrageSetting();

    @GET("/webcast/privilege/subscribe/buy_switch")
    Observable<AbstractC19783912Ly> setBuyVIPSetting(@Query("switch") int i);

    @POST("/webcast/privilege/screen_chat/setting/set/")
    Observable<C941030aUE<Unit>> setPrivilegeBarrageSetting(@Query("allow") boolean z, @Query("follow_type") int i, @Query("fansclub_type") int i2, @Query("active_type") int i3);

    @GET("https://lianmengapi.snssdk.com/live/seller/fansclub/switch/")
    Observable<FansClubSwitchResponse> switchFansClubType(@Query("fans_club_type") int i);
}
