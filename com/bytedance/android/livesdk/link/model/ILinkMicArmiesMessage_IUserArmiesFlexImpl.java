package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C2528109oi;
import com.bytedance.android.livesdk.link.model.ILinkMicArmiesMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ILinkMicArmiesMessage_IUserArmiesFlexImpl extends FlexModelBase<ILinkMicArmiesMessage.IUserArmies> implements ILinkMicArmiesMessage.IUserArmies, C07WH {
    public List<? extends ILinkMicArmiesMessage.IUserArmies.IUserArmy> userArmies;

    public ILinkMicArmiesMessage_IUserArmiesFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILinkMicArmiesMessage.IUserArmies.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicArmiesMessage.IUserArmies
    public List<ILinkMicArmiesMessage.IUserArmies.IUserArmy> getUserArmies() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        ILinkMicArmiesMessage.IUserArmies.Companion.getClass();
        return (List) dataNode.get(C2528109oi.LIZIZ, arrayList);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILinkMicArmiesMessage_IUserArmiesFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        ILinkMicArmiesMessage.IUserArmies.Companion.getClass();
        dataNode.initWith(reader, C2528109oi.LIZJ);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicArmiesMessage.IUserArmies
    public void setUserArmies(List<? extends ILinkMicArmiesMessage.IUserArmies.IUserArmy> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        ILinkMicArmiesMessage.IUserArmies.Companion.getClass();
        dataNode.set(C2528109oi.LIZIZ, value);
    }
}
