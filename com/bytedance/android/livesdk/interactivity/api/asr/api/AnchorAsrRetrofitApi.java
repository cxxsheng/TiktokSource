package com.bytedance.android.livesdk.interactivity.api.asr.api;

import X.C941030aUE;
import com.bytedance.android.livesdk.interactivity.api.asr.model.AnchorAudioResponse;
import com.bytedance.android.livesdk.interactivity.api.asr.model.SendAnchorAudioResponse;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.mime.TypedOutput;
import io.reactivex.Observable;
import java.util.HashMap;

/* loaded from: classes27.dex */
public interface AnchorAsrRetrofitApi {
    @FormUrlEncoded
    @POST("/webcast/interaction/anchor_audio/")
    Observable<C941030aUE<AnchorAudioResponse>> match(@Field("origin_text") String str, @Field("trigger_word") String str2, @Field("history_text_list") String str3);

    @POST("/webcast/room/send_anchor_audio_chat/")
    Observable<C941030aUE<SendAnchorAudioResponse>> sendAudioChat(@QueryMap HashMap<String, String> map, @Body TypedOutput typedOutput);
}
