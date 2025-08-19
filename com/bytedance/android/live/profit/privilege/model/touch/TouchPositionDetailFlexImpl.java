package com.bytedance.android.live.profit.privilege.model.touch;

import X.C07WH;
import X.C21206817s7;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class TouchPositionDetailFlexImpl extends FlexModelBase<TouchPositionDetail> implements TouchPositionDetail, C07WH {
    public DiamondListBannerDetail diamondListBannerDetail;
    public NullableCachedModelProperty<DiamondListBannerDetail> diamondListBannerDetailDelegate;
    public GiftPanelEntranceDetail giftPanelPrivilegeEntranceInfo;
    public NullableCachedModelProperty<GiftPanelEntranceDetail> giftPanelPrivilegeEntranceInfoDelegate;
    public GiftPanelTopDetail giftPanelTopDetail;
    public NullableCachedModelProperty<GiftPanelTopDetail> giftPanelTopDetailDelegate;

    @Override // com.bytedance.android.live.profit.privilege.model.touch.TouchPositionDetail
    public DiamondListBannerDetail getDiamondListBannerDetail() {
        return this.diamondListBannerDetailDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.TouchPositionDetail
    public GiftPanelEntranceDetail getGiftPanelPrivilegeEntranceInfo() {
        return this.giftPanelPrivilegeEntranceInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.TouchPositionDetail
    public GiftPanelTopDetail getGiftPanelTopDetail() {
        return this.giftPanelTopDetailDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.TouchPositionDetail
    public void setDiamondListBannerDetail(DiamondListBannerDetail diamondListBannerDetail) {
        this.diamondListBannerDetailDelegate.setValue(diamondListBannerDetail);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.TouchPositionDetail
    public void setGiftPanelPrivilegeEntranceInfo(GiftPanelEntranceDetail giftPanelEntranceDetail) {
        this.giftPanelPrivilegeEntranceInfoDelegate.setValue(giftPanelEntranceDetail);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.TouchPositionDetail
    public void setGiftPanelTopDetail(GiftPanelTopDetail giftPanelTopDetail) {
        this.giftPanelTopDetailDelegate.setValue(giftPanelTopDetail);
    }

    public TouchPositionDetailFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(TouchPositionDetail.class));
        TouchPositionDetail.Companion.getClass();
        this.giftPanelTopDetailDelegate = new NullableCachedModelProperty<>(getDataNode(), C21206817s7.LIZIZ, null);
        this.diamondListBannerDetailDelegate = new NullableCachedModelProperty<>(getDataNode(), C21206817s7.LIZJ, null);
        this.giftPanelPrivilegeEntranceInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C21206817s7.LIZLLL, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TouchPositionDetailFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        TouchPositionDetail.Companion.getClass();
        this.giftPanelTopDetailDelegate = new NullableCachedModelProperty<>(getDataNode(), C21206817s7.LIZIZ, null);
        this.diamondListBannerDetailDelegate = new NullableCachedModelProperty<>(getDataNode(), C21206817s7.LIZJ, null);
        this.giftPanelPrivilegeEntranceInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C21206817s7.LIZLLL, null);
        getDataNode().initWith(reader, C21206817s7.LJ);
    }
}
