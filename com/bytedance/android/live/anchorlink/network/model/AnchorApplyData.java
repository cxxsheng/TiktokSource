package com.bytedance.android.live.anchorlink.network.model;

import com.bytedance.android.livesdk.link.model.bridge.IAnchorApplyDataBridge;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;

@ProtoMessage("webcast.api.linkmic.ApplyResponse.ResponseData")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class AnchorApplyData extends FlexModelBase<IAnchorApplyDataBridge> implements IAnchorApplyDataBridge {
    public AnchorApplyData() {
        super(IAnchorApplyDataBridge.class);
    }
}
