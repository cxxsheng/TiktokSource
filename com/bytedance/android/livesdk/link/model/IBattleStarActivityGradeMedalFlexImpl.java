package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AVH;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IBattleStarActivityGradeMedalFlexImpl extends FlexModelBase<IBattleStarActivityGradeMedal> implements IBattleStarActivityGradeMedal, C07WH {
    public final IImageModel gradeMedal;
    public NullableCachedModelProperty<IImageModel> gradeMedalDelegate;
    public final IImageModel levelImage;
    public NullableCachedModelProperty<IImageModel> levelImageDelegate;

    @Override // com.bytedance.android.livesdk.link.model.IBattleStarActivityGradeMedal
    public IImageModel getGradeMedal() {
        return this.gradeMedalDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleStarActivityGradeMedal
    public IImageModel getLevelImage() {
        return this.levelImageDelegate.getValue();
    }

    public IBattleStarActivityGradeMedalFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleStarActivityGradeMedal.class));
        IBattleStarActivityGradeMedal.Companion.getClass();
        this.gradeMedalDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AVH.LIZIZ, null);
        this.levelImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AVH.LIZJ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattleStarActivityGradeMedalFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IBattleStarActivityGradeMedal.Companion.getClass();
        this.gradeMedalDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AVH.LIZIZ, null);
        this.levelImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AVH.LIZJ, null);
        getDataNode().initWith(reader, C0AVH.LIZLLL);
    }
}
