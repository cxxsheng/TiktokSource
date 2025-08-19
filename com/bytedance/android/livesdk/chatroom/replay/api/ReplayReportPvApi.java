package com.bytedance.android.livesdk.chatroom.replay.api;

import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Url;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes.dex */
public interface ReplayReportPvApi {
    @FormUrlEncoded
    @POST
    Observable<Object> reportAwemeStats(@FieldMap Map<String, String> map, @Url String str);

    @FormUrlEncoded
    @POST
    Observable<Object> reportHotsoonStats(@FieldMap Map<String, String> map, @Url String str);
}
