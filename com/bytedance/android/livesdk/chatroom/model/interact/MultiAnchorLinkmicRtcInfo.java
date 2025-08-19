package com.bytedance.android.livesdk.chatroom.model.interact;

import com.bytedance.android.livesdk.link.model.bridge.IMultiAnchorLinkMicRtcInfoBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class MultiAnchorLinkmicRtcInfo extends FlexModelBase<IMultiAnchorLinkMicRtcInfoBridge> implements IMultiAnchorLinkMicRtcInfoBridge {

    @SerializedName("push_stream_mode_rtc_map")
    public Map<Long, String> pushStreamModeRTCMap;

    @SerializedName("rtc_info_map")
    public Map<Long, String> rtcInfoMap;

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiAnchorLinkMicRtcInfoBridge
    public Map<Long, String> getPushStreamModeRTCMap() {
        return this.pushStreamModeRTCMap;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiAnchorLinkMicRtcInfoBridge
    public Map<Long, String> getRtcInfoMap() {
        return this.rtcInfoMap;
    }

    public MultiAnchorLinkmicRtcInfo() {
        super(IMultiAnchorLinkMicRtcInfoBridge.class);
    }
}
