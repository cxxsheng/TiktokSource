package com.bytedance.android.livesdk.gift.model;

import X.C07WH;
import X.C0AKX;
import com.bytedance.android.live.api.IImageModel;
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
/* loaded from: classes51.dex */
public class IGiftMarketingInfoFlexImpl extends FlexModelBase<IGiftMarketingInfo> implements IGiftMarketingInfo, C07WH {
    public final int buffMergeType;
    public final IGiftMarketingBtn giftMarketingButton;
    public NullableCachedModelProperty<IGiftMarketingBtn> giftMarketingButtonDelegate;
    public final IImageModel icon;
    public NullableCachedModelProperty<IImageModel> iconDelegate;
    public final IImageModel jumpIcon;
    public NullableCachedModelProperty<IImageModel> jumpIconDelegate;
    public final int leftCount;
    public final List<IRichText> mainTitle;
    public final String mainTitleAfterMission;
    public final IImageModel mainTitleImg;
    public NullableCachedModelProperty<IImageModel> mainTitleImgDelegate;
    public final String marketingType;
    public final List<Long> relatedGiftIds;
    public final String subMarketingType;
    public final String subTitle;
    public final String subTitleSchema;

    @Override // com.bytedance.android.livesdk.gift.model.IGiftMarketingInfo
    public IGiftMarketingBtn getGiftMarketingButton() {
        return this.giftMarketingButtonDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftMarketingInfo
    public IImageModel getIcon() {
        return this.iconDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftMarketingInfo
    public IImageModel getJumpIcon() {
        return this.jumpIconDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftMarketingInfo
    public IImageModel getMainTitleImg() {
        return this.mainTitleImgDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftMarketingInfo
    public int getBuffMergeType() {
        FlexDataNode dataNode = getDataNode();
        IGiftMarketingInfo.Companion.getClass();
        return ((Integer) dataNode.get(C0AKX.LJIIIIZZ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftMarketingInfo
    public int getLeftCount() {
        FlexDataNode dataNode = getDataNode();
        IGiftMarketingInfo.Companion.getClass();
        return ((Integer) dataNode.get(C0AKX.LJI, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftMarketingInfo
    public List<IRichText> getMainTitle() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IGiftMarketingInfo.Companion.getClass();
        return (List) dataNode.get(C0AKX.LIZJ, arrayList);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftMarketingInfo
    public String getMainTitleAfterMission() {
        FlexDataNode dataNode = getDataNode();
        IGiftMarketingInfo.Companion.getClass();
        return (String) dataNode.get(C0AKX.LIZLLL, null);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftMarketingInfo
    public String getMarketingType() {
        FlexDataNode dataNode = getDataNode();
        IGiftMarketingInfo.Companion.getClass();
        return (String) dataNode.get(C0AKX.LJIIIZ, "");
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftMarketingInfo
    public List<Long> getRelatedGiftIds() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IGiftMarketingInfo.Companion.getClass();
        return (List) dataNode.get(C0AKX.LJIILIIL, arrayList);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftMarketingInfo
    public String getSubMarketingType() {
        FlexDataNode dataNode = getDataNode();
        IGiftMarketingInfo.Companion.getClass();
        return (String) dataNode.get(C0AKX.LJIIL, "");
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftMarketingInfo
    public String getSubTitle() {
        FlexDataNode dataNode = getDataNode();
        IGiftMarketingInfo.Companion.getClass();
        return (String) dataNode.get(C0AKX.LJ, null);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftMarketingInfo
    public String getSubTitleSchema() {
        FlexDataNode dataNode = getDataNode();
        IGiftMarketingInfo.Companion.getClass();
        return (String) dataNode.get(C0AKX.LJFF, null);
    }

    public IGiftMarketingInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IGiftMarketingInfo.class));
        IGiftMarketingInfo.Companion.getClass();
        this.iconDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AKX.LIZIZ, null);
        this.giftMarketingButtonDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AKX.LJII, null);
        this.mainTitleImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AKX.LJIIJ, null);
        this.jumpIconDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AKX.LJIIJJI, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IGiftMarketingInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IGiftMarketingInfo.Companion.getClass();
        this.iconDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AKX.LIZIZ, null);
        this.giftMarketingButtonDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AKX.LJII, null);
        this.mainTitleImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AKX.LJIIJ, null);
        this.jumpIconDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AKX.LJIIJJI, null);
        getDataNode().initWith(reader, C0AKX.LJIILJJIL);
    }
}
