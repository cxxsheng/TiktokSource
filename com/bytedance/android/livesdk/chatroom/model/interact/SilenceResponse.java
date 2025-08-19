package com.bytedance.android.livesdk.chatroom.model.interact;

import com.bytedance.android.live.liveinteract.plantform.model.RoomLinkerContent;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.android.livesdk.link.model.bridge.ISilenceResponseBridge;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.android.livesdkapi.util.KotlinTypeUtilsKt;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class SilenceResponse extends FlexModelBase<ISilenceResponseBridge> implements ISilenceResponseBridge {

    @SerializedName("ack_message")
    public String ackMessage;

    @SerializedName("client_ui_info")
    public ClientUIInfo clientUIInfo;

    @SerializedName("linked_users")
    public List<IAnchorLinkUserBridge> linkedUsers;

    @SerializedName("linker_content_map")
    public Map<Long, RoomLinkerContent> linkerContentMap;

    @SerializedName("version")
    public long version;

    @Override // com.bytedance.android.livesdk.link.model.bridge.ISilenceResponseBridge
    public String getAckMessage() {
        return this.ackMessage;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ISilenceResponseBridge
    public ClientUIInfo getClientUiInfo() {
        return this.clientUIInfo;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ISilenceResponseBridge
    public List<IAnchorLinkUserBridge> getLinkedUsers() {
        return this.linkedUsers;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ISilenceResponseBridge
    public Map<Long, IRoomLinkerContentBridge> getLinkerContentMap() {
        return this.linkerContentMap;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ISilenceResponseBridge
    public long getVersion() {
        return this.version;
    }

    public SilenceResponse() {
        super(ISilenceResponseBridge.class);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ISilenceResponseBridge
    public void setLinkedUsers(List<? extends IAnchorLinkUserBridge> list) {
        this.linkedUsers = KotlinTypeUtilsKt.LIZ(list);
    }
}
