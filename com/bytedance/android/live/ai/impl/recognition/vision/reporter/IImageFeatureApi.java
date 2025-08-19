package com.bytedance.android.live.ai.impl.recognition.vision.reporter;

import X.C910250Zga;
import X.C913430Zli;
import X.C913440Zlj;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.Multipart;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Part;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

/* loaded from: classes16.dex */
public interface IImageFeatureApi {
    @Multipart
    @POST
    Observable<C913440Zlj> uploadBitmap(@Url String str, @Part(Scene.SCENE_SERVICE) RequestBody requestBody, @Part MultipartBody.Part part);

    @POST
    Observable<C910250Zga> uploadImageFeature(@Url String str, @Body C913430Zli c913430Zli);
}
