package com.bytedance.android.livesdk.link.model;

import X.C268070AVu;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface IRivalRankRecommendResponse extends FlexModel<IRivalRankRecommendResponse> {
    public static final C268070AVu Companion = C268070AVu.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    boolean getAcceptPrecisionMatch();

    IRecommendAutoMatchInfo getAutoMatchInfo();

    IPkCommonBanner getCommonBanner();

    boolean getDisplayMultiMatch();

    long getDurationTime();

    Map<String, String> getListAbValueMap();

    long getLoadType();

    String getMultiBrawlInfo();

    IPanelBanner getPanelBanner();

    String getPkSeasonInfo();

    IRivalPopInfo getPopInfo();

    IRivalRankSeasonInfo getRankSeasonInfo();

    IRivalsExtra getRivalsExtra();

    IRecommendSearchBar getSearchBar();

    int getSkinType();

    List<IPkSubTab> getSubTabs();

    long getTabLocate();

    IBattleRivalsWithTab getTabRivals();

    IRecommendTipBar getTipBar();

    ITopTip getTopTip();

    boolean isNewAnchor();

    boolean isNewPkAnchor();

    boolean isUnReadReserveRecord();

    void setLoadType(long j);

    void setMultiBrawlInfo(String str);

    void setNewPkAnchor(boolean z);

    void setPkSeasonInfo(String str);

    void setRivalsExtra(IRivalsExtra iRivalsExtra);

    void setSubTabs(List<? extends IPkSubTab> list);

    void setTabRivals(IBattleRivalsWithTab iBattleRivalsWithTab);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LoadType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LoadType[] $VALUES;
        public static final LoadType All;
        public static final LoadType OnlyCommonPanel;
        public static final LoadType OnlyFlexActivity;
        public static final LoadType OnlyFollowRivals;
        public static final LoadType OnlyRecommendRivals;
        public static final LoadType Other;

        public static EnumEntries<LoadType> getEntries() {
            return $ENTRIES;
        }

        public static LoadType[] values() {
            return (LoadType[]) $VALUES.clone();
        }

        static {
            LoadType loadType = new LoadType("All", 0);
            All = loadType;
            LoadType loadType2 = new LoadType("Other", 1);
            Other = loadType2;
            LoadType loadType3 = new LoadType("OnlyRecommendRivals", 2);
            OnlyRecommendRivals = loadType3;
            LoadType loadType4 = new LoadType("OnlyFollowRivals", 3);
            OnlyFollowRivals = loadType4;
            LoadType loadType5 = new LoadType("OnlyFlexActivity", 4);
            OnlyFlexActivity = loadType5;
            LoadType loadType6 = new LoadType("OnlyCommonPanel", 5);
            OnlyCommonPanel = loadType6;
            LoadType[] loadTypeArr = {loadType, loadType2, loadType3, loadType4, loadType5, loadType6};
            $VALUES = loadTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(loadTypeArr);
        }

        public static LoadType valueOf(String str) {
            return (LoadType) Enum.valueOf(LoadType.class, str);
        }

        public LoadType(String str, int i) {
        }
    }
}
