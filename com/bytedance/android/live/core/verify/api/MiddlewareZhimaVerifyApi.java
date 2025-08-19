package com.bytedance.android.live.core.verify.api;

import X.C941030aUE;
import com.bytedance.android.live.core.verify.responbean.CertificationSubmit;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.Url;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes2.dex */
public interface MiddlewareZhimaVerifyApi {

    public static final class DefaultImpls {
    }

    @FormUrlEncoded
    Observable<C941030aUE<CertificationSubmit>> getCertificationSubmit(@Url String str, @FieldMap Map<String, String> map);
}
