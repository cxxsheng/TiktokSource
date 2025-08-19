package com.bytedance.android.ec.common.impl.usertracker.repository.api;

import X.C19610311hC;
import com.bytedance.android.ec.common.impl.usertracker.ecmarketing.model.RecordActionResponse;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;

/* loaded from: classes35.dex */
public interface TrackerMarketingApi {
    public static final C19610311hC LIZ = C19610311hC.LIZ;

    @FormUrlEncoded
    @POST("/growth/marketing_express/report_user_action_rule")
    Observable<RecordActionResponse> recordAction(@Field("rule_ids") String str, @Field(Scene.SCENE_SERVICE) String str2, @Field("scene_id") String str3, @Field("action") String str4, @Field("extra_info") String str5);

    @FormUrlEncoded
    @POST("/growth/marketing_express/report_user_action_rule")
    Observable<RecordActionResponse> recordActionWithPeakInfo(@Header("x-tt-request-tag") String str, @Field("rule_ids") String str2, @Field(Scene.SCENE_SERVICE) String str3, @Field("scene_id") String str4, @Field("action") String str5, @Field("extra_info") String str6);
}
