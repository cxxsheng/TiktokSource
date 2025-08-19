package com.bytedance.android.livesdk.gift.model;

import X.C07WH;
import X.C266730AQq;
import com.bytedance.android.live.api.IImageModel;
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
public class DIYGiftCardInfoFlexImpl extends FlexModelBase<DIYGiftCardInfo> implements DIYGiftCardInfo, C07WH {
    public String cardName;
    public final int cardType;
    public final ComboHintInfo comboHintInfo;
    public NullableCachedModelProperty<ComboHintInfo> comboHintInfoDelegate;
    public long configId;
    public String configIdStr;
    public final Map<Integer, IGiftTextInfo> defaultGiftTextMap;
    public final IImageModel dynamicGiftIcon;
    public NullableCachedModelProperty<IImageModel> dynamicGiftIconDelegate;
    public long endTime;
    public IImageModel giftCellIcon;
    public NullableCachedModelProperty<IImageModel> giftCellIconDelegate;
    public IImageModel giftDescribeImg;
    public NullableCachedModelProperty<IImageModel> giftDescribeImgDelegate;
    public final int giftSelectedStyle;
    public IImageModel iconImg;
    public NullableCachedModelProperty<IImageModel> iconImgDelegate;
    public String labelText;
    public CardLockInfo lockInfo;
    public NullableCachedModelProperty<CardLockInfo> lockInfoDelegate;
    public String mainText;
    public String mainTextAfterSend;
    public final boolean notCache;
    public Map<Integer, Long> pageTypeToDefaultChoseActionMap;
    public List<? extends PluginInfo> pluginsFlex;
    public final String sendButtonText;
    public boolean showRemindDot;
    public long startTime;
    public IImageModel statusIconImg;
    public NullableCachedModelProperty<IImageModel> statusIconImgDelegate;
    public String subText;
    public long totalDiamonds;
    public long updateTime;

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public ComboHintInfo getComboHintInfo() {
        return this.comboHintInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public IImageModel getDynamicGiftIcon() {
        return this.dynamicGiftIconDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public IImageModel getGiftCellIcon() {
        return this.giftCellIconDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public IImageModel getGiftDescribeImg() {
        return this.giftDescribeImgDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public IImageModel getIconImg() {
        return this.iconImgDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public CardLockInfo getLockInfo() {
        return this.lockInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public IImageModel getStatusIconImg() {
        return this.statusIconImgDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public void setGiftCellIcon(IImageModel iImageModel) {
        this.giftCellIconDelegate.setValue(iImageModel);
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public void setGiftDescribeImg(IImageModel iImageModel) {
        this.giftDescribeImgDelegate.setValue(iImageModel);
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public void setIconImg(IImageModel iImageModel) {
        this.iconImgDelegate.setValue(iImageModel);
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public void setLockInfo(CardLockInfo cardLockInfo) {
        this.lockInfoDelegate.setValue(cardLockInfo);
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public void setStatusIconImg(IImageModel iImageModel) {
        this.statusIconImgDelegate.setValue(iImageModel);
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public String getCardName() {
        FlexDataNode dataNode = getDataNode();
        DIYGiftCardInfo.Companion.getClass();
        return (String) dataNode.get(C266730AQq.LJIIIZ, null);
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public int getCardType() {
        FlexDataNode dataNode = getDataNode();
        DIYGiftCardInfo.Companion.getClass();
        return ((Integer) dataNode.get(C266730AQq.LJIJJ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public long getConfigId() {
        FlexDataNode dataNode = getDataNode();
        DIYGiftCardInfo.Companion.getClass();
        return ((Long) dataNode.get(C266730AQq.LJIIL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public String getConfigIdStr() {
        FlexDataNode dataNode = getDataNode();
        DIYGiftCardInfo.Companion.getClass();
        return (String) dataNode.get(C266730AQq.LJIILIIL, null);
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public Map<Integer, IGiftTextInfo> getDefaultGiftTextMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        DIYGiftCardInfo.Companion.getClass();
        return (Map) dataNode.get(C266730AQq.LJJII, linkedHashMap);
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public long getEndTime() {
        FlexDataNode dataNode = getDataNode();
        DIYGiftCardInfo.Companion.getClass();
        return ((Long) dataNode.get(C266730AQq.LJIIJJI, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public int getGiftSelectedStyle() {
        FlexDataNode dataNode = getDataNode();
        DIYGiftCardInfo.Companion.getClass();
        return ((Integer) dataNode.get(C266730AQq.LJJ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public String getLabelText() {
        FlexDataNode dataNode = getDataNode();
        DIYGiftCardInfo.Companion.getClass();
        return (String) dataNode.get(C266730AQq.LJIILLIIL, null);
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public String getMainText() {
        FlexDataNode dataNode = getDataNode();
        DIYGiftCardInfo.Companion.getClass();
        return (String) dataNode.get(C266730AQq.LIZIZ, "");
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public String getMainTextAfterSend() {
        FlexDataNode dataNode = getDataNode();
        DIYGiftCardInfo.Companion.getClass();
        return (String) dataNode.get(C266730AQq.LJIIIIZZ, null);
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public boolean getNotCache() {
        FlexDataNode dataNode = getDataNode();
        DIYGiftCardInfo.Companion.getClass();
        return ((Boolean) dataNode.get(C266730AQq.LJIJJLI, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public Map<Integer, Long> getPageTypeToDefaultChoseActionMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        DIYGiftCardInfo.Companion.getClass();
        return (Map) dataNode.get(C266730AQq.LJIJI, linkedHashMap);
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public List<PluginInfo> getPluginsFlex() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        DIYGiftCardInfo.Companion.getClass();
        return (List) dataNode.get(C266730AQq.LJFF, arrayList);
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public String getSendButtonText() {
        FlexDataNode dataNode = getDataNode();
        DIYGiftCardInfo.Companion.getClass();
        return (String) dataNode.get(C266730AQq.LJJI, "");
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public boolean getShowRemindDot() {
        FlexDataNode dataNode = getDataNode();
        DIYGiftCardInfo.Companion.getClass();
        return ((Boolean) dataNode.get(C266730AQq.LJIIZILJ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public long getStartTime() {
        FlexDataNode dataNode = getDataNode();
        DIYGiftCardInfo.Companion.getClass();
        return ((Long) dataNode.get(C266730AQq.LJIIJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public String getSubText() {
        FlexDataNode dataNode = getDataNode();
        DIYGiftCardInfo.Companion.getClass();
        return (String) dataNode.get(C266730AQq.LIZJ, "");
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public long getTotalDiamonds() {
        FlexDataNode dataNode = getDataNode();
        DIYGiftCardInfo.Companion.getClass();
        return ((Long) dataNode.get(C266730AQq.LJI, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public long getUpdateTime() {
        FlexDataNode dataNode = getDataNode();
        DIYGiftCardInfo.Companion.getClass();
        return ((Long) dataNode.get(C266730AQq.LJIJ, 0L)).longValue();
    }

    public DIYGiftCardInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(DIYGiftCardInfo.class));
        DIYGiftCardInfo.Companion.getClass();
        this.iconImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C266730AQq.LIZLLL, null);
        this.giftDescribeImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C266730AQq.LJ, null);
        this.giftCellIconDelegate = new NullableCachedModelProperty<>(getDataNode(), C266730AQq.LJII, null);
        this.lockInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C266730AQq.LJIILJJIL, null);
        this.statusIconImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C266730AQq.LJIILL, null);
        this.comboHintInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C266730AQq.LJIL, null);
        this.dynamicGiftIconDelegate = new NullableCachedModelProperty<>(getDataNode(), C266730AQq.LJJIFFI, null);
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public void setCardName(String str) {
        FlexDataNode dataNode = getDataNode();
        DIYGiftCardInfo.Companion.getClass();
        dataNode.set(C266730AQq.LJIIIZ, str);
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public void setConfigIdStr(String str) {
        FlexDataNode dataNode = getDataNode();
        DIYGiftCardInfo.Companion.getClass();
        dataNode.set(C266730AQq.LJIILIIL, str);
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public void setLabelText(String str) {
        FlexDataNode dataNode = getDataNode();
        DIYGiftCardInfo.Companion.getClass();
        dataNode.set(C266730AQq.LJIILLIIL, str);
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public void setMainTextAfterSend(String str) {
        FlexDataNode dataNode = getDataNode();
        DIYGiftCardInfo.Companion.getClass();
        dataNode.set(C266730AQq.LJIIIIZZ, str);
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public void setConfigId(long j) {
        FlexDataNode dataNode = getDataNode();
        DIYGiftCardInfo.Companion.getClass();
        dataNode.set(C266730AQq.LJIIL, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public void setEndTime(long j) {
        FlexDataNode dataNode = getDataNode();
        DIYGiftCardInfo.Companion.getClass();
        dataNode.set(C266730AQq.LJIIJJI, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public void setMainText(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        DIYGiftCardInfo.Companion.getClass();
        dataNode.set(C266730AQq.LIZIZ, value);
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public void setPageTypeToDefaultChoseActionMap(Map<Integer, Long> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        DIYGiftCardInfo.Companion.getClass();
        dataNode.set(C266730AQq.LJIJI, value);
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public void setPluginsFlex(List<? extends PluginInfo> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        DIYGiftCardInfo.Companion.getClass();
        dataNode.set(C266730AQq.LJFF, value);
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public void setShowRemindDot(boolean z) {
        FlexDataNode dataNode = getDataNode();
        DIYGiftCardInfo.Companion.getClass();
        dataNode.set(C266730AQq.LJIIZILJ, Boolean.valueOf(z));
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public void setStartTime(long j) {
        FlexDataNode dataNode = getDataNode();
        DIYGiftCardInfo.Companion.getClass();
        dataNode.set(C266730AQq.LJIIJ, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public void setSubText(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        DIYGiftCardInfo.Companion.getClass();
        dataNode.set(C266730AQq.LIZJ, value);
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public void setTotalDiamonds(long j) {
        FlexDataNode dataNode = getDataNode();
        DIYGiftCardInfo.Companion.getClass();
        dataNode.set(C266730AQq.LJI, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public void setUpdateTime(long j) {
        FlexDataNode dataNode = getDataNode();
        DIYGiftCardInfo.Companion.getClass();
        dataNode.set(C266730AQq.LJIJ, Long.valueOf(j));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DIYGiftCardInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        DIYGiftCardInfo.Companion.getClass();
        this.iconImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C266730AQq.LIZLLL, null);
        this.giftDescribeImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C266730AQq.LJ, null);
        this.giftCellIconDelegate = new NullableCachedModelProperty<>(getDataNode(), C266730AQq.LJII, null);
        this.lockInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C266730AQq.LJIILJJIL, null);
        this.statusIconImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C266730AQq.LJIILL, null);
        this.comboHintInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C266730AQq.LJIL, null);
        this.dynamicGiftIconDelegate = new NullableCachedModelProperty<>(getDataNode(), C266730AQq.LJJIFFI, null);
        getDataNode().initWith(reader, C266730AQq.LJJIII);
    }
}
