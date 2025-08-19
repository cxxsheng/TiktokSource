package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C268360AWx;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IScoreInfoFlexImpl extends FlexModelBase<IScoreInfo> implements IScoreInfo, C07WH {
    public final String barColor;
    public final IText desc;
    public CachedModelProperty<IText> descDelegate;
    public final double progress;
    public final boolean showProgress;

    @Override // com.bytedance.android.livesdk.link.model.IScoreInfo
    public IText getDesc() {
        return this.descDelegate.getValue();
    }

    public IScoreInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IScoreInfo.class));
        IScoreInfo.Companion.getClass();
        this.descDelegate = new CachedModelProperty<>(getDataNode(), C268360AWx.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IScoreInfo
    public String getBarColor() {
        FlexDataNode dataNode = getDataNode();
        IScoreInfo.Companion.getClass();
        return (String) dataNode.get(C268360AWx.LJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IScoreInfo
    public double getProgress() {
        FlexDataNode dataNode = getDataNode();
        IScoreInfo.Companion.getClass();
        return ((Double) dataNode.get(C268360AWx.LIZIZ, Double.valueOf(0.0d))).doubleValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IScoreInfo
    public boolean getShowProgress() {
        FlexDataNode dataNode = getDataNode();
        IScoreInfo.Companion.getClass();
        return ((Boolean) dataNode.get(C268360AWx.LIZLLL, Boolean.FALSE)).booleanValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IScoreInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IScoreInfo.Companion.getClass();
        this.descDelegate = new CachedModelProperty<>(getDataNode(), C268360AWx.LIZJ, null);
        getDataNode().initWith(reader, C268360AWx.LJFF);
    }
}
