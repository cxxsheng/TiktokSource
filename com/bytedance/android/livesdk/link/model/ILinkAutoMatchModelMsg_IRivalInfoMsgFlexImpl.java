package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C2562009uB;
import com.bytedance.android.livesdk.link.model.ILinkAutoMatchModelMsg;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ILinkAutoMatchModelMsg_IRivalInfoMsgFlexImpl extends FlexModelBase<ILinkAutoMatchModelMsg.IRivalInfoMsg> implements ILinkAutoMatchModelMsg.IRivalInfoMsg, C07WH {
    public final IRoom room;
    public NullableCachedModelProperty<IRoom> roomDelegate;
    public final String userId;

    @Override // com.bytedance.android.livesdk.link.model.ILinkAutoMatchModelMsg.IRivalInfoMsg
    public IRoom getRoom() {
        return this.roomDelegate.getValue();
    }

    public ILinkAutoMatchModelMsg_IRivalInfoMsgFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILinkAutoMatchModelMsg.IRivalInfoMsg.class));
        ILinkAutoMatchModelMsg.IRivalInfoMsg.Companion.getClass();
        this.roomDelegate = new NullableCachedModelProperty<>(getDataNode(), C2562009uB.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkAutoMatchModelMsg.IRivalInfoMsg
    public String getUserId() {
        FlexDataNode dataNode = getDataNode();
        ILinkAutoMatchModelMsg.IRivalInfoMsg.Companion.getClass();
        Long l = (Long) dataNode.get(C2562009uB.LIZJ, null);
        if (l == null) {
            return null;
        }
        return l.toString();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILinkAutoMatchModelMsg_IRivalInfoMsgFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ILinkAutoMatchModelMsg.IRivalInfoMsg.Companion.getClass();
        this.roomDelegate = new NullableCachedModelProperty<>(getDataNode(), C2562009uB.LIZIZ, null);
        getDataNode().initWith(reader, C2562009uB.LIZLLL);
    }
}
