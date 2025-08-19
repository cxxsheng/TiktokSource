package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C21248617yr;
import X.C2479709gu;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.IProfitInteractionScoreMessageBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IProfitInteractionScoreMessageExtensionImpl extends ModelExtensionBase<IProfitInteractionScoreMessageBridge, IProfitInteractionScoreMessage> implements IProfitInteractionScoreMessage, C07WH {
    public final Map<String, IProfitInteractionScoreAnchorInfo> anchorInfoMap;
    public final long channelId;
    public final String extraJson;
    public final String gameExtraJson;
    public final int interactionScoreStatus;
    public final long linkStartTime;
    public final int scoreUpdateType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IProfitInteractionScoreMessageExtensionImpl(IProfitInteractionScoreMessageBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
    }

    @Override // com.bytedance.android.livesdk.link.model.IProfitInteractionScoreMessage, com.bytedance.android.livesdk.link.model.bridge.IProfitInteractionScoreMessageBridge, X.InterfaceC1638720sdX
    public final ICommonMessageData getCommonData() {
        return getFlexInstance().getCommonData();
    }

    @Override // com.bytedance.android.livesdk.link.model.IProfitInteractionScoreMessage, com.bytedance.android.livesdk.link.model.bridge.IProfitInteractionScoreMessageBridge
    public final void setCommonData(ICommonMessageData iCommonMessageData) {
        getFlexInstance().setCommonData(iCommonMessageData);
    }

    public IProfitInteractionScoreMessageExtensionImpl() {
        this((IProfitInteractionScoreMessageBridge) ((FlexModel) C21248617yr.LIZLLL(IProfitInteractionScoreMessageBridge.class)));
    }

    @Override // com.bytedance.android.livesdk.link.model.IProfitInteractionScoreMessage
    public long getChannelId() {
        FlexDataNode dataNode = getDataNode();
        IProfitInteractionScoreMessage.Companion.getClass();
        return ((Long) dataNode.get(C2479709gu.LJFF, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IProfitInteractionScoreMessage
    public String getExtraJson() {
        FlexDataNode dataNode = getDataNode();
        IProfitInteractionScoreMessage.Companion.getClass();
        return (String) dataNode.get(C2479709gu.LJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IProfitInteractionScoreMessage
    public String getGameExtraJson() {
        FlexDataNode dataNode = getDataNode();
        IProfitInteractionScoreMessage.Companion.getClass();
        return (String) dataNode.get(C2479709gu.LJI, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IProfitInteractionScoreMessage
    public int getInteractionScoreStatus() {
        FlexDataNode dataNode = getDataNode();
        IProfitInteractionScoreMessage.Companion.getClass();
        return ((Integer) dataNode.get(C2479709gu.LIZLLL, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IProfitInteractionScoreMessage
    public long getLinkStartTime() {
        FlexDataNode dataNode = getDataNode();
        IProfitInteractionScoreMessage.Companion.getClass();
        return ((Long) dataNode.get(C2479709gu.LIZJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IProfitInteractionScoreMessage
    public int getScoreUpdateType() {
        FlexDataNode dataNode = getDataNode();
        IProfitInteractionScoreMessage.Companion.getClass();
        return ((Integer) dataNode.get(C2479709gu.LIZIZ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IProfitInteractionScoreMessage
    public Map<String, IProfitInteractionScoreAnchorInfo> getAnchorInfoMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        IProfitInteractionScoreMessage.Companion.getClass();
        Map map = (Map) dataNode.get(C2479709gu.LJII, linkedHashMap);
        if (map == null) {
            return null;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap2.put(entry.getKey().toString(), entry.getValue());
        }
        return linkedHashMap2;
    }
}
