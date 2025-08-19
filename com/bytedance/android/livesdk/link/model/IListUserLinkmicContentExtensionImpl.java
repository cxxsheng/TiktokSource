package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C21248617yr;
import X.C265910ANm;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkMicIdInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IListUserLinkmicContentBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IListUserLinkmicContentExtensionImpl extends ModelExtensionBase<IListUserLinkmicContentBridge, IListUserLinkmicContent> implements IListUserLinkmicContent, C07WH {
    public final String fanTicket;
    public final int role;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IListUserLinkmicContentExtensionImpl(IListUserLinkmicContentBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkmicContentBridge
    public final int getAnchorAuthRole() {
        return getFlexInstance().getAnchorAuthRole();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkmicContentBridge
    public final IAnchorLinkMicIdInfoBridge getAnchorLinkMicIdInfo() {
        return getFlexInstance().getAnchorLinkMicIdInfo();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkmicContentBridge
    public final String getGameName() {
        return getFlexInstance().getGameName();
    }

    public IListUserLinkmicContentExtensionImpl() {
        this((IListUserLinkmicContentBridge) ((FlexModel) C21248617yr.LIZLLL(IListUserLinkmicContentBridge.class)));
    }

    @Override // com.bytedance.android.livesdk.link.model.IListUserLinkmicContent
    public String getFanTicket() {
        FlexDataNode dataNode = getDataNode();
        IListUserLinkmicContent.Companion.getClass();
        return (String) dataNode.get(C265910ANm.LIZJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IListUserLinkmicContent
    public int getRole() {
        FlexDataNode dataNode = getDataNode();
        IListUserLinkmicContent.Companion.getClass();
        return ((Integer) dataNode.get(C265910ANm.LIZIZ, 0)).intValue();
    }
}
