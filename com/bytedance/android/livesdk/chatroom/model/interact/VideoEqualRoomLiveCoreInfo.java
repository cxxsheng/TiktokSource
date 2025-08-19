package com.bytedance.android.livesdk.chatroom.model.interact;

import com.bytedance.android.livesdk.link.model.bridge.IVideoEqualRoomLiveCoreInfoBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class VideoEqualRoomLiveCoreInfo extends FlexModelBase<IVideoEqualRoomLiveCoreInfoBridge> implements IVideoEqualRoomLiveCoreInfoBridge {

    @SerializedName("live_core_info_map")
    public Map<Long, String> liveCoreInfoMap;

    @Override // com.bytedance.android.livesdk.link.model.bridge.IVideoEqualRoomLiveCoreInfoBridge
    public Map<Long, String> getLiveCoreInfoMap() {
        return this.liveCoreInfoMap;
    }

    public VideoEqualRoomLiveCoreInfo() {
        super(IVideoEqualRoomLiveCoreInfoBridge.class);
    }
}
