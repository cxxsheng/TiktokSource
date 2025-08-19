package com.bytedance.android.live.core.verify.api;

import X.C1417100ms5;
import X.C1417110ms6;
import X.C2532609pR;
import X.C941030aUE;
import com.bytedance.android.live.core.verify.responbean.CertificationQuery;
import com.bytedance.android.live.core.verify.responbean.CertificationSubmit;
import com.bytedance.android.live.network.annotation.PbRequest;
import com.bytedance.android.livesdk.model.GetCertificationEntranceResponse;
import com.bytedance.android.livesdk.model.ZhimaStatusResponse;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import com.google.gson.JsonObject;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes25.dex */
public interface ZhimaVerifyApi {
    @PbRequest("preview")
    @GET("/webcast/anchor/permission/creator_certification_chk/")
    Observable<C941030aUE<C2532609pR>> getCertificationCheck();

    @FormUrlEncoded
    @POST("/webcast/certification/common/submit/")
    Observable<C941030aUE<CertificationSubmit>> getCertificationCommonSubmit(@FieldMap Map<String, String> map);

    @GET("/webcast/certification/get_certification_entrance/")
    Observable<C941030aUE<GetCertificationEntranceResponse>> getCertificationEntrance();

    @GET("/webcast/certification/get_certification_status/")
    Observable<C941030aUE<ZhimaStatusResponse>> getCertificationStatus();

    @GET("/webcast/certification/certification_page_init/")
    Observable<C941030aUE<C1417110ms6>> getCertificationStatusForAll();

    @GET("/webcast/openapi/certification/get_certification_status/")
    Observable<C941030aUE<C1417100ms5>> getCertificationStatusForSaaS(@Query("open_app_id") int i, @Query("third_user_id") String str, @Query("open_cert_token") String str2);

    @FormUrlEncoded
    @POST("/webcast/certification/submit/")
    Observable<C941030aUE<CertificationSubmit>> getCertificationSubmit(@FieldMap Map<String, String> map);

    @GET("/webcast/certification/common/query/")
    Observable<C941030aUE<CertificationQuery>> queryCertificationCommonResult(@QueryMap Map<String, String> map);

    @GET("/webcast/certification/common/query/")
    Observable<C941030aUE<JsonObject>> queryCertificationCommonResultForString(@QueryMap Map<String, String> map);

    @GET("/webcast/certification/query/")
    Observable<C941030aUE<CertificationQuery>> queryCertificationResult(@QueryMap Map<String, String> map);

    @GET("/webcast/certification/query/")
    Observable<C941030aUE<JsonObject>> queryCertificationResultForString(@QueryMap Map<String, String> map);
}
