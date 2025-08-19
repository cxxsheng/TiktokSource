package com.bytedance.android.livesdk.chatroom.model.interact;

import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class VideoDuoBattleLiveCoreInfo extends FlexModelBase<IVideoDuoBattleLiveCoreInfo> implements IVideoDuoBattleLiveCoreInfo {

    @SerializedName("live_core_info_map")
    public Map<Long, String> liveCoreExtInfoMap;

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IVideoDuoBattleLiveCoreInfo
    public Map<Long, String> getLiveCoreExtInfoMap() {
        return this.liveCoreExtInfoMap;
    }

    public VideoDuoBattleLiveCoreInfo() {
        super(IVideoDuoBattleLiveCoreInfo.class);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IVideoDuoBattleLiveCoreInfo
    public void setLiveCoreExtInfoMap(Map<Long, String> map) {
        this.liveCoreExtInfoMap = map;
    }
}
