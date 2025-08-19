package com.bytedance.android.livesdk.interactivity.api.emoji;

import X.C12M5;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes51.dex */
public interface FusionEmojiApi {
    @FormUrlEncoded
    @POST("/webcast/interaction/fusion_emoji/")
    Observable<C12M5<FusionEmojiResponse>> getFusionEmojiInfo(@FieldMap Map<String, String> map);
}
