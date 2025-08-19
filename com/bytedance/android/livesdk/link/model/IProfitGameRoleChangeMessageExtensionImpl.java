package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C21248617yr;
import X.C2464809eV;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.IProfitGameRoleChangeMessageBridget;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IProfitGameRoleChangeMessageExtensionImpl extends ModelExtensionBase<IProfitGameRoleChangeMessageBridget, IProfitGameRoleChangeMessage> implements IProfitGameRoleChangeMessage, C07WH {
    public final Map<String, IAnchorGameRoleInfo> roleInfo;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IProfitGameRoleChangeMessageExtensionImpl(IProfitGameRoleChangeMessageBridget flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
    }

    @Override // com.bytedance.android.livesdk.link.model.IProfitGameRoleChangeMessage, com.bytedance.android.livesdk.link.model.bridge.IProfitGameRoleChangeMessageBridget, X.InterfaceC1638720sdX
    public final ICommonMessageData getCommonData() {
        return getFlexInstance().getCommonData();
    }

    @Override // com.bytedance.android.livesdk.link.model.IProfitGameRoleChangeMessage, com.bytedance.android.livesdk.link.model.bridge.IProfitGameRoleChangeMessageBridget
    public final void setCommonData(ICommonMessageData iCommonMessageData) {
        getFlexInstance().setCommonData(iCommonMessageData);
    }

    public IProfitGameRoleChangeMessageExtensionImpl() {
        this((IProfitGameRoleChangeMessageBridget) ((FlexModel) C21248617yr.LIZLLL(IProfitGameRoleChangeMessageBridget.class)));
    }

    @Override // com.bytedance.android.livesdk.link.model.IProfitGameRoleChangeMessage
    public Map<String, IAnchorGameRoleInfo> getRoleInfo() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        IProfitGameRoleChangeMessage.Companion.getClass();
        return (Map) dataNode.get(C2464809eV.LIZIZ, linkedHashMap);
    }
}
