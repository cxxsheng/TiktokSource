package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C268070AVu;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty;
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
public class IRivalRankRecommendResponseFlexImpl extends FlexModelBase<IRivalRankRecommendResponse> implements IRivalRankRecommendResponse, C07WH {
    public final boolean acceptPrecisionMatch;
    public final IRecommendAutoMatchInfo autoMatchInfo;
    public NullableCachedModelProperty<IRecommendAutoMatchInfo> autoMatchInfoDelegate;
    public final IPkCommonBanner commonBanner;
    public NullableCachedModelProperty<IPkCommonBanner> commonBannerDelegate;
    public final boolean displayMultiMatch;
    public final long durationTime;
    public final boolean isNewAnchor;
    public boolean isNewPkAnchor;
    public final boolean isUnReadReserveRecord;
    public final Map<String, String> listAbValueMap;
    public long loadType;
    public String multiBrawlInfo;
    public final IPanelBanner panelBanner;
    public NullableCachedModelProperty<IPanelBanner> panelBannerDelegate;
    public String pkSeasonInfo;
    public final IRivalPopInfo popInfo;
    public NullableCachedModelProperty<IRivalPopInfo> popInfoDelegate;
    public final IRivalRankSeasonInfo rankSeasonInfo;
    public NullableCachedModelProperty<IRivalRankSeasonInfo> rankSeasonInfoDelegate;
    public IRivalsExtra rivalsExtra;
    public CachedModelProperty<IRivalsExtra> rivalsExtraDelegate;
    public final IRecommendSearchBar searchBar;
    public NullableCachedModelProperty<IRecommendSearchBar> searchBarDelegate;
    public final int skinType;
    public List<? extends IPkSubTab> subTabs;
    public final long tabLocate;
    public IBattleRivalsWithTab tabRivals;
    public NullableCachedModelProperty<IBattleRivalsWithTab> tabRivalsDelegate;
    public final IRecommendTipBar tipBar;
    public NullableCachedModelProperty<IRecommendTipBar> tipBarDelegate;
    public final ITopTip topTip;
    public NullableCachedModelProperty<ITopTip> topTipDelegate;

    @Override // com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse
    public IRecommendAutoMatchInfo getAutoMatchInfo() {
        return this.autoMatchInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse
    public IPkCommonBanner getCommonBanner() {
        return this.commonBannerDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse
    public IPanelBanner getPanelBanner() {
        return this.panelBannerDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse
    public IRivalPopInfo getPopInfo() {
        return this.popInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse
    public IRivalRankSeasonInfo getRankSeasonInfo() {
        return this.rankSeasonInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse
    public IRivalsExtra getRivalsExtra() {
        return this.rivalsExtraDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse
    public IRecommendSearchBar getSearchBar() {
        return this.searchBarDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse
    public IBattleRivalsWithTab getTabRivals() {
        return this.tabRivalsDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse
    public IRecommendTipBar getTipBar() {
        return this.tipBarDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse
    public ITopTip getTopTip() {
        return this.topTipDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse
    public void setRivalsExtra(IRivalsExtra value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.rivalsExtraDelegate.setValue(value);
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse
    public void setTabRivals(IBattleRivalsWithTab iBattleRivalsWithTab) {
        this.tabRivalsDelegate.setValue(iBattleRivalsWithTab);
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse
    public boolean getAcceptPrecisionMatch() {
        FlexDataNode dataNode = getDataNode();
        IRivalRankRecommendResponse.Companion.getClass();
        return ((Boolean) dataNode.get(C268070AVu.LJI, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse
    public boolean getDisplayMultiMatch() {
        FlexDataNode dataNode = getDataNode();
        IRivalRankRecommendResponse.Companion.getClass();
        return ((Boolean) dataNode.get(C268070AVu.LJIIJJI, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse
    public long getDurationTime() {
        FlexDataNode dataNode = getDataNode();
        IRivalRankRecommendResponse.Companion.getClass();
        return ((Long) dataNode.get(C268070AVu.LJIILIIL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse
    public Map<String, String> getListAbValueMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        IRivalRankRecommendResponse.Companion.getClass();
        return (Map) dataNode.get(C268070AVu.LJIILJJIL, linkedHashMap);
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse
    public long getLoadType() {
        FlexDataNode dataNode = getDataNode();
        IRivalRankRecommendResponse.Companion.getClass();
        return ((Long) dataNode.get(C268070AVu.LJIILL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse
    public String getMultiBrawlInfo() {
        FlexDataNode dataNode = getDataNode();
        IRivalRankRecommendResponse.Companion.getClass();
        return (String) dataNode.get(C268070AVu.LJIILLIIL, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse
    public String getPkSeasonInfo() {
        FlexDataNode dataNode = getDataNode();
        IRivalRankRecommendResponse.Companion.getClass();
        return (String) dataNode.get(C268070AVu.LJIJI, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse
    public int getSkinType() {
        FlexDataNode dataNode = getDataNode();
        IRivalRankRecommendResponse.Companion.getClass();
        return ((Integer) dataNode.get(C268070AVu.LJ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse
    public List<IPkSubTab> getSubTabs() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IRivalRankRecommendResponse.Companion.getClass();
        return (List) dataNode.get(C268070AVu.LJIIZILJ, arrayList);
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse
    public long getTabLocate() {
        FlexDataNode dataNode = getDataNode();
        IRivalRankRecommendResponse.Companion.getClass();
        return ((Long) dataNode.get(C268070AVu.LJIIL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse
    public boolean isNewAnchor() {
        FlexDataNode dataNode = getDataNode();
        IRivalRankRecommendResponse.Companion.getClass();
        return ((Boolean) dataNode.get(C268070AVu.LJIIIIZZ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse
    public boolean isNewPkAnchor() {
        FlexDataNode dataNode = getDataNode();
        IRivalRankRecommendResponse.Companion.getClass();
        return ((Boolean) dataNode.get(C268070AVu.LJIJ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse
    public boolean isUnReadReserveRecord() {
        FlexDataNode dataNode = getDataNode();
        IRivalRankRecommendResponse.Companion.getClass();
        return ((Boolean) dataNode.get(C268070AVu.LJIJJLI, Boolean.FALSE)).booleanValue();
    }

    public IRivalRankRecommendResponseFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IRivalRankRecommendResponse.class));
        IRivalRankRecommendResponse.Companion.getClass();
        this.tabRivalsDelegate = new NullableCachedModelProperty<>(getDataNode(), C268070AVu.LIZIZ, null);
        this.searchBarDelegate = new NullableCachedModelProperty<>(getDataNode(), C268070AVu.LIZJ, null);
        this.tipBarDelegate = new NullableCachedModelProperty<>(getDataNode(), C268070AVu.LIZLLL, null);
        this.topTipDelegate = new NullableCachedModelProperty<>(getDataNode(), C268070AVu.LJFF, null);
        this.panelBannerDelegate = new NullableCachedModelProperty<>(getDataNode(), C268070AVu.LJII, null);
        this.commonBannerDelegate = new NullableCachedModelProperty<>(getDataNode(), C268070AVu.LJIIIZ, null);
        this.autoMatchInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C268070AVu.LJIIJ, null);
        this.rivalsExtraDelegate = new CachedModelProperty<>(getDataNode(), C268070AVu.LJIJJ, null);
        this.rankSeasonInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C268070AVu.LJIL, null);
        this.popInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C268070AVu.LJJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse
    public void setSubTabs(List<? extends IPkSubTab> list) {
        FlexDataNode dataNode = getDataNode();
        IRivalRankRecommendResponse.Companion.getClass();
        dataNode.set(C268070AVu.LJIIZILJ, list);
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse
    public void setLoadType(long j) {
        FlexDataNode dataNode = getDataNode();
        IRivalRankRecommendResponse.Companion.getClass();
        dataNode.set(C268070AVu.LJIILL, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse
    public void setMultiBrawlInfo(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        IRivalRankRecommendResponse.Companion.getClass();
        dataNode.set(C268070AVu.LJIILLIIL, value);
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse
    public void setNewPkAnchor(boolean z) {
        FlexDataNode dataNode = getDataNode();
        IRivalRankRecommendResponse.Companion.getClass();
        dataNode.set(C268070AVu.LJIJ, Boolean.valueOf(z));
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse
    public void setPkSeasonInfo(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        IRivalRankRecommendResponse.Companion.getClass();
        dataNode.set(C268070AVu.LJIJI, value);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IRivalRankRecommendResponseFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IRivalRankRecommendResponse.Companion.getClass();
        this.tabRivalsDelegate = new NullableCachedModelProperty<>(getDataNode(), C268070AVu.LIZIZ, null);
        this.searchBarDelegate = new NullableCachedModelProperty<>(getDataNode(), C268070AVu.LIZJ, null);
        this.tipBarDelegate = new NullableCachedModelProperty<>(getDataNode(), C268070AVu.LIZLLL, null);
        this.topTipDelegate = new NullableCachedModelProperty<>(getDataNode(), C268070AVu.LJFF, null);
        this.panelBannerDelegate = new NullableCachedModelProperty<>(getDataNode(), C268070AVu.LJII, null);
        this.commonBannerDelegate = new NullableCachedModelProperty<>(getDataNode(), C268070AVu.LJIIIZ, null);
        this.autoMatchInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C268070AVu.LJIIJ, null);
        this.rivalsExtraDelegate = new CachedModelProperty<>(getDataNode(), C268070AVu.LJIJJ, null);
        this.rankSeasonInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C268070AVu.LJIL, null);
        this.popInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C268070AVu.LJJ, null);
        getDataNode().initWith(reader, C268070AVu.LJJI);
    }
}
