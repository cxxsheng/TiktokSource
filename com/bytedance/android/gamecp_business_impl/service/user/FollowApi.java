package com.bytedance.android.gamecp_business_impl.service.user;

import X.C19725911zq;
import X.C19759412Cn;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;
import java.util.HashMap;

/* loaded from: classes25.dex */
public interface FollowApi {
    @FormUrlEncoded
    @POST("/webcast/user/relation/update/")
    Observable<C19759412Cn<C19725911zq>> follow(@Field("follow_type") int i, @Field("to_user_id") long j, @Field("current_room_id") long j2, @Field("sec_user_id") String str, @Field("sec_to_user_id") String str2, @Field("from_user_type") int i2, @Field("to_user_type") int i3, @FieldMap HashMap<String, String> map);

    @FormUrlEncoded
    @POST("/webcast/user/relation/update/")
    Observable<C19759412Cn<C19725911zq>> unfollow(@Field("follow_type") int i, @Field("sec_user_id") String str, @Field("to_user_id") long j, @Field("sec_to_user_id") String str2, @Field("current_room_id") long j2);
}
