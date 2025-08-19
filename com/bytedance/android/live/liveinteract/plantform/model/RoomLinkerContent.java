package com.bytedance.android.live.liveinteract.plantform.model;

import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.android.livesdkapi.util.KotlinTypeUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class RoomLinkerContent extends FlexModelBase<IRoomLinkerContentBridge> implements IRoomLinkerContentBridge {

    @SerializedName("anchor_open_id")
    public String anchorId;

    @SerializedName("linked_users")
    public List<IAnchorLinkUserBridge> linkedUsers;

    @SerializedName("anchor_id")
    public long mAnchorId;

    @SerializedName("is_anchor_background")
    public int mIsGuestAnchorBackground;

    @SerializedName("room_link_silence_status")
    public int mRoomLinkSilenceStatus;

    @SerializedName("version")
    public long mVersion;

    @SerializedName("live_room_mode")
    public long roomLiveMode;

    @Override // com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge
    public long isGuestAnchorBackground() {
        return this.mIsGuestAnchorBackground;
    }

    public long getAnchorId() {
        return this.mAnchorId;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge
    public long getLiveRoomMode() {
        return this.roomLiveMode;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge
    public long getMVersion() {
        return this.mVersion;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge, X.C0C39
    public int getRoomLinkSilenceStatus() {
        return this.mRoomLinkSilenceStatus;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge
    public long getVersion() {
        return this.mVersion;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge
    public String getAnchorIdString() {
        return String.valueOf(this.mAnchorId);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge, X.C0C39
    public List<IAnchorLinkUserBridge> getLinkedUsers() {
        return KotlinTypeUtilsKt.LIZ(this.linkedUsers);
    }

    public RoomLinkerContent() {
        super(IRoomLinkerContentBridge.class);
        this.anchorId = "";
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RoomLinkerContent{linkedUsers=");
        sb.append(this.linkedUsers);
        sb.append(", roomLinkSilenceStatus=");
        sb.append(this.mRoomLinkSilenceStatus);
        sb.append(", isGuestAnchorBackground=");
        sb.append(this.mIsGuestAnchorBackground);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
