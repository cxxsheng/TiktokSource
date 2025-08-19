package com.bytedance.android.livesdk.backupsei.api;

import X.C941030aUE;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Single;

/* loaded from: classes51.dex */
public interface IBackupSeiApi {
    @FormUrlEncoded
    @POST("/webcast/linkmic_audience/backup_sei/upload/")
    Single<C941030aUE<Void>> upload(@Field("room_id") long j, @Field("source") String str, @Field("sei_data") String str2, @Field("stream_id") String str3);
}
