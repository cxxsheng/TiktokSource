package com.bytedance.android.live.ai.impl.services.gamePrediction;

import X.C941030aUE;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes.dex */
public interface ReportDownloadProbabilityApi {
    @FormUrlEncoded
    @POST("/webcast/gamecp/room/report_download_probability")
    Observable<C941030aUE<Object>> reportDownloadProbability(@Field("anchor_id") long j, @Field("room_id") long j2, @Field("game_id_to_prob_json") String str, @Field("decision_key") String str2);
}
