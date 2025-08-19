package com.bytedance.android.livesdk.chatroom.model.interact;

import com.bytedance.android.livesdk.link.model.ISingingChallengeRtcInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class SingingChallengeRtcInfo extends FlexModelBase<ISingingChallengeRtcInfo> implements ISingingChallengeRtcInfo {

    @SerializedName("rtc_info_map")
    public Map<Long, String> rtcInfoMap;

    @Override // com.bytedance.android.livesdk.link.model.ISingingChallengeRtcInfo
    public Map<Long, String> getRtcInfoMap() {
        return this.rtcInfoMap;
    }

    public SingingChallengeRtcInfo() {
        super(ISingingChallengeRtcInfo.class);
    }

    @Override // com.bytedance.android.livesdk.link.model.ISingingChallengeRtcInfo
    public void setRtcInfoMap(Map<Long, String> map) {
        this.rtcInfoMap = map;
    }
}
