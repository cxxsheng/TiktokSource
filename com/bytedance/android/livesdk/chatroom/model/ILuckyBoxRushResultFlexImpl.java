package com.bytedance.android.livesdk.chatroom.model;

import X.C07WH;
import X.C17V5;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.chatroom.model.ILuckyBoxRushResult;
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
public class ILuckyBoxRushResultFlexImpl extends FlexModelBase<ILuckyBoxRushResult> implements ILuckyBoxRushResult, C07WH {
    public int boxType;
    public long cashCount;
    public long diamondCount;
    public final boolean expired;
    public ILuckyBoxRushResult.GiftGuide giftGuide;
    public NullableCachedModelProperty<ILuckyBoxRushResult.GiftGuide> giftGuideDelegate;
    public long giftId;
    public String giftName;
    public IImageModel image;
    public NullableCachedModelProperty<IImageModel> imageDelegate;
    public final boolean succeed;
    public String text;

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxRushResult
    public ILuckyBoxRushResult.GiftGuide getGiftGuide() {
        return this.giftGuideDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxRushResult
    public IImageModel getImage() {
        return this.imageDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxRushResult
    public void setGiftGuide(ILuckyBoxRushResult.GiftGuide giftGuide) {
        this.giftGuideDelegate.setValue(giftGuide);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxRushResult
    public void setImage(IImageModel iImageModel) {
        this.imageDelegate.setValue(iImageModel);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxRushResult
    public int getBoxType() {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxRushResult.Companion.getClass();
        return ((Integer) dataNode.get(C17V5.LJII, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxRushResult
    public long getCashCount() {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxRushResult.Companion.getClass();
        return ((Long) dataNode.get(C17V5.LJI, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxRushResult
    public long getDiamondCount() {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxRushResult.Companion.getClass();
        return ((Long) dataNode.get(C17V5.LJFF, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxRushResult
    public boolean getExpired() {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxRushResult.Companion.getClass();
        return ((Boolean) dataNode.get(C17V5.LIZJ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxRushResult
    public long getGiftId() {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxRushResult.Companion.getClass();
        return ((Long) dataNode.get(C17V5.LJIIIIZZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxRushResult
    public String getGiftName() {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxRushResult.Companion.getClass();
        return (String) dataNode.get(C17V5.LJIIIZ, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxRushResult
    public boolean getSucceed() {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxRushResult.Companion.getClass();
        return ((Boolean) dataNode.get(C17V5.LIZIZ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxRushResult
    public String getText() {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxRushResult.Companion.getClass();
        return (String) dataNode.get(C17V5.LJ, null);
    }

    public ILuckyBoxRushResultFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILuckyBoxRushResult.class));
        ILuckyBoxRushResult.Companion.getClass();
        this.imageDelegate = new NullableCachedModelProperty<>(getDataNode(), C17V5.LIZLLL, null);
        this.giftGuideDelegate = new NullableCachedModelProperty<>(getDataNode(), C17V5.LJIIJ, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxRushResult
    public void setGiftName(String str) {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxRushResult.Companion.getClass();
        dataNode.set(C17V5.LJIIIZ, str);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxRushResult
    public void setText(String str) {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxRushResult.Companion.getClass();
        dataNode.set(C17V5.LJ, str);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxRushResult
    public void setBoxType(int i) {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxRushResult.Companion.getClass();
        dataNode.set(C17V5.LJII, Integer.valueOf(i));
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxRushResult
    public void setCashCount(long j) {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxRushResult.Companion.getClass();
        dataNode.set(C17V5.LJI, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxRushResult
    public void setDiamondCount(long j) {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxRushResult.Companion.getClass();
        dataNode.set(C17V5.LJFF, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxRushResult
    public void setGiftId(long j) {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxRushResult.Companion.getClass();
        dataNode.set(C17V5.LJIIIIZZ, Long.valueOf(j));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILuckyBoxRushResultFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ILuckyBoxRushResult.Companion.getClass();
        this.imageDelegate = new NullableCachedModelProperty<>(getDataNode(), C17V5.LIZLLL, null);
        this.giftGuideDelegate = new NullableCachedModelProperty<>(getDataNode(), C17V5.LJIIJ, null);
        getDataNode().initWith(reader, C17V5.LJIIJJI);
    }
}
