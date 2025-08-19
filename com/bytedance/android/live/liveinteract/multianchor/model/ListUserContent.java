package com.bytedance.android.live.liveinteract.multianchor.model;

import com.bytedance.android.livesdk.link.model.bridge.IListUserContentBridge;
import com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge;
import com.bytedance.android.livesdk.link.model.bridge.IListUserLinkmicContentBridge;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class ListUserContent extends FlexModelBase<IListUserContentBridge> implements IListUserContentBridge {

    @SerializedName("linkmic_content")
    public ListUserLinkmicContent linkmicContent;

    @SerializedName("linkmic_audience_content")
    public ListUserLinkmicAudienceContent mLinkmicAudienceContent;

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserContentBridge
    public ListUserLinkmicAudienceContent getLinkMicAudienceContent() {
        return this.mLinkmicAudienceContent;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserContentBridge
    public ListUserLinkmicContent getLinkMicContent() {
        return this.linkmicContent;
    }

    public ListUserContent() {
        super(IListUserContentBridge.class);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserContentBridge
    public void setLinkMicAudienceContent(IListUserLinkMicAudienceContentBridge iListUserLinkMicAudienceContentBridge) {
        this.mLinkmicAudienceContent = (ListUserLinkmicAudienceContent) ModelXCastToKt.getFlexOriginInstance(iListUserLinkMicAudienceContentBridge);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserContentBridge
    public void setLinkMicContent(IListUserLinkmicContentBridge iListUserLinkmicContentBridge) {
        this.linkmicContent = (ListUserLinkmicContent) ModelXCastToKt.toModel(iListUserLinkmicContentBridge);
    }
}
