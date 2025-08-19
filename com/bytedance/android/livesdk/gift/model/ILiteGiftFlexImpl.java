package com.bytedance.android.livesdk.gift.model;

import X.C07WH;
import X.C0AXN;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ILiteGiftFlexImpl extends FlexModelBase<ILiteGift> implements ILiteGift, C07WH {
    public final int afterSendAction;
    public final List<Long> assetIds;
    public final String bannerScheme;
    public final int bizType;
    public final boolean combo;
    public final String describe;
    public final int diamondCount;
    public final boolean disableWishList;
    public final long duration;
    public final String eventName;
    public final boolean forFirstRecharge;
    public final long giftEndingTime;
    public final List<GiftGroupInfo> giftGroupList;
    public final IGiftImage giftImage;
    public NullableCachedModelProperty<IGiftImage> giftImageDelegate;
    public final GiftMsgBoard giftMsgBoard;
    public NullableCachedModelProperty<GiftMsgBoard> giftMsgBoardDelegate;
    public final GiftPreviewInfo giftPreviewInfo;
    public NullableCachedModelProperty<GiftPreviewInfo> giftPreviewInfoDelegate;
    public final int giftSource;
    public final long id;
    public final boolean isDisplayedOnPanel;
    public final boolean isForFansClub;
    public final IGiftImage leftLogoGiftImage;
    public NullableCachedModelProperty<IGiftImage> leftLogoGiftImageDelegate;
    public final String name;
    public final List<Long> optionalAssetIds;
    public final long primaryEffectId;
    public final long reqExtraType;
    public final long selectedDynamicEffect;
    public final String sortExtra;
    public final Map<String, Long> specialEffects;
    public final List<String> triggerWords;
    public final int type;
    public final IGiftImage webpGiftImage;
    public NullableCachedModelProperty<IGiftImage> webpGiftImageDelegate;

    @Override // com.bytedance.android.livesdk.gift.model.ILiteGift
    public IGiftImage getGiftImage() {
        return this.giftImageDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.ILiteGift
    public GiftMsgBoard getGiftMsgBoard() {
        return this.giftMsgBoardDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.ILiteGift
    public GiftPreviewInfo getGiftPreviewInfo() {
        return this.giftPreviewInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.ILiteGift
    public IGiftImage getLeftLogoGiftImage() {
        return this.leftLogoGiftImageDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.ILiteGift
    public IGiftImage getWebpGiftImage() {
        return this.webpGiftImageDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.ILiteGift
    public int getAfterSendAction() {
        FlexDataNode dataNode = getDataNode();
        ILiteGift.Companion.getClass();
        return ((Integer) dataNode.get(C0AXN.LJIJ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.ILiteGift
    public List<Long> getAssetIds() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        ILiteGift.Companion.getClass();
        return (List) dataNode.get(C0AXN.LJIILJJIL, arrayList);
    }

    @Override // com.bytedance.android.livesdk.gift.model.ILiteGift
    public String getBannerScheme() {
        FlexDataNode dataNode = getDataNode();
        ILiteGift.Companion.getClass();
        return (String) dataNode.get(C0AXN.LJIL, "");
    }

    @Override // com.bytedance.android.livesdk.gift.model.ILiteGift
    public int getBizType() {
        FlexDataNode dataNode = getDataNode();
        ILiteGift.Companion.getClass();
        return ((Integer) dataNode.get(C0AXN.LJFF, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.ILiteGift
    public boolean getCombo() {
        FlexDataNode dataNode = getDataNode();
        ILiteGift.Companion.getClass();
        return ((Boolean) dataNode.get(C0AXN.LJJIII, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.ILiteGift
    public String getDescribe() {
        FlexDataNode dataNode = getDataNode();
        ILiteGift.Companion.getClass();
        return (String) dataNode.get(C0AXN.LJIIJJI, "");
    }

    @Override // com.bytedance.android.livesdk.gift.model.ILiteGift
    public int getDiamondCount() {
        FlexDataNode dataNode = getDataNode();
        ILiteGift.Companion.getClass();
        return ((Integer) dataNode.get(C0AXN.LJ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.ILiteGift
    public boolean getDisableWishList() {
        FlexDataNode dataNode = getDataNode();
        ILiteGift.Companion.getClass();
        return ((Boolean) dataNode.get(C0AXN.LJJIIZ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.ILiteGift
    public long getDuration() {
        FlexDataNode dataNode = getDataNode();
        ILiteGift.Companion.getClass();
        return ((Long) dataNode.get(C0AXN.LJIIJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.ILiteGift
    public String getEventName() {
        FlexDataNode dataNode = getDataNode();
        ILiteGift.Companion.getClass();
        return (String) dataNode.get(C0AXN.LJJIIJZLJL, "");
    }

    @Override // com.bytedance.android.livesdk.gift.model.ILiteGift
    public boolean getForFirstRecharge() {
        FlexDataNode dataNode = getDataNode();
        ILiteGift.Companion.getClass();
        return ((Boolean) dataNode.get(C0AXN.LJJIIJ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.ILiteGift
    public long getGiftEndingTime() {
        FlexDataNode dataNode = getDataNode();
        ILiteGift.Companion.getClass();
        return ((Long) dataNode.get(C0AXN.LJIJJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.ILiteGift
    public List<GiftGroupInfo> getGiftGroupList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        ILiteGift.Companion.getClass();
        return (List) dataNode.get(C0AXN.LJIJI, arrayList);
    }

    @Override // com.bytedance.android.livesdk.gift.model.ILiteGift
    public int getGiftSource() {
        FlexDataNode dataNode = getDataNode();
        ILiteGift.Companion.getClass();
        return ((Integer) dataNode.get(C0AXN.LJJII, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.ILiteGift
    public long getId() {
        FlexDataNode dataNode = getDataNode();
        ILiteGift.Companion.getClass();
        return ((Long) dataNode.get(C0AXN.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.ILiteGift
    public String getName() {
        FlexDataNode dataNode = getDataNode();
        ILiteGift.Companion.getClass();
        return (String) dataNode.get(C0AXN.LIZLLL, "");
    }

    @Override // com.bytedance.android.livesdk.gift.model.ILiteGift
    public List<Long> getOptionalAssetIds() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        ILiteGift.Companion.getClass();
        return (List) dataNode.get(C0AXN.LJIILL, arrayList);
    }

    @Override // com.bytedance.android.livesdk.gift.model.ILiteGift
    public long getPrimaryEffectId() {
        FlexDataNode dataNode = getDataNode();
        ILiteGift.Companion.getClass();
        return ((Long) dataNode.get(C0AXN.LJIIIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.ILiteGift
    public long getReqExtraType() {
        FlexDataNode dataNode = getDataNode();
        ILiteGift.Companion.getClass();
        return ((Long) dataNode.get(C0AXN.LJIJJLI, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.ILiteGift
    public long getSelectedDynamicEffect() {
        FlexDataNode dataNode = getDataNode();
        ILiteGift.Companion.getClass();
        return ((Long) dataNode.get(C0AXN.LJIIZILJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.ILiteGift
    public String getSortExtra() {
        FlexDataNode dataNode = getDataNode();
        ILiteGift.Companion.getClass();
        return (String) dataNode.get(C0AXN.LJJIIZI, "");
    }

    @Override // com.bytedance.android.livesdk.gift.model.ILiteGift
    public Map<String, Long> getSpecialEffects() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        ILiteGift.Companion.getClass();
        return (Map) dataNode.get(C0AXN.LJJ, linkedHashMap);
    }

    @Override // com.bytedance.android.livesdk.gift.model.ILiteGift
    public List<String> getTriggerWords() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        ILiteGift.Companion.getClass();
        return (List) dataNode.get(C0AXN.LJJIFFI, arrayList);
    }

    @Override // com.bytedance.android.livesdk.gift.model.ILiteGift
    public int getType() {
        FlexDataNode dataNode = getDataNode();
        ILiteGift.Companion.getClass();
        return ((Integer) dataNode.get(C0AXN.LIZJ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.ILiteGift
    public boolean isDisplayedOnPanel() {
        FlexDataNode dataNode = getDataNode();
        ILiteGift.Companion.getClass();
        return ((Boolean) dataNode.get(C0AXN.LJJI, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.ILiteGift
    public boolean isForFansClub() {
        FlexDataNode dataNode = getDataNode();
        ILiteGift.Companion.getClass();
        return ((Boolean) dataNode.get(C0AXN.LJIILLIIL, Boolean.FALSE)).booleanValue();
    }

    public ILiteGiftFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILiteGift.class));
        ILiteGift.Companion.getClass();
        this.giftImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AXN.LJI, null);
        this.webpGiftImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AXN.LJII, null);
        this.leftLogoGiftImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AXN.LJIIIIZZ, null);
        this.giftMsgBoardDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AXN.LJIIL, null);
        this.giftPreviewInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AXN.LJIILIIL, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILiteGiftFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ILiteGift.Companion.getClass();
        this.giftImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AXN.LJI, null);
        this.webpGiftImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AXN.LJII, null);
        this.leftLogoGiftImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AXN.LJIIIIZZ, null);
        this.giftMsgBoardDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AXN.LJIIL, null);
        this.giftPreviewInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AXN.LJIILIIL, null);
        getDataNode().initWith(reader, C0AXN.LJJIJ);
    }
}
