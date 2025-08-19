package com.bytedance.android.livesdk.chatroom.model;

import X.C07WH;
import X.C21076817Tf;
import X.C21248617yr;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.chatroom.model.ILuckyBoxRushResult;
import com.bytedance.android.livesdk.chatroom.model.IMainLuckyBoxRushResult;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class IMainLuckyBoxRushResultExtensionImpl extends ModelExtensionBase<ILuckyBoxRushResult, IMainLuckyBoxRushResult> implements IMainLuckyBoxRushResult, C07WH {
    public final String dressId;
    public final IMainLuckyBoxRushResult.ExpandAward expandAward;
    public NullableCachedModelProperty<IMainLuckyBoxRushResult.ExpandAward> expandAwardDelegate;

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxRushResult
    public final int getBoxType() {
        return getFlexInstance().getBoxType();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxRushResult
    public final long getCashCount() {
        return getFlexInstance().getCashCount();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxRushResult
    public final long getDiamondCount() {
        return getFlexInstance().getDiamondCount();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IMainLuckyBoxRushResult
    public IMainLuckyBoxRushResult.ExpandAward getExpandAward() {
        return this.expandAwardDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxRushResult
    public final boolean getExpired() {
        return getFlexInstance().getExpired();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxRushResult
    public final ILuckyBoxRushResult.GiftGuide getGiftGuide() {
        return getFlexInstance().getGiftGuide();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxRushResult
    public final long getGiftId() {
        return getFlexInstance().getGiftId();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxRushResult
    public final String getGiftName() {
        return getFlexInstance().getGiftName();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxRushResult
    public final IImageModel getImage() {
        return getFlexInstance().getImage();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxRushResult
    public final boolean getSucceed() {
        return getFlexInstance().getSucceed();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxRushResult
    public final String getText() {
        return getFlexInstance().getText();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxRushResult
    public final void setBoxType(int i) {
        getFlexInstance().setBoxType(i);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxRushResult
    public final void setCashCount(long j) {
        getFlexInstance().setCashCount(j);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxRushResult
    public final void setDiamondCount(long j) {
        getFlexInstance().setDiamondCount(j);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxRushResult
    public final void setGiftGuide(ILuckyBoxRushResult.GiftGuide giftGuide) {
        getFlexInstance().setGiftGuide(giftGuide);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxRushResult
    public final void setGiftId(long j) {
        getFlexInstance().setGiftId(j);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxRushResult
    public final void setGiftName(String str) {
        getFlexInstance().setGiftName(str);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxRushResult
    public final void setImage(IImageModel iImageModel) {
        getFlexInstance().setImage(iImageModel);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxRushResult
    public final void setText(String str) {
        getFlexInstance().setText(str);
    }

    public IMainLuckyBoxRushResultExtensionImpl() {
        this((ILuckyBoxRushResult) ((FlexModel) C21248617yr.LIZLLL(ILuckyBoxRushResult.class)));
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IMainLuckyBoxRushResult
    public String getDressId() {
        FlexDataNode dataNode = getDataNode();
        IMainLuckyBoxRushResult.Companion.getClass();
        return (String) dataNode.get(C21076817Tf.LIZJ, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMainLuckyBoxRushResultExtensionImpl(ILuckyBoxRushResult flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        IMainLuckyBoxRushResult.Companion.getClass();
        this.expandAwardDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C21076817Tf.LIZIZ, null);
    }
}
