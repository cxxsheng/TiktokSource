package com.bytedance.android.livesdk.gift.model;

import X.C07WH;
import X.C2564409uZ;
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
public class IGiftInfoFlexImpl extends FlexModelBase<IGiftInfo> implements IGiftInfo, C07WH {
    public long diamondCount;
    public IImageModel giftIcon;
    public NullableCachedModelProperty<IImageModel> giftIconDelegate;
    public long giftId;

    @Override // com.bytedance.android.livesdk.gift.model.IGiftInfo
    public IImageModel getGiftIcon() {
        return this.giftIconDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftInfo
    public void setGiftIcon(IImageModel iImageModel) {
        this.giftIconDelegate.setValue(iImageModel);
    }

    public IGiftInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IGiftInfo.class));
        IGiftInfo.Companion.getClass();
        this.giftIconDelegate = new NullableCachedModelProperty<>(getDataNode(), C2564409uZ.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftInfo
    public long getDiamondCount() {
        FlexDataNode dataNode = getDataNode();
        IGiftInfo.Companion.getClass();
        return ((Long) dataNode.get(C2564409uZ.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftInfo
    public long getGiftId() {
        FlexDataNode dataNode = getDataNode();
        IGiftInfo.Companion.getClass();
        return ((Long) dataNode.get(C2564409uZ.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftInfo
    public void setDiamondCount(long j) {
        FlexDataNode dataNode = getDataNode();
        IGiftInfo.Companion.getClass();
        dataNode.set(C2564409uZ.LIZLLL, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftInfo
    public void setGiftId(long j) {
        FlexDataNode dataNode = getDataNode();
        IGiftInfo.Companion.getClass();
        dataNode.set(C2564409uZ.LIZIZ, Long.valueOf(j));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IGiftInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IGiftInfo.Companion.getClass();
        this.giftIconDelegate = new NullableCachedModelProperty<>(getDataNode(), C2564409uZ.LIZJ, null);
        getDataNode().initWith(reader, C2564409uZ.LJ);
    }
}
