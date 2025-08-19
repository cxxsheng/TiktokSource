package com.bytedance.android.livesdk.chatroom.model.interact;

import com.bytedance.android.livesdk.link.model.bridge.IMultiAnchorLinkmicLiveCoreInfoBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class MultiAnchorLinkmicLiveCoreInfo extends FlexModelBase<IMultiAnchorLinkmicLiveCoreInfoBridge> implements IMultiAnchorLinkmicLiveCoreInfoBridge {

    @SerializedName("live_core_info_map")
    public Map<Long, String> liveCoreExtInfoMap;

    @SerializedName("push_stream_mode_live_core_map")
    public Map<Long, String> pushStreamModeLiveCoreMap;

    /* loaded from: classes39.dex */
    public enum AnchorPushStreamMode {
        AnchorPushStreamModeUnknown,
        AnchorPushStreamMode1V2ForLargest,
        AnchorPushStreamMode2V2Equal,
        AnchorPushStreamMode1V3ForLargest,
        AnchorPushStreamMode1V3ForSecond,
        AnchorPushStreamMode1V1,
        AnchorPushStreamModeBigSmallForBig,
        AnchorPushStreamModeBigSmallForSmall
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiAnchorLinkmicLiveCoreInfoBridge
    public Map<Long, String> getLiveCoreExtInfoMap() {
        return this.liveCoreExtInfoMap;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiAnchorLinkmicLiveCoreInfoBridge
    public Map<Long, String> getPushStreamModeLiveCoreMap() {
        return this.pushStreamModeLiveCoreMap;
    }

    public MultiAnchorLinkmicLiveCoreInfo() {
        super(IMultiAnchorLinkmicLiveCoreInfoBridge.class);
    }
}
