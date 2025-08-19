package com.bytedance.android.live.liveinteract.voicechat.api;

import X.C0A8Y;
import X.C12M5;
import com.bytedance.android.livesdkapi.depend.model.live.audio.UploadAvatar2AuditResponse;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.mime.TypedOutput;
import io.reactivex.Observable;

/* loaded from: classes52.dex */
public interface KtvDigitAvatarApi {
    @GET("/webcast/linkmic_audience/ktv/get_avatar_audit/")
    Observable<C12M5<C0A8Y>> getAvatarAuditResult();

    @POST("/webcast/linkmic_audience/ktv/upload_avatar_img/")
    Observable<C12M5<UploadAvatar2AuditResponse>> uploadImage4Audit(@Query("room_id") long j, @Body TypedOutput typedOutput);
}
