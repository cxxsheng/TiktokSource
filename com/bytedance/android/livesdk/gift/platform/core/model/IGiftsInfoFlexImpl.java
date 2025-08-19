package com.bytedance.android.livesdk.gift.platform.core.model;

import X.C07WH;
import X.C1643810slk;
import X.C1644150smI;
import X.C1644520smt;
import X.C1644540smv;
import X.C1644710snC;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public class IGiftsInfoFlexImpl extends FlexModelBase<IGiftsInfo> implements IGiftsInfo, C07WH {
    public final C1643810slk extraParam;
    public NullableCachedModelProperty<C1643810slk> extraParamDelegate;
    public final List<Long> fansClubIds;
    public final long fastGiftId;
    public final long firstChargeSpeedyGiftId;
    public final List<C1644710snC> giftComboInfoList;
    public final IImageModel giftEntranceIcon;
    public NullableCachedModelProperty<IImageModel> giftEntranceIconDelegate;
    public final GiftSearchConfig giftSearchConfig;
    public NullableCachedModelProperty<GiftSearchConfig> giftSearchConfigDelegate;
    public final List<C1644540smv> groupCountInfo;
    public final List<Long> honorLevelGiftIds;
    public final Map<String, String> msgProcessFilter;
    public final long newGiftId;
    public final String newGiftTip;
    public final List<Long> nobleGiftIds;
    public final C1644150smI speedyGiftPopupInfo;
    public NullableCachedModelProperty<C1644150smI> speedyGiftPopupInfoDelegate;

    @Override // com.bytedance.android.livesdk.gift.platform.core.model.IGiftsInfo
    public C1643810slk getExtraParam() {
        return this.extraParamDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.core.model.IGiftsInfo
    public IImageModel getGiftEntranceIcon() {
        return this.giftEntranceIconDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.core.model.IGiftsInfo
    public GiftSearchConfig getGiftSearchConfig() {
        return this.giftSearchConfigDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.core.model.IGiftsInfo
    public C1644150smI getSpeedyGiftPopupInfo() {
        return this.speedyGiftPopupInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.core.model.IGiftsInfo
    public List<Long> getFansClubIds() {
        List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        FlexDataNode dataNode = getDataNode();
        IGiftsInfo.Companion.getClass();
        return (List) dataNode.get(C1644520smt.LIZLLL, listEmptyList);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.core.model.IGiftsInfo
    public long getFastGiftId() {
        FlexDataNode dataNode = getDataNode();
        IGiftsInfo.Companion.getClass();
        return ((Long) dataNode.get(C1644520smt.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.core.model.IGiftsInfo
    public long getFirstChargeSpeedyGiftId() {
        FlexDataNode dataNode = getDataNode();
        IGiftsInfo.Companion.getClass();
        return ((Long) dataNode.get(C1644520smt.LJIIJJI, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.core.model.IGiftsInfo
    public List<C1644710snC> getGiftComboInfoList() {
        List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        FlexDataNode dataNode = getDataNode();
        IGiftsInfo.Companion.getClass();
        return (List) dataNode.get(C1644520smt.LJIIIZ, listEmptyList);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.core.model.IGiftsInfo
    public List<C1644540smv> getGroupCountInfo() {
        List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        FlexDataNode dataNode = getDataNode();
        IGiftsInfo.Companion.getClass();
        return (List) dataNode.get(C1644520smt.LIZJ, listEmptyList);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.core.model.IGiftsInfo
    public List<Long> getHonorLevelGiftIds() {
        List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        FlexDataNode dataNode = getDataNode();
        IGiftsInfo.Companion.getClass();
        return (List) dataNode.get(C1644520smt.LJI, listEmptyList);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.core.model.IGiftsInfo
    public Map<String, String> getMsgProcessFilter() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        IGiftsInfo.Companion.getClass();
        return (Map) dataNode.get(C1644520smt.LJIIL, linkedHashMap);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.core.model.IGiftsInfo
    public long getNewGiftId() {
        FlexDataNode dataNode = getDataNode();
        IGiftsInfo.Companion.getClass();
        return ((Long) dataNode.get(C1644520smt.LJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.core.model.IGiftsInfo
    public String getNewGiftTip() {
        FlexDataNode dataNode = getDataNode();
        IGiftsInfo.Companion.getClass();
        return (String) dataNode.get(C1644520smt.LJFF, "");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.core.model.IGiftsInfo
    public List<Long> getNobleGiftIds() {
        List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        FlexDataNode dataNode = getDataNode();
        IGiftsInfo.Companion.getClass();
        return (List) dataNode.get(C1644520smt.LJII, listEmptyList);
    }

    public IGiftsInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IGiftsInfo.class));
        IGiftsInfo.Companion.getClass();
        this.giftEntranceIconDelegate = new NullableCachedModelProperty<>(getDataNode(), C1644520smt.LJIIIIZZ, null);
        this.speedyGiftPopupInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C1644520smt.LJIIJ, null);
        this.extraParamDelegate = new NullableCachedModelProperty<>(getDataNode(), C1644520smt.LJIILIIL, null);
        this.giftSearchConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C1644520smt.LJIILJJIL, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IGiftsInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IGiftsInfo.Companion.getClass();
        this.giftEntranceIconDelegate = new NullableCachedModelProperty<>(getDataNode(), C1644520smt.LJIIIIZZ, null);
        this.speedyGiftPopupInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C1644520smt.LJIIJ, null);
        this.extraParamDelegate = new NullableCachedModelProperty<>(getDataNode(), C1644520smt.LJIILIIL, null);
        this.giftSearchConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C1644520smt.LJIILJJIL, null);
        getDataNode().initWith(reader, C1644520smt.LJIILL);
    }
}
