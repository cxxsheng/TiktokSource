package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C21248617yr;
import com.bytedance.android.livesdk.link.model.bridge.IListUserContentBridge;
import com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge;
import com.bytedance.android.livesdk.link.model.bridge.IListUserLinkmicContentBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IListUserContentExtensionImpl extends ModelExtensionBase<IListUserContentBridge, IListUserContent> implements IListUserContent, C07WH {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IListUserContentExtensionImpl(IListUserContentBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserContentBridge
    public final IListUserLinkMicAudienceContentBridge getLinkMicAudienceContent() {
        return getFlexInstance().getLinkMicAudienceContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.IListUserContent, com.bytedance.android.livesdk.link.model.bridge.IListUserContentBridge
    public final IListUserLinkmicContentBridge getLinkMicContent() {
        return getFlexInstance().getLinkMicContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserContentBridge
    public final void setLinkMicAudienceContent(IListUserLinkMicAudienceContentBridge iListUserLinkMicAudienceContentBridge) {
        getFlexInstance().setLinkMicAudienceContent(iListUserLinkMicAudienceContentBridge);
    }

    @Override // com.bytedance.android.livesdk.link.model.IListUserContent, com.bytedance.android.livesdk.link.model.bridge.IListUserContentBridge
    public final void setLinkMicContent(IListUserLinkmicContentBridge iListUserLinkmicContentBridge) {
        getFlexInstance().setLinkMicContent(iListUserLinkmicContentBridge);
    }

    public IListUserContentExtensionImpl() {
        this((IListUserContentBridge) ((FlexModel) C21248617yr.LIZLLL(IListUserContentBridge.class)));
    }
}
