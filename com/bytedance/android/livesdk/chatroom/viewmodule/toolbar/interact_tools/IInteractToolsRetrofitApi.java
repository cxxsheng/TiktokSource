package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.interact_tools;

import X.C12M5;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;

/* loaded from: classes25.dex */
public interface IInteractToolsRetrofitApi {
    @FormUrlEncoded
    @POST("/webcast/anchor/interaction_plugin/report_history")
    Observable<C12M5<Object>> reportHistory(@Field(Constants.APP_ID) String str, @Field("room_id") long j, @Field("plugin_type") Integer num);

    @FormUrlEncoded
    @POST("/webcast/anchor/interaction_plugin/stop_task")
    Observable<C12M5<Object>> stopTask(@Field(Constants.APP_ID) String str, @Field("room_id") long j, @Field("start_id") String str2, @Field("plugin_type") Integer num, @Field("stop_all") Boolean bool);
}
