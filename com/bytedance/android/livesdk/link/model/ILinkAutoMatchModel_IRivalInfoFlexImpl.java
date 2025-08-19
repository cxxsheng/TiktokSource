package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C268200AWh;
import com.bytedance.android.livesdk.link.model.ILinkAutoMatchModel;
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
public class ILinkAutoMatchModel_IRivalInfoFlexImpl extends FlexModelBase<ILinkAutoMatchModel.IRivalInfo> implements ILinkAutoMatchModel.IRivalInfo, C07WH {
    public final IRoom room;
    public NullableCachedModelProperty<IRoom> roomDelegate;
    public final String userId;

    @Override // com.bytedance.android.livesdk.link.model.ILinkAutoMatchModel.IRivalInfo
    public IRoom getRoom() {
        return this.roomDelegate.getValue();
    }

    public ILinkAutoMatchModel_IRivalInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILinkAutoMatchModel.IRivalInfo.class));
        ILinkAutoMatchModel.IRivalInfo.Companion.getClass();
        this.roomDelegate = new NullableCachedModelProperty<>(getDataNode(), C268200AWh.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkAutoMatchModel.IRivalInfo
    public String getUserId() {
        FlexDataNode dataNode = getDataNode();
        ILinkAutoMatchModel.IRivalInfo.Companion.getClass();
        Long l = (Long) dataNode.get(C268200AWh.LIZJ, null);
        if (l == null) {
            return null;
        }
        return l.toString();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILinkAutoMatchModel_IRivalInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ILinkAutoMatchModel.IRivalInfo.Companion.getClass();
        this.roomDelegate = new NullableCachedModelProperty<>(getDataNode(), C268200AWh.LIZIZ, null);
        getDataNode().initWith(reader, C268200AWh.LIZLLL);
    }
}
