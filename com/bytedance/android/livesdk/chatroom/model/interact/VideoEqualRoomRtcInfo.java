package com.bytedance.android.livesdk.chatroom.model.interact;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class VideoEqualRoomRtcInfo extends FlexModelBase<IVideoEqualRoomRtcInfo> implements IVideoEqualRoomRtcInfo {

    @SerializedName("rtc_info_map")
    public Map<Long, String> rtcInfoMap;

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IVideoEqualRoomRtcInfo
    public Map<Long, String> getRtcInfoMap() {
        return this.rtcInfoMap;
    }

    public VideoEqualRoomRtcInfo() {
        super(IVideoEqualRoomRtcInfo.class);
    }

    public String toString() {
        if (this.rtcInfoMap != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("VideoEqualRoomRtcInfo{, rtcInfoMap=");
            sb.append(this.rtcInfoMap);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }
        return super.toString();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IVideoEqualRoomRtcInfo
    public void setRtcInfoMap(Map<Long, String> map) {
        this.rtcInfoMap = map;
    }
}
