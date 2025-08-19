package com.bytedance.android.livesdk.chatroom.model;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.live.liveinteract.plantform.model.ListUserTag;
import com.bytedance.android.live.liveinteract.plantform.model.MicPosTagInfo;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.scene.Scene;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.api.linkmic_audience.FastMatchResponse.ResponseData")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class FastMatchData extends FlexModelBase<IFastMatchData> implements IFastMatchData {

    @SerializedName("count_down_seconds")
    public long countDownSeconds;

    @SerializedName("linked_user")
    public List<AnchorLinkUser> linkedUser;

    @SerializedName("live_room_mode")
    public long liveRoomMode;

    @SerializedName("matched_room_id")
    public long matchedRoomId;

    @SerializedName("matched_anchor")
    public User matchedUser;

    @SerializedName("mic_pos_tag_info")
    public MicPosTagInfo micPosTagInfo;

    @SerializedName("req_id")
    public String requestId;

    @SerializedName("result_tag")
    public List<FastMatchResultTag> resultTagList;

    @SerializedName("room_title")
    public String roomTitle;

    @SerializedName(Scene.SCENE_SERVICE)
    public int scene;

    @SerializedName("stop_match")
    public boolean stopMatch;

    @SerializedName("tag")
    public ListUserTag tag;

    @SerializedName("text")
    public String text;

    @SerializedName("toast")
    public String toast;

    @SerializedName("topic_str")
    public List<String> topicStrList;

    @Override // com.bytedance.android.livesdk.chatroom.model.IFastMatchData
    public long getCountDownSeconds() {
        return this.countDownSeconds;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IFastMatchData
    public long getMatchedRoomId() {
        return this.matchedRoomId;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IFastMatchData
    public IBaseUser getMatchedUser() {
        return this.matchedUser;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IFastMatchData
    public String getRequestId() {
        return this.requestId;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IFastMatchData
    public String getRoomTitle() {
        return this.roomTitle;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IFastMatchData
    public int getScene() {
        return this.scene;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IFastMatchData
    public boolean getStopMatch() {
        return this.stopMatch;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IFastMatchData
    public ListUserTag getTag() {
        return this.tag;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IFastMatchData
    public String getText() {
        return this.text;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IFastMatchData
    public String getToast() {
        return this.toast;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IFastMatchData
    public List<String> getTopicStrList() {
        return this.topicStrList;
    }

    public FastMatchData() {
        super(IFastMatchData.class);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IFastMatchData
    public List<IAnchorLinkUserBridge> getLinkedUser() {
        return ModelXCastToKt.castToRealModelList(this.linkedUser);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IFastMatchData
    public List<IFastMatchResultTag> getResultTagList() {
        return ModelXCastToKt.castToRealModelList(this.resultTagList);
    }
}
