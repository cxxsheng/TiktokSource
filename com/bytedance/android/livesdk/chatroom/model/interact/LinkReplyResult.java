package com.bytedance.android.livesdk.chatroom.model.interact;

import com.bytedance.android.live.liveinteract.plantform.model.RoomLinkerContent;
import com.bytedance.android.livesdk.link.model.bridge.ILinkReplyResultBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiChannelInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.android.livesdkapi.depend.model.live.linker.MultiChannelInfo;
import com.bytedance.android.livesdkapi.util.KotlinTypeUtilsKt;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

@ProtoMessage("webcast.api.linkmic.ReplyResponse.ResponseData")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LinkReplyResult extends FlexModelBase<ILinkReplyResultBridge> implements ILinkReplyResultBridge {

    @SerializedName("access_key")
    public String accessKey;

    @SerializedName("biz_join_channel")
    public boolean bizJoinChannel;

    @SerializedName("joinable")
    public boolean canJoinChannelDirectly;

    @SerializedName("confluence_type")
    public int confluenceType;
    public String inviteUid;

    @SerializedName("kicked_users_unique_id")
    public String kickedUsersniqueId;

    @SerializedName("link_mic_id")
    public int mLinkMicId;

    @SerializedName("linkmic_id_str")
    public String mLinkMicIdStr;

    @SerializedName("linker_content_map")
    public Map<Long, RoomLinkerContent> mLinkerContentMap;

    @SerializedName("multi_channel_info")
    public MultiChannelInfo mMultiChannelInfo;

    @SerializedName("rtc_ext_info")
    public String mRtcExtInfo;

    @SerializedName("rival_linkmic_id")
    public long rivalLinkmicId;

    @SerializedName("rival_linkmic_id_str")
    public String rivalLinkmicIdStr;

    @SerializedName("rtc_app_id")
    public String rtcAppId;

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkReplyResultBridge
    public long getLinkMicId() {
        return this.mLinkMicId;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkReplyResultBridge
    public String getLinkMicIdStr() {
        return this.mLinkMicIdStr;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkReplyResultBridge
    public IMultiChannelInfoBridge getMultiChannelInfo() {
        return this.mMultiChannelInfo;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkReplyResultBridge
    public String getRtcExtInfo() {
        return this.mRtcExtInfo;
    }

    public LinkReplyResult() {
        super(ILinkReplyResultBridge.class);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkReplyResultBridge
    public Map<Long, IRoomLinkerContentBridge> getLinkerContentMap() {
        return KotlinTypeUtilsKt.LIZIZ(this.mLinkerContentMap);
    }
}
