package com.bytedance.android.livesdk.interactivity.api.imagerecognition.api;

import X.C1624750sH0;
import X.C941030aUE;
import com.bytedance.android.livesdkapi.depend.model.live.imagerecognition.StreamRecognitionResponse;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.QueryMap;
import io.reactivex.Observable;
import java.util.Map;
import okhttp3.RequestBody;

/* loaded from: classes27.dex */
public interface ImageRecognitionRetrofitApi {
    public static final C1624750sH0 LIZ = C1624750sH0.LIZ;

    @POST("/webcast/room/stream_recognition")
    Observable<C941030aUE<StreamRecognitionResponse>> recognition(@QueryMap Map<String, String> map, @Body RequestBody requestBody);
}
