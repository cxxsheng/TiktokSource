package com.bytedance.android.livesdk.interactivity.api.comment;

import X.C1575700qzt;
import X.C941030aUE;
import com.bytedance.android.live.network.annotation.PbRequest;
import com.bytedance.android.livesdk.chatroom.model.IChatResult;
import com.bytedance.android.livesdk.interactivity.api.comment.data.AudioChatResult;
import com.bytedance.android.livesdk.interactivity.api.comment.data.VideoCommentShareResponse;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Path;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import io.reactivex.Observable;
import java.util.HashMap;

/* loaded from: classes27.dex */
public interface CommentApi {
    @POST("/webcast/room/audio_chat/")
    Observable<C941030aUE<AudioChatResult>> sendAudioMessage(@QueryMap HashMap<String, String> map, @Body TypedOutput typedOutput);

    @FormUrlEncoded
    @POST("/webcast/screen_chat/")
    Observable<C941030aUE<C1575700qzt>> sendBarrage(@FieldMap HashMap<String, String> map);

    @FormUrlEncoded
    @POST("/webcast/room/special_chat/{room_id}")
    Observable<C941030aUE<IChatResult>> sendSpecialTextMessage(@Path("room_id") long j, @FieldMap HashMap<String, String> map);

    @FormUrlEncoded
    @PbRequest(UGCMonitor.EVENT_COMMENT)
    @POST("/webcast/room/chat/")
    Observable<C941030aUE<IChatResult>> sendTextMessage(@FieldMap HashMap<String, String> map);

    @FormUrlEncoded
    @POST("/webcast/room/video_share/")
    Observable<C941030aUE<VideoCommentShareResponse>> videoPinShare(@Field("room_id") long j, @Field("item_id") long j2, @Field("item_type") long j3, @Field("type") int i);
}
