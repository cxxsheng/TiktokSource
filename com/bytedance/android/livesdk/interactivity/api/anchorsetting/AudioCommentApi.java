package com.bytedance.android.livesdk.interactivity.api.anchorsetting;

import X.C941030aUE;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;

/* loaded from: classes34.dex */
public interface AudioCommentApi {
    @FormUrlEncoded
    @POST("/webcast/room/audio_chat_setting_set/")
    Observable<C941030aUE<Object>> updateAudioChatSwitch(@Field("room_id") long j, @Field("action") int i, @Field("chat_switch") int i2, @Field(MiPushMessage.KEY_EXTRA) String str);
}
