package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AVM;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.link.model.IBattleAuxiliaryMessage;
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
public class IBattleAuxiliaryMessage_AuxiliaryScoreInfoFlexImpl extends FlexModelBase<IBattleAuxiliaryMessage.AuxiliaryScoreInfo> implements IBattleAuxiliaryMessage.AuxiliaryScoreInfo, C07WH {
    public final String anchorScore;
    public final long anchorScoreInt;
    public final IImageModel auxiliaryImg;
    public CachedModelProperty<IImageModel> auxiliaryImgDelegate;
    public final long auxiliaryType;
    public final long giftId;
    public final long index;

    @Override // com.bytedance.android.livesdk.link.model.IBattleAuxiliaryMessage.AuxiliaryScoreInfo
    public IImageModel getAuxiliaryImg() {
        return this.auxiliaryImgDelegate.getValue();
    }

    public IBattleAuxiliaryMessage_AuxiliaryScoreInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleAuxiliaryMessage.AuxiliaryScoreInfo.class));
        IBattleAuxiliaryMessage.AuxiliaryScoreInfo.Companion.getClass();
        this.auxiliaryImgDelegate = new CachedModelProperty<>(getDataNode(), C0AVM.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleAuxiliaryMessage.AuxiliaryScoreInfo
    public String getAnchorScore() {
        FlexDataNode dataNode = getDataNode();
        IBattleAuxiliaryMessage.AuxiliaryScoreInfo.Companion.getClass();
        return (String) dataNode.get(C0AVM.LIZIZ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleAuxiliaryMessage.AuxiliaryScoreInfo
    public long getAnchorScoreInt() {
        FlexDataNode dataNode = getDataNode();
        IBattleAuxiliaryMessage.AuxiliaryScoreInfo.Companion.getClass();
        return ((Long) dataNode.get(C0AVM.LJI, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleAuxiliaryMessage.AuxiliaryScoreInfo
    public long getAuxiliaryType() {
        FlexDataNode dataNode = getDataNode();
        IBattleAuxiliaryMessage.AuxiliaryScoreInfo.Companion.getClass();
        return ((Long) dataNode.get(C0AVM.LJFF, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleAuxiliaryMessage.AuxiliaryScoreInfo
    public long getGiftId() {
        FlexDataNode dataNode = getDataNode();
        IBattleAuxiliaryMessage.AuxiliaryScoreInfo.Companion.getClass();
        return ((Long) dataNode.get(C0AVM.LJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleAuxiliaryMessage.AuxiliaryScoreInfo
    public long getIndex() {
        FlexDataNode dataNode = getDataNode();
        IBattleAuxiliaryMessage.AuxiliaryScoreInfo.Companion.getClass();
        return ((Long) dataNode.get(C0AVM.LIZLLL, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattleAuxiliaryMessage_AuxiliaryScoreInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IBattleAuxiliaryMessage.AuxiliaryScoreInfo.Companion.getClass();
        this.auxiliaryImgDelegate = new CachedModelProperty<>(getDataNode(), C0AVM.LIZJ, null);
        getDataNode().initWith(reader, C0AVM.LJII);
    }
}
