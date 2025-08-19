package com.bytedance.android.livesdk.chatroom.model.interact;

import com.bytedance.android.livesdk.link.model.bridge.ISingingChallengeLiveCoreInfoBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class SingingChallengeLiveCoreInfo extends FlexModelBase<ISingingChallengeLiveCoreInfoBridge> implements ISingingChallengeLiveCoreInfoBridge {

    @SerializedName("live_core_info_map")
    public Map<Long, String> livecoreInfoMap;

    @Override // com.bytedance.android.livesdk.link.model.bridge.ISingingChallengeLiveCoreInfoBridge
    public Map<Long, String> getLivecoreInfoMap() {
        return this.livecoreInfoMap;
    }

    public SingingChallengeLiveCoreInfo() {
        super(ISingingChallengeLiveCoreInfoBridge.class);
    }
}
