package com.bytedance.android.live.liveinteract.plantform.model;

import X.C07WH;
import X.C262290A9o;
import com.bytedance.android.live.api.IImageModel;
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
public class MatchEffectDataFlexImpl extends FlexModelBase<MatchEffectData> implements MatchEffectData, C07WH {
    public IImageModel matchEffect;
    public NullableCachedModelProperty<IImageModel> matchEffectDelegate;
    public boolean showEffect;

    @Override // com.bytedance.android.live.liveinteract.plantform.model.MatchEffectData
    public IImageModel getMatchEffect() {
        return this.matchEffectDelegate.getValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.MatchEffectData
    public void setMatchEffect(IImageModel iImageModel) {
        this.matchEffectDelegate.setValue(iImageModel);
    }

    public MatchEffectDataFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(MatchEffectData.class));
        MatchEffectData.Companion.getClass();
        this.matchEffectDelegate = new NullableCachedModelProperty<>(getDataNode(), C262290A9o.LIZJ, null);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.MatchEffectData
    public boolean getShowEffect() {
        FlexDataNode dataNode = getDataNode();
        MatchEffectData.Companion.getClass();
        return ((Boolean) dataNode.get(C262290A9o.LIZIZ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.MatchEffectData
    public void setShowEffect(boolean z) {
        FlexDataNode dataNode = getDataNode();
        MatchEffectData.Companion.getClass();
        dataNode.set(C262290A9o.LIZIZ, Boolean.valueOf(z));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MatchEffectDataFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        MatchEffectData.Companion.getClass();
        this.matchEffectDelegate = new NullableCachedModelProperty<>(getDataNode(), C262290A9o.LIZJ, null);
        getDataNode().initWith(reader, C262290A9o.LIZLLL);
    }
}
