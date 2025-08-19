package com.bytedance.android.live.base.model.user;

import X.C07WH;
import X.C0AKL;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ISubscribeFlexImpl extends FlexModelBase<ISubscribe> implements ISubscribe, C07WH {
    public final long buyType;
    public final long identityType;
    public final boolean isMember;
    public final long level;
    public final long open;

    public ISubscribeFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ISubscribe.class));
    }

    @Override // com.bytedance.android.live.base.model.user.ISubscribe
    public long getBuyType() {
        FlexDataNode dataNode = getDataNode();
        ISubscribe.Companion.getClass();
        return ((Long) dataNode.get(C0AKL.LJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.base.model.user.ISubscribe
    public long getIdentityType() {
        FlexDataNode dataNode = getDataNode();
        ISubscribe.Companion.getClass();
        return ((Long) dataNode.get(C0AKL.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.base.model.user.ISubscribe
    public long getLevel() {
        FlexDataNode dataNode = getDataNode();
        ISubscribe.Companion.getClass();
        return ((Long) dataNode.get(C0AKL.LIZJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.base.model.user.ISubscribe
    public long getOpen() {
        FlexDataNode dataNode = getDataNode();
        ISubscribe.Companion.getClass();
        return ((Long) dataNode.get(C0AKL.LJFF, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.base.model.user.ISubscribe
    public boolean isMember() {
        FlexDataNode dataNode = getDataNode();
        ISubscribe.Companion.getClass();
        return ((Boolean) dataNode.get(C0AKL.LIZIZ, Boolean.FALSE)).booleanValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ISubscribeFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        ISubscribe.Companion.getClass();
        dataNode.initWith(reader, C0AKL.LJI);
    }
}
