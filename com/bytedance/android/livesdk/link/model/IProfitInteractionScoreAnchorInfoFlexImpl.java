package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C267630AUc;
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
public class IProfitInteractionScoreAnchorInfoFlexImpl extends FlexModelBase<IProfitInteractionScoreAnchorInfo> implements IProfitInteractionScoreAnchorInfo, C07WH {
    public final boolean reachScoreThreshold;
    public final String scoreStr;
    public final IProfitInteractionSetting setting;
    public NullableCachedModelProperty<IProfitInteractionSetting> settingDelegate;

    @Override // com.bytedance.android.livesdk.link.model.IProfitInteractionScoreAnchorInfo
    public IProfitInteractionSetting getSetting() {
        return this.settingDelegate.getValue();
    }

    public IProfitInteractionScoreAnchorInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IProfitInteractionScoreAnchorInfo.class));
        IProfitInteractionScoreAnchorInfo.Companion.getClass();
        this.settingDelegate = new NullableCachedModelProperty<>(getDataNode(), C267630AUc.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IProfitInteractionScoreAnchorInfo
    public boolean getReachScoreThreshold() {
        FlexDataNode dataNode = getDataNode();
        IProfitInteractionScoreAnchorInfo.Companion.getClass();
        return ((Boolean) dataNode.get(C267630AUc.LIZLLL, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IProfitInteractionScoreAnchorInfo
    public String getScoreStr() {
        FlexDataNode dataNode = getDataNode();
        IProfitInteractionScoreAnchorInfo.Companion.getClass();
        return (String) dataNode.get(C267630AUc.LIZIZ, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IProfitInteractionScoreAnchorInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IProfitInteractionScoreAnchorInfo.Companion.getClass();
        this.settingDelegate = new NullableCachedModelProperty<>(getDataNode(), C267630AUc.LIZJ, null);
        getDataNode().initWith(reader, C267630AUc.LJ);
    }
}
