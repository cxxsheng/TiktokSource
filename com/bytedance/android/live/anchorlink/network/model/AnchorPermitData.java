package com.bytedance.android.live.anchorlink.network.model;

import com.bytedance.android.livesdk.link.model.bridge.IAnchorPermitDataBridge;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.api.linkmic.PermitResponse.ResponseData")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class AnchorPermitData extends FlexModelBase<IAnchorPermitDataBridge> implements IAnchorPermitDataBridge {

    @SerializedName("access_key")
    public String accessKey;

    @SerializedName("joinable")
    public boolean canJoinChannelDirectly;

    @SerializedName("confluence_type")
    public int confluenceType;

    @SerializedName("from_room_id")
    public long fromRoomId;

    @SerializedName("from_uid")
    public long fromUid;

    @SerializedName("link_mic_type")
    public int linkMicType;

    @SerializedName("rtc_app_id")
    public String rtcAppId;

    @SerializedName("to_room_id")
    public long toRoomId;

    @SerializedName("to_uid")
    public long toUid;

    public AnchorPermitData() {
        super(IAnchorPermitDataBridge.class);
    }
}
