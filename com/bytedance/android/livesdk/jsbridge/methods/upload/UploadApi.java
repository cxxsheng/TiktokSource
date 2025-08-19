package com.bytedance.android.livesdk.jsbridge.methods.upload;

import X.C12M5;
import X.C1430970nES;
import com.bytedance.android.live.base.annotation.SkipLivePBCheck;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Path;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.tt.miniapphost.AppbrandHostConstants;
import io.reactivex.Observable;

/* loaded from: classes25.dex */
public interface UploadApi {
    @POST("{path}")
    @SkipLivePBCheck
    Observable<C12M5<C1430970nES>> uploadImage(@Path(encode = false, value = AppbrandHostConstants.Schema_RESERVED_FIELD.PATH) String str, @Body TypedOutput typedOutput);
}
