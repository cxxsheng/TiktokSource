package com.bytedance.android.livesdk.admin.api;

import X.C07IJ;
import X.C07IZ;
import X.C1880607Ib;
import X.C1881607Il;
import X.C288390BBy;
import X.C941030aUE;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;

/* loaded from: classes34.dex */
public interface AdminApi2 {
    @FormUrlEncoded
    @POST("/webcast/interaction/prompt/admin/add/")
    Observable<C941030aUE<Object>> enablePrompt(@Field("sec_to_user_id") String str, @Field("sec_anchor_id") String str2, @Field("current_room_id") long j);

    @GET("/webcast/user/admin/list/")
    Observable<C288390BBy<C1881607Il, C07IJ>> fetchAdministrators(@Query("anchor_id") String str, @Query("sec_anchor_id") String str2, @Query("sec_user_id") String str3);

    @GET("/webcast/user/admin/list/")
    Observable<C288390BBy<C1881607Il, C07IJ>> fetchAdministrators2(@Query("anchor_id") String str, @Query("sec_anchor_id") String str2, @Query("sec_user_id") String str3, @Query("room_id") long j);

    @GET("/webcast/interaction/prompt/list/")
    Observable<C288390BBy<C07IZ, C1880607Ib>> fetchPrompts(@Query("room_id") long j);

    @FormUrlEncoded
    @POST("/webcast/admin/privilege/manager/")
    Observable<C941030aUE<Object>> modifyAdminPrivilege(@Field("current_room_id") long j, @Field("sec_to_user_id") String str, @Field("privilege") int i, @Field("op_type") int i2, @Field("enter_from_merge") String str2, @Field("enter_method") String str3);

    @FormUrlEncoded
    @POST("/webcast/interaction/prompt/post/")
    Observable<C941030aUE<C07IZ>> postPrompt(@Field("room_id") long j, @Field(MiPushMessage.KEY_CONTENT) String str);

    @FormUrlEncoded
    @POST("/webcast/interaction/prompt/admin/del/")
    Observable<C941030aUE<Object>> revokePrompt(@Field("sec_to_user_id") String str, @Field("sec_anchor_id") String str2, @Field("current_room_id") long j);

    @FormUrlEncoded
    @POST("/webcast/user/admin/update/")
    Observable<C941030aUE<Object>> updateAdmin(@Field("update_type") int i, @Field("to_user_id") String str, @Field("sec_to_user_id") String str2, @Field("anchor_id") String str3, @Field("sec_anchor_id") String str4, @Field("current_room_id") long j, @Field("enter_from_merge") String str5, @Field("enter_method") String str6);
}
