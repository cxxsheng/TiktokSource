package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C21248617yr;
import X.C2527909og;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.ILinkMicArmiesMessage;
import com.bytedance.android.livesdk.message.model.ILinkMicArmiesMessageBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ILinkMicArmiesMessageExtensionImpl extends ModelExtensionBase<ILinkMicArmiesMessageBridge, ILinkMicArmiesMessage> implements ILinkMicArmiesMessage, C07WH {
    public final IBattleContributorsRankListV2 rankListV2;
    public NullableCachedModelProperty<IBattleContributorsRankListV2> rankListV2Delegate;
    public final String topShowText;
    public final List<ILinkMicArmiesMessage.IUserArmies> userArmiesList;

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicArmiesMessage, com.bytedance.android.livesdk.message.model.ILinkMicArmiesMessageBridge, X.InterfaceC1638720sdX
    public final ICommonMessageData getCommonData() {
        return getFlexInstance().getCommonData();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicArmiesMessage
    public IBattleContributorsRankListV2 getRankListV2() {
        return this.rankListV2Delegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicArmiesMessage, com.bytedance.android.livesdk.message.model.ILinkMicArmiesMessageBridge
    public final void setCommonData(ICommonMessageData iCommonMessageData) {
        getFlexInstance().setCommonData(iCommonMessageData);
    }

    public ILinkMicArmiesMessageExtensionImpl() {
        this((ILinkMicArmiesMessageBridge) ((FlexModel) C21248617yr.LIZLLL(ILinkMicArmiesMessageBridge.class)));
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicArmiesMessage
    public String getTopShowText() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicArmiesMessage.Companion.getClass();
        return (String) dataNode.get(C2527909og.LIZLLL, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicArmiesMessage
    public List<ILinkMicArmiesMessage.IUserArmies> getUserArmiesList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        ILinkMicArmiesMessage.Companion.getClass();
        return (List) dataNode.get(C2527909og.LIZIZ, arrayList);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ILinkMicArmiesMessageExtensionImpl(ILinkMicArmiesMessageBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        ILinkMicArmiesMessage.Companion.getClass();
        this.rankListV2Delegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C2527909og.LIZJ, null);
    }
}
