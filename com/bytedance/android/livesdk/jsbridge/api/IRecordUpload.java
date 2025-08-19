package com.bytedance.android.livesdk.jsbridge.api;

import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.Multipart;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Part;
import com.bytedance.retrofit2.http.Url;
import io.reactivex.Observable;
import java.util.List;
import okhttp3.MultipartBody;

/* loaded from: classes3.dex */
public interface IRecordUpload {
    @Multipart
    @POST
    Observable<Object> uploadRecord(@Url String str, @Header("fileName") String str2, @Part List<MultipartBody.Part> list);
}
