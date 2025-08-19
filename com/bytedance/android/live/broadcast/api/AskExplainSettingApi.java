package com.bytedance.android.live.broadcast.api;

import X.C1443470nYc;
import X.C941030aUE;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes25.dex */
public interface AskExplainSettingApi {
    @POST("/webcast/room/query_setting/")
    Observable<C941030aUE<C1443470nYc>> querySetting();

    @FormUrlEncoded
    @POST("/webcast/room/update_setting/")
    Observable<C941030aUE<C1443470nYc>> updateSetting(@Field("setting_key") int i, @Field("request_explain") int i2);
}
