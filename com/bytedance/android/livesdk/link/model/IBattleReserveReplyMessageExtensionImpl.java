package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C21248617yr;
import X.C2464709eU;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.IBattleReserveReplyMessageBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IBattleReserveReplyMessageExtensionImpl extends ModelExtensionBase<IBattleReserveReplyMessageBridge, IBattleReserveReplyMessage> implements IBattleReserveReplyMessage, C07WH {
    public final String toast;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IBattleReserveReplyMessageExtensionImpl(IBattleReserveReplyMessageBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleReserveReplyMessage, com.bytedance.android.livesdk.link.model.bridge.IBattleReserveReplyMessageBridge, X.InterfaceC1638720sdX
    public final ICommonMessageData getCommonData() {
        return getFlexInstance().getCommonData();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleReserveReplyMessage, com.bytedance.android.livesdk.link.model.bridge.IBattleReserveReplyMessageBridge
    public final void setCommonData(ICommonMessageData iCommonMessageData) {
        getFlexInstance().setCommonData(iCommonMessageData);
    }

    public IBattleReserveReplyMessageExtensionImpl() {
        this((IBattleReserveReplyMessageBridge) ((FlexModel) C21248617yr.LIZLLL(IBattleReserveReplyMessageBridge.class)));
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleReserveReplyMessage
    public String getToast() {
        FlexDataNode dataNode = getDataNode();
        IBattleReserveReplyMessage.Companion.getClass();
        return (String) dataNode.get(C2464709eU.LIZIZ, "");
    }
}
