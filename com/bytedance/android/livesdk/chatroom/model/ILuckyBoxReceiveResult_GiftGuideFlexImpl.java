package com.bytedance.android.livesdk.chatroom.model;

import X.C07WH;
import X.C17V3;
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
public class ILuckyBoxReceiveResult_GiftGuideFlexImpl extends FlexModelBase<ILuckyBoxReceiveResult.GiftGuide> implements ILuckyBoxReceiveResult.GiftGuide, C07WH {
    public final IImageModel coinAnimation;
    public NullableCachedModelProperty<IImageModel> coinAnimationDelegate;
    public final long giftCount;
    public final long giftId;
    public final IImageModel giftImage;
    public NullableCachedModelProperty<IImageModel> giftImageDelegate;
    public final String giftName;
    public final long propId;

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxReceiveResult.GiftGuide
    public IImageModel getCoinAnimation() {
        return this.coinAnimationDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxReceiveResult.GiftGuide
    public IImageModel getGiftImage() {
        return this.giftImageDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxReceiveResult.GiftGuide
    public long getGiftCount() {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxReceiveResult.GiftGuide.Companion.getClass();
        return ((Long) dataNode.get(C17V3.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxReceiveResult.GiftGuide
    public long getGiftId() {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxReceiveResult.GiftGuide.Companion.getClass();
        return ((Long) dataNode.get(C17V3.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxReceiveResult.GiftGuide
    public String getGiftName() {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxReceiveResult.GiftGuide.Companion.getClass();
        return (String) dataNode.get(C17V3.LJFF, "");
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxReceiveResult.GiftGuide
    public long getPropId() {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxReceiveResult.GiftGuide.Companion.getClass();
        return ((Long) dataNode.get(C17V3.LIZJ, 0L)).longValue();
    }

    public ILuckyBoxReceiveResult_GiftGuideFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILuckyBoxReceiveResult.GiftGuide.class));
        ILuckyBoxReceiveResult.GiftGuide.Companion.getClass();
        this.giftImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C17V3.LJ, null);
        this.coinAnimationDelegate = new NullableCachedModelProperty<>(getDataNode(), C17V3.LJI, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILuckyBoxReceiveResult_GiftGuideFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ILuckyBoxReceiveResult.GiftGuide.Companion.getClass();
        this.giftImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C17V3.LJ, null);
        this.coinAnimationDelegate = new NullableCachedModelProperty<>(getDataNode(), C17V3.LJI, null);
        getDataNode().initWith(reader, C17V3.LJII);
    }
}
