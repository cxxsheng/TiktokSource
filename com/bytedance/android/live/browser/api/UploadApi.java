package com.bytedance.android.live.browser.api;

import X.C941030aUE;
import com.bytedance.android.live.base.model.user.UploadResult;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.retrofit2.mime.TypedOutput;
import io.reactivex.Single;

/* loaded from: classes16.dex */
public interface UploadApi {
    @POST("/webcast/certification/submit_cert_data/")
    Single<C941030aUE<UploadResult>> upload(@Body TypedOutput typedOutput);

    @POST
    Single<C941030aUE<UploadResult>> upload(@Url String str, @Body TypedOutput typedOutput);
}
