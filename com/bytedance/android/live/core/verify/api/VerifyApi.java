package com.bytedance.android.live.core.verify.api;

import X.C941030aUE;
import com.bytedance.android.live.core.verify.responbean.CertificationSubmit;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes2.dex */
public interface VerifyApi {
    @FormUrlEncoded
    @POST("/webcast/certification/id_card_verify/")
    Observable<C941030aUE<CertificationSubmit>> getCertificationVerify(@FieldMap Map<String, String> map);
}
