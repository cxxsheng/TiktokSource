package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0ACO;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ILinkStatsMetaFlexImpl extends FlexModelBase<ILinkStatsMeta> implements ILinkStatsMeta, C07WH {
    public final boolean battleDisplayEntrance;
    public final boolean forbidApplyFromOther;
    public final boolean forbidInviteByGeneral;
    public final IMultiPKModeInfo multiPKModeInfo;
    public NullableCachedModelProperty<IMultiPKModeInfo> multiPKModeInfoDelegate;
    public final ILinkmicUIConfig uiConfig;
    public CachedModelProperty<ILinkmicUIConfig> uiConfigDelegate;

    @Override // com.bytedance.android.livesdk.link.model.ILinkStatsMeta
    public IMultiPKModeInfo getMultiPKModeInfo() {
        return this.multiPKModeInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkStatsMeta
    public ILinkmicUIConfig getUiConfig() {
        return this.uiConfigDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkStatsMeta
    public boolean getBattleDisplayEntrance() {
        FlexDataNode dataNode = getDataNode();
        ILinkStatsMeta.Companion.getClass();
        return ((Boolean) dataNode.get(C0ACO.LIZJ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkStatsMeta
    public boolean getForbidApplyFromOther() {
        FlexDataNode dataNode = getDataNode();
        ILinkStatsMeta.Companion.getClass();
        return ((Boolean) dataNode.get(C0ACO.LJ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkStatsMeta
    public boolean getForbidInviteByGeneral() {
        FlexDataNode dataNode = getDataNode();
        ILinkStatsMeta.Companion.getClass();
        return ((Boolean) dataNode.get(C0ACO.LIZLLL, Boolean.FALSE)).booleanValue();
    }

    public ILinkStatsMetaFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILinkStatsMeta.class));
        ILinkStatsMeta.Companion.getClass();
        this.multiPKModeInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C0ACO.LIZIZ, null);
        this.uiConfigDelegate = new CachedModelProperty<>(getDataNode(), C0ACO.LJFF, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILinkStatsMetaFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ILinkStatsMeta.Companion.getClass();
        this.multiPKModeInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C0ACO.LIZIZ, null);
        this.uiConfigDelegate = new CachedModelProperty<>(getDataNode(), C0ACO.LJFF, null);
        getDataNode().initWith(reader, C0ACO.LJI);
    }
}
