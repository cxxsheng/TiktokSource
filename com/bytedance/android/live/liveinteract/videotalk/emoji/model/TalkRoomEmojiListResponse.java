package com.bytedance.android.live.liveinteract.videotalk.emoji.model;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.api.linkmic_audience.ListEmojisResponse.ResponseData")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class TalkRoomEmojiListResponse extends FlexModelBase<ITalkRoomEmojiListResponse> implements ITalkRoomEmojiListResponse {

    @SerializedName("emoji")
    public List<TalkRoomDynamicEmoji> emojiList;

    @SerializedName("time_control_text")
    public String sendLimitDesc;

    @SerializedName("millisecond_level_time_control")
    public long sendLimitTime;

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomEmojiListResponse
    public List<ITalkRoomDynamicEmojiFlex> getEmojiList() {
        return this.emojiList;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomEmojiListResponse
    public String getSendLimitDesc() {
        return this.sendLimitDesc;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomEmojiListResponse
    public long getSendLimitTime() {
        return this.sendLimitTime;
    }

    public TalkRoomEmojiListResponse() {
        super(ITalkRoomEmojiListResponse.class);
    }
}
