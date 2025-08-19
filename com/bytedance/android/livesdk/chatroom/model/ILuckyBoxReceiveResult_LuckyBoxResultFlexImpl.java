package com.bytedance.android.livesdk.chatroom.model;

import X.C07WH;
import X.C17V0;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.chatroom.model.ILuckyBoxReceiveResult;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class ILuckyBoxReceiveResult_LuckyBoxResultFlexImpl extends FlexModelBase<ILuckyBoxReceiveResult.LuckyBoxResult> implements ILuckyBoxReceiveResult.LuckyBoxResult, C07WH {
    public final String bizExtra;
    public final ILuckyBoxBonus bonus;
    public NullableCachedModelProperty<ILuckyBoxBonus> bonusDelegate;
    public final long boxId;
    public final String boxIdStr;
    public int boxType;
    public long cashCount;
    public long diamondCount;
    public final ILuckyBoxReceiveResult.LuckyBoxExpandAward expandAward;
    public NullableCachedModelProperty<ILuckyBoxReceiveResult.LuckyBoxExpandAward> expandAwardDelegate;
    public ILuckyBoxReceiveResult.GiftGuide giftGuide;
    public NullableCachedModelProperty<ILuckyBoxReceiveResult.GiftGuide> giftGuideDelegate;
    public long giftId;
    public String giftName;
    public IImageModel image;
    public NullableCachedModelProperty<IImageModel> imageDelegate;
    public final boolean succeed;
    public String text;

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxReceiveResult.LuckyBoxResult
    public ILuckyBoxBonus getBonus() {
        return this.bonusDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxReceiveResult.LuckyBoxResult
    public ILuckyBoxReceiveResult.LuckyBoxExpandAward getExpandAward() {
        return this.expandAwardDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxReceiveResult.LuckyBoxResult
    public ILuckyBoxReceiveResult.GiftGuide getGiftGuide() {
        return this.giftGuideDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxReceiveResult.LuckyBoxResult
    public IImageModel getImage() {
        return this.imageDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxReceiveResult.LuckyBoxResult
    public void setGiftGuide(ILuckyBoxReceiveResult.GiftGuide giftGuide) {
        this.giftGuideDelegate.setValue(giftGuide);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxReceiveResult.LuckyBoxResult
    public void setImage(IImageModel iImageModel) {
        this.imageDelegate.setValue(iImageModel);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxReceiveResult.LuckyBoxResult
    public String getBizExtra() {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxReceiveResult.LuckyBoxResult.Companion.getClass();
        return (String) dataNode.get(C17V0.LJIILJJIL, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxReceiveResult.LuckyBoxResult
    public long getBoxId() {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxReceiveResult.LuckyBoxResult.Companion.getClass();
        return ((Long) dataNode.get(C17V0.LIZJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxReceiveResult.LuckyBoxResult
    public String getBoxIdStr() {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxReceiveResult.LuckyBoxResult.Companion.getClass();
        return (String) dataNode.get(C17V0.LIZLLL, "");
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxReceiveResult.LuckyBoxResult
    public int getBoxType() {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxReceiveResult.LuckyBoxResult.Companion.getClass();
        return ((Integer) dataNode.get(C17V0.LJ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxReceiveResult.LuckyBoxResult
    public long getCashCount() {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxReceiveResult.LuckyBoxResult.Companion.getClass();
        return ((Long) dataNode.get(C17V0.LJIIIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxReceiveResult.LuckyBoxResult
    public long getDiamondCount() {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxReceiveResult.LuckyBoxResult.Companion.getClass();
        return ((Long) dataNode.get(C17V0.LJFF, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxReceiveResult.LuckyBoxResult
    public long getGiftId() {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxReceiveResult.LuckyBoxResult.Companion.getClass();
        return ((Long) dataNode.get(C17V0.LJI, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxReceiveResult.LuckyBoxResult
    public String getGiftName() {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxReceiveResult.LuckyBoxResult.Companion.getClass();
        return (String) dataNode.get(C17V0.LJIIJ, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxReceiveResult.LuckyBoxResult
    public boolean getSucceed() {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxReceiveResult.LuckyBoxResult.Companion.getClass();
        return ((Boolean) dataNode.get(C17V0.LIZIZ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxReceiveResult.LuckyBoxResult
    public String getText() {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxReceiveResult.LuckyBoxResult.Companion.getClass();
        return (String) dataNode.get(C17V0.LJIIIIZZ, null);
    }

    public ILuckyBoxReceiveResult_LuckyBoxResultFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILuckyBoxReceiveResult.LuckyBoxResult.class));
        ILuckyBoxReceiveResult.LuckyBoxResult.Companion.getClass();
        this.imageDelegate = new NullableCachedModelProperty<>(getDataNode(), C17V0.LJII, null);
        this.giftGuideDelegate = new NullableCachedModelProperty<>(getDataNode(), C17V0.LJIIJJI, null);
        this.expandAwardDelegate = new NullableCachedModelProperty<>(getDataNode(), C17V0.LJIIL, null);
        this.bonusDelegate = new NullableCachedModelProperty<>(getDataNode(), C17V0.LJIILIIL, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxReceiveResult.LuckyBoxResult
    public void setGiftName(String str) {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxReceiveResult.LuckyBoxResult.Companion.getClass();
        dataNode.set(C17V0.LJIIJ, str);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxReceiveResult.LuckyBoxResult
    public void setText(String str) {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxReceiveResult.LuckyBoxResult.Companion.getClass();
        dataNode.set(C17V0.LJIIIIZZ, str);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxReceiveResult.LuckyBoxResult
    public void setBoxType(int i) {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxReceiveResult.LuckyBoxResult.Companion.getClass();
        dataNode.set(C17V0.LJ, Integer.valueOf(i));
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxReceiveResult.LuckyBoxResult
    public void setCashCount(long j) {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxReceiveResult.LuckyBoxResult.Companion.getClass();
        dataNode.set(C17V0.LJIIIZ, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxReceiveResult.LuckyBoxResult
    public void setDiamondCount(long j) {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxReceiveResult.LuckyBoxResult.Companion.getClass();
        dataNode.set(C17V0.LJFF, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxReceiveResult.LuckyBoxResult
    public void setGiftId(long j) {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxReceiveResult.LuckyBoxResult.Companion.getClass();
        dataNode.set(C17V0.LJI, Long.valueOf(j));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILuckyBoxReceiveResult_LuckyBoxResultFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ILuckyBoxReceiveResult.LuckyBoxResult.Companion.getClass();
        this.imageDelegate = new NullableCachedModelProperty<>(getDataNode(), C17V0.LJII, null);
        this.giftGuideDelegate = new NullableCachedModelProperty<>(getDataNode(), C17V0.LJIIJJI, null);
        this.expandAwardDelegate = new NullableCachedModelProperty<>(getDataNode(), C17V0.LJIIL, null);
        this.bonusDelegate = new NullableCachedModelProperty<>(getDataNode(), C17V0.LJIILIIL, null);
        getDataNode().initWith(reader, C17V0.LJIILL);
    }
}
