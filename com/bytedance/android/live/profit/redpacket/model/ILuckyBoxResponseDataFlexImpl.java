package com.bytedance.android.live.profit.redpacket.model;

import X.C07WH;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.profit.redpacket.model.ILuckyBoxResponseData;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class ILuckyBoxResponseDataFlexImpl extends FlexModelBase<ILuckyBoxResponseData> implements ILuckyBoxResponseData, C07WH {
    public final String activityId;
    public final IImageModel background;
    public NullableCachedModelProperty<IImageModel> backgroundDelegate;
    public final String bizExtra;
    public IImageModel bottomCoverImage;
    public NullableCachedModelProperty<IImageModel> bottomCoverImageDelegate;
    public final long boxId;
    public final String boxIdStr;
    public final int boxStatus;
    public int boxType;
    public final long businessType;
    public long delayTime;
    public List<? extends IMetaDescription> descriptionList;
    public long diamondCount;
    public long displayDuration;
    public ILuckyBoxResponseData.IDressInfo dressInfo;
    public NullableCachedModelProperty<ILuckyBoxResponseData.IDressInfo> dressInfoDelegate;
    public final int flatDuration;
    public final boolean isOfficial;
    public boolean isRiskyOwner;
    public final long joinFrozenDuration;
    public final boolean large;
    public final int priority;
    public final int rushCondition;
    public long sendTime;
    public final long style;
    public final String title;
    public IImageModel topCoverImage;
    public NullableCachedModelProperty<IImageModel> topCoverImageDelegate;
    public final int unpackType;
    public IBaseUser user;
    public NullableCachedModelProperty<IBaseUser> userDelegate;

    @Override // com.bytedance.android.live.profit.redpacket.model.ILuckyBoxResponseData
    public IImageModel getBackground() {
        return this.backgroundDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.redpacket.model.ILuckyBoxResponseData
    public IImageModel getBottomCoverImage() {
        return this.bottomCoverImageDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.redpacket.model.ILuckyBoxResponseData
    public ILuckyBoxResponseData.IDressInfo getDressInfo() {
        return this.dressInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.redpacket.model.ILuckyBoxResponseData
    public IImageModel getTopCoverImage() {
        return this.topCoverImageDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.redpacket.model.ILuckyBoxResponseData
    public IBaseUser getUser() {
        return this.userDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.redpacket.model.ILuckyBoxResponseData
    public void setBottomCoverImage(IImageModel iImageModel) {
        this.bottomCoverImageDelegate.setValue(iImageModel);
    }

    @Override // com.bytedance.android.live.profit.redpacket.model.ILuckyBoxResponseData
    public void setDressInfo(ILuckyBoxResponseData.IDressInfo iDressInfo) {
        this.dressInfoDelegate.setValue(iDressInfo);
    }

    @Override // com.bytedance.android.live.profit.redpacket.model.ILuckyBoxResponseData
    public void setTopCoverImage(IImageModel iImageModel) {
        this.topCoverImageDelegate.setValue(iImageModel);
    }

    @Override // com.bytedance.android.live.profit.redpacket.model.ILuckyBoxResponseData
    public void setUser(IBaseUser iBaseUser) {
        this.userDelegate.setValue(iBaseUser);
    }

    @Override // com.bytedance.android.live.profit.redpacket.model.ILuckyBoxResponseData
    public String getActivityId() {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxResponseData.Companion.getClass();
        return (String) dataNode.get(ILuckyBoxResponseData.Companion.LJJIFFI, "");
    }

    @Override // com.bytedance.android.live.profit.redpacket.model.ILuckyBoxResponseData
    public String getBizExtra() {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxResponseData.Companion.getClass();
        return (String) dataNode.get(ILuckyBoxResponseData.Companion.LJJIII, "");
    }

    @Override // com.bytedance.android.live.profit.redpacket.model.ILuckyBoxResponseData
    public long getBoxId() {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxResponseData.Companion.getClass();
        return ((Long) dataNode.get(ILuckyBoxResponseData.Companion.LIZJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.redpacket.model.ILuckyBoxResponseData
    public String getBoxIdStr() {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxResponseData.Companion.getClass();
        return (String) dataNode.get(ILuckyBoxResponseData.Companion.LIZLLL, "");
    }

    @Override // com.bytedance.android.live.profit.redpacket.model.ILuckyBoxResponseData
    public int getBoxStatus() {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxResponseData.Companion.getClass();
        return ((Integer) dataNode.get(ILuckyBoxResponseData.Companion.LJIILLIIL, 0)).intValue();
    }

    @Override // com.bytedance.android.live.profit.redpacket.model.ILuckyBoxResponseData
    public int getBoxType() {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxResponseData.Companion.getClass();
        return ((Integer) dataNode.get(ILuckyBoxResponseData.Companion.LJI, 0)).intValue();
    }

    @Override // com.bytedance.android.live.profit.redpacket.model.ILuckyBoxResponseData
    public long getBusinessType() {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxResponseData.Companion.getClass();
        return ((Long) dataNode.get(ILuckyBoxResponseData.Companion.LJIJJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.redpacket.model.ILuckyBoxResponseData
    public long getDelayTime() {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxResponseData.Companion.getClass();
        return ((Long) dataNode.get(ILuckyBoxResponseData.Companion.LJFF, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.redpacket.model.ILuckyBoxResponseData
    public List<IMetaDescription> getDescriptionList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxResponseData.Companion.getClass();
        return (List) dataNode.get(ILuckyBoxResponseData.Companion.LJIILJJIL, arrayList);
    }

    @Override // com.bytedance.android.live.profit.redpacket.model.ILuckyBoxResponseData
    public long getDiamondCount() {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxResponseData.Companion.getClass();
        return ((Long) dataNode.get(ILuckyBoxResponseData.Companion.LJIIIIZZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.redpacket.model.ILuckyBoxResponseData
    public long getDisplayDuration() {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxResponseData.Companion.getClass();
        return ((Long) dataNode.get(ILuckyBoxResponseData.Companion.LJIILL, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.redpacket.model.ILuckyBoxResponseData
    public int getFlatDuration() {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxResponseData.Companion.getClass();
        return ((Integer) dataNode.get(ILuckyBoxResponseData.Companion.LJIIZILJ, 0)).intValue();
    }

    @Override // com.bytedance.android.live.profit.redpacket.model.ILuckyBoxResponseData
    public long getJoinFrozenDuration() {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxResponseData.Companion.getClass();
        return ((Long) dataNode.get(ILuckyBoxResponseData.Companion.LJJII, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.redpacket.model.ILuckyBoxResponseData
    public boolean getLarge() {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxResponseData.Companion.getClass();
        return ((Boolean) dataNode.get(ILuckyBoxResponseData.Companion.LJIILIIL, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.live.profit.redpacket.model.ILuckyBoxResponseData
    public int getPriority() {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxResponseData.Companion.getClass();
        return ((Integer) dataNode.get(ILuckyBoxResponseData.Companion.LJIIL, 0)).intValue();
    }

    @Override // com.bytedance.android.live.profit.redpacket.model.ILuckyBoxResponseData
    public int getRushCondition() {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxResponseData.Companion.getClass();
        return ((Integer) dataNode.get(ILuckyBoxResponseData.Companion.LJIJI, 0)).intValue();
    }

    @Override // com.bytedance.android.live.profit.redpacket.model.ILuckyBoxResponseData
    public long getSendTime() {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxResponseData.Companion.getClass();
        return ((Long) dataNode.get(ILuckyBoxResponseData.Companion.LJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.redpacket.model.ILuckyBoxResponseData
    public long getStyle() {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxResponseData.Companion.getClass();
        return ((Long) dataNode.get(ILuckyBoxResponseData.Companion.LJIIIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.redpacket.model.ILuckyBoxResponseData
    public String getTitle() {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxResponseData.Companion.getClass();
        return (String) dataNode.get(ILuckyBoxResponseData.Companion.LJII, "");
    }

    @Override // com.bytedance.android.live.profit.redpacket.model.ILuckyBoxResponseData
    public int getUnpackType() {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxResponseData.Companion.getClass();
        return ((Integer) dataNode.get(ILuckyBoxResponseData.Companion.LJIJ, 0)).intValue();
    }

    @Override // com.bytedance.android.live.profit.redpacket.model.ILuckyBoxResponseData
    public boolean isOfficial() {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxResponseData.Companion.getClass();
        return ((Boolean) dataNode.get(ILuckyBoxResponseData.Companion.LJIIJJI, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.live.profit.redpacket.model.ILuckyBoxResponseData
    public boolean isRiskyOwner() {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxResponseData.Companion.getClass();
        return ((Boolean) dataNode.get(ILuckyBoxResponseData.Companion.LJJ, Boolean.FALSE)).booleanValue();
    }

    public ILuckyBoxResponseDataFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILuckyBoxResponseData.class));
        ILuckyBoxResponseData.Companion.getClass();
        this.userDelegate = new NullableCachedModelProperty<>(getDataNode(), ILuckyBoxResponseData.Companion.LIZIZ, null);
        this.backgroundDelegate = new NullableCachedModelProperty<>(getDataNode(), ILuckyBoxResponseData.Companion.LJIIJ, null);
        this.topCoverImageDelegate = new NullableCachedModelProperty<>(getDataNode(), ILuckyBoxResponseData.Companion.LJIJJLI, null);
        this.bottomCoverImageDelegate = new NullableCachedModelProperty<>(getDataNode(), ILuckyBoxResponseData.Companion.LJIL, null);
        this.dressInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), ILuckyBoxResponseData.Companion.LJJI, null);
    }

    @Override // com.bytedance.android.live.profit.redpacket.model.ILuckyBoxResponseData
    public void setBoxType(int i) {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxResponseData.Companion.getClass();
        dataNode.set(ILuckyBoxResponseData.Companion.LJI, Integer.valueOf(i));
    }

    @Override // com.bytedance.android.live.profit.redpacket.model.ILuckyBoxResponseData
    public void setDelayTime(long j) {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxResponseData.Companion.getClass();
        dataNode.set(ILuckyBoxResponseData.Companion.LJFF, Long.valueOf(j));
    }

    @Override // com.bytedance.android.live.profit.redpacket.model.ILuckyBoxResponseData
    public void setDescriptionList(List<? extends IMetaDescription> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxResponseData.Companion.getClass();
        dataNode.set(ILuckyBoxResponseData.Companion.LJIILJJIL, value);
    }

    @Override // com.bytedance.android.live.profit.redpacket.model.ILuckyBoxResponseData
    public void setDiamondCount(long j) {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxResponseData.Companion.getClass();
        dataNode.set(ILuckyBoxResponseData.Companion.LJIIIIZZ, Long.valueOf(j));
    }

    @Override // com.bytedance.android.live.profit.redpacket.model.ILuckyBoxResponseData
    public void setDisplayDuration(long j) {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxResponseData.Companion.getClass();
        dataNode.set(ILuckyBoxResponseData.Companion.LJIILL, Long.valueOf(j));
    }

    @Override // com.bytedance.android.live.profit.redpacket.model.ILuckyBoxResponseData
    public void setRiskyOwner(boolean z) {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxResponseData.Companion.getClass();
        dataNode.set(ILuckyBoxResponseData.Companion.LJJ, Boolean.valueOf(z));
    }

    @Override // com.bytedance.android.live.profit.redpacket.model.ILuckyBoxResponseData
    public void setSendTime(long j) {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxResponseData.Companion.getClass();
        dataNode.set(ILuckyBoxResponseData.Companion.LJ, Long.valueOf(j));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILuckyBoxResponseDataFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ILuckyBoxResponseData.Companion.getClass();
        this.userDelegate = new NullableCachedModelProperty<>(getDataNode(), ILuckyBoxResponseData.Companion.LIZIZ, null);
        this.backgroundDelegate = new NullableCachedModelProperty<>(getDataNode(), ILuckyBoxResponseData.Companion.LJIIJ, null);
        this.topCoverImageDelegate = new NullableCachedModelProperty<>(getDataNode(), ILuckyBoxResponseData.Companion.LJIJJLI, null);
        this.bottomCoverImageDelegate = new NullableCachedModelProperty<>(getDataNode(), ILuckyBoxResponseData.Companion.LJIL, null);
        this.dressInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), ILuckyBoxResponseData.Companion.LJJI, null);
        getDataNode().initWith(reader, ILuckyBoxResponseData.Companion.LJJIIJ);
    }
}
