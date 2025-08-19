package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AWH;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IRecommendAutoMatchInfoConfigFlexImpl extends FlexModelBase<IRecommendAutoMatchInfoConfig> implements IRecommendAutoMatchInfoConfig, C07WH {
    public long inviteLimitSec;
    public long pkAutoMatchIndex;

    public IRecommendAutoMatchInfoConfigFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IRecommendAutoMatchInfoConfig.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IRecommendAutoMatchInfoConfig, X.InterfaceC20984616xN
    public long getInviteLimitSec() {
        FlexDataNode dataNode = getDataNode();
        IRecommendAutoMatchInfoConfig.Companion.getClass();
        return ((Long) dataNode.get(C0AWH.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRecommendAutoMatchInfoConfig, X.InterfaceC20984616xN
    public long getPkAutoMatchIndex() {
        FlexDataNode dataNode = getDataNode();
        IRecommendAutoMatchInfoConfig.Companion.getClass();
        return ((Long) dataNode.get(C0AWH.LIZJ, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IRecommendAutoMatchInfoConfigFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IRecommendAutoMatchInfoConfig.Companion.getClass();
        dataNode.initWith(reader, C0AWH.LIZLLL);
    }

    @Override // com.bytedance.android.livesdk.link.model.IRecommendAutoMatchInfoConfig
    public void setInviteLimitSec(long j) {
        FlexDataNode dataNode = getDataNode();
        IRecommendAutoMatchInfoConfig.Companion.getClass();
        dataNode.set(C0AWH.LIZIZ, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.link.model.IRecommendAutoMatchInfoConfig
    public void setPkAutoMatchIndex(long j) {
        FlexDataNode dataNode = getDataNode();
        IRecommendAutoMatchInfoConfig.Companion.getClass();
        dataNode.set(C0AWH.LIZJ, Long.valueOf(j));
    }
}
