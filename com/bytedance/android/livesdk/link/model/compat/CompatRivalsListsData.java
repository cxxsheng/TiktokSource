package com.bytedance.android.livesdk.link.model.compat;

import X.C07WH;
import X.C0A2Z;
import X.C1607280rop;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.C267700AUj;
import X.C267710AUk;
import X.C267740AUn;
import X.C267750AUo;
import X.C267760AUp;
import X.C267770AUq;
import X.C267780AUr;
import X.C267800AUt;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IAnchorTopTips;
import com.bytedance.android.livesdk.link.model.IAutoMatchBanner;
import com.bytedance.android.livesdk.link.model.IBattleRivalTags;
import com.bytedance.android.livesdk.link.model.IRivalExtraInfo;
import com.bytedance.android.livesdk.link.model.IRivalGroupData;
import com.bytedance.android.livesdk.link.model.IRivalsListsData;
import com.bytedance.android.livesdk.link.model.IRivalsSearchBar;
import com.bytedance.android.livesdk.link.model.IRivalsTipBar;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class CompatRivalsListsData extends FlexModelBase<IRivalsListsData> implements IRivalsListsData, InterfaceC2508409lX, C07WH {
    public static final C267700AUj Companion = new C267700AUj();
    public static final InterfaceC21248117ym<CompatRivalsListsData> META;
    public static final InterfaceC21252217zR meta_activity_data;
    public static final InterfaceC21252217zR meta_auto_match_banner;
    public static final InterfaceC21252217zR meta_duration_time;
    public static final InterfaceC21252217zR meta_followed_list;
    public static final InterfaceC21252217zR meta_followedlist_group_name;
    public static final InterfaceC21252217zR meta_pk_available;
    public static final InterfaceC21252217zR meta_recent_list;
    public static final InterfaceC21252217zR meta_recommend_list;
    public static final InterfaceC21252217zR meta_rival_extra_infos;
    public static final InterfaceC21252217zR meta_room2tags;
    public static final InterfaceC21252217zR meta_search_bar;
    public static final InterfaceC21252217zR meta_skin_type;
    public static final InterfaceC21252217zR meta_tab_locate;
    public static final InterfaceC21252217zR meta_tags;
    public static final InterfaceC21252217zR meta_tip_bar;
    public static final InterfaceC21252217zR meta_tips;
    public static final InterfaceC21252217zR meta_top_tips;

    @SerializedName("activity_data")
    public final IRivalGroupData activityData;
    public NullableCachedModelProperty<IRivalGroupData> activityDataDelegate;

    @SerializedName("top_tips")
    public final IAnchorTopTips anchorTopTips;
    public NullableCachedModelProperty<IAnchorTopTips> anchorTopTipsDelegate;

    @SerializedName("auto_match_banner")
    public final IAutoMatchBanner autoMatchBanner;
    public NullableCachedModelProperty<IAutoMatchBanner> autoMatchBannerDelegate;

    @SerializedName("duration_time")
    public final long durationTime;

    @SerializedName("followed_list")
    public List<? extends IRoom> followedList;

    @SerializedName("followedlist_group_name")
    public final String followedListGroupName;

    @SerializedName("pk_available")
    public final boolean pkAvailable;

    @SerializedName("recent_list")
    public List<? extends IRoom> recentList;

    @SerializedName("recommend_list")
    public List<? extends IRoom> recommendList;

    @SerializedName("rival_extra_infos")
    public final Map<Long, IRivalExtraInfo> rivalExtraInfos;

    @SerializedName("room2tags")
    public final Map<Long, IBattleRivalTags> room2Tags;

    @SerializedName("search_bar")
    public final IRivalsSearchBar searchBar;
    public NullableCachedModelProperty<IRivalsSearchBar> searchBarDelegate;

    @SerializedName("skin_type")
    public final int skinType;
    public List<? extends IRoom> sortedFollowedList;

    @SerializedName("tab_locate")
    public final long tabLocate;

    @SerializedName("tags")
    public final Map<Long, IBattleRivalTags> tagsMap;

    @SerializedName("tip_bar")
    public final IRivalsTipBar tipBar;
    public NullableCachedModelProperty<IRivalsTipBar> tipBarDelegate;

    @SerializedName("tips")
    public final String tips;

    public static final Type meta_followed_list$_anonymous_() {
        return C21247217yd.LIZJ(IRoom.class);
    }

    public static final Type meta_recent_list$_anonymous_$0() {
        return C21247217yd.LIZJ(IRoom.class);
    }

    public static final Type meta_recommend_list$_anonymous_$1() {
        return C21247217yd.LIZJ(IRoom.class);
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalsListsData
    public IRivalGroupData getActivityData() {
        return this.activityDataDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalsListsData
    public IAnchorTopTips getAnchorTopTips() {
        return this.anchorTopTipsDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalsListsData
    public IAutoMatchBanner getAutoMatchBanner() {
        return this.autoMatchBannerDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalsListsData
    public long getDurationTime() {
        return ((Long) getDataNode().get(meta_duration_time, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalsListsData
    public List<IRoom> getFollowedList() {
        return (List) getDataNode().get(meta_followed_list, new ArrayList());
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalsListsData
    public String getFollowedListGroupName() {
        return (String) getDataNode().get(meta_followedlist_group_name, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalsListsData
    public boolean getPkAvailable() {
        return ((Boolean) getDataNode().get(meta_pk_available, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalsListsData
    public List<IRoom> getRecentList() {
        return (List) getDataNode().get(meta_recent_list, new ArrayList());
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalsListsData
    public List<IRoom> getRecommendList() {
        return (List) getDataNode().get(meta_recommend_list, new ArrayList());
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalsListsData
    public Map<Long, IRivalExtraInfo> getRivalExtraInfos() {
        return (Map) getDataNode().get(meta_rival_extra_infos, new LinkedHashMap());
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalsListsData
    public Map<Long, IBattleRivalTags> getRoom2Tags() {
        return (Map) getDataNode().get(meta_room2tags, new LinkedHashMap());
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalsListsData
    public IRivalsSearchBar getSearchBar() {
        return this.searchBarDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalsListsData
    public int getSkinType() {
        return ((Integer) getDataNode().get(meta_skin_type, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalsListsData
    public long getTabLocate() {
        return ((Long) getDataNode().get(meta_tab_locate, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalsListsData
    public Map<Long, IBattleRivalTags> getTagsMap() {
        return (Map) getDataNode().get(meta_tags, new LinkedHashMap());
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalsListsData
    public IRivalsTipBar getTipBar() {
        return this.tipBarDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalsListsData
    public String getTips() {
        return (String) getDataNode().get(meta_tips, "");
    }

    public void setFollowedList(List<? extends IRoom> list) {
        getDataNode().set(meta_followed_list, list);
    }

    public void setRecentList(List<? extends IRoom> list) {
        getDataNode().set(meta_recent_list, list);
    }

    public void setRecommendList(List<? extends IRoom> list) {
        getDataNode().set(meta_recommend_list, list);
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalsListsData
    public List<IRoom> getSortedFollowedList() {
        return this.sortedFollowedList;
    }

    public static final Type meta_activity_data$_anonymous_$8() {
        IRivalGroupData.Companion.getClass();
        return C267750AUo.LIZJ;
    }

    public static final Type meta_auto_match_banner$_anonymous_$3() {
        IAutoMatchBanner.Companion.getClass();
        return C267780AUr.LJ;
    }

    public static final Type meta_rival_extra_infos$_anonymous_$2() {
        IRivalExtraInfo.Companion.getClass();
        return C267710AUk.LJIILIIL;
    }

    public static final Type meta_room2tags$_anonymous_$6() {
        IBattleRivalTags.Companion.getClass();
        return C267740AUn.LIZJ;
    }

    public static final Type meta_search_bar$_anonymous_$4() {
        IRivalsSearchBar.Companion.getClass();
        return C267770AUq.LIZLLL;
    }

    public static final Type meta_tags$_anonymous_$7() {
        IBattleRivalTags.Companion.getClass();
        return C267740AUn.LIZJ;
    }

    public static final Type meta_tip_bar$_anonymous_$5() {
        IRivalsTipBar.Companion.getClass();
        return C267760AUp.LJFF;
    }

    public static final Type meta_top_tips$_anonymous_$9() {
        IAnchorTopTips.Companion.getClass();
        return C267800AUt.LJFF;
    }

    public CompatRivalsListsData() {
        super(IRivalsListsData.class);
        this.autoMatchBannerDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_auto_match_banner, null);
        this.searchBarDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_search_bar, null);
        this.tipBarDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_tip_bar, null);
        this.activityDataDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_activity_data, null);
        this.anchorTopTipsDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_top_tips, null);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("followed_list", 1, new C1607280rop(new C21247617yh("webcast.data.Room")), new AObjectS15S0000000_5(964));
        meta_followed_list = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("recent_list", 2, new C1607280rop(new C21247617yh("webcast.data.Room")), new AObjectS15S0000000_5(967));
        meta_recent_list = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("recommend_list", 3, new C1607280rop(new C21247617yh("webcast.data.Room")), new AObjectS15S0000000_5(968));
        meta_recommend_list = c21247917yk3;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("rival_extra_infos", 4, new C1607300ror(c0a2z, new C21247617yh("webcast.data.RivalExtraInfo")), new AObjectS15S0000000_5(969));
        meta_rival_extra_infos = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("auto_match_banner", 5, new C21247617yh("webcast.api.linkmic.AutoMatchBanner"), new AObjectS15S0000000_5(970));
        meta_auto_match_banner = c21247917yk5;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk6 = new C21247917yk("tips", 6, c260390A2g, null);
        meta_tips = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("search_bar", 7, new C21247617yh("webcast.api.linkmic.SearchBar"), new AObjectS15S0000000_5(971));
        meta_search_bar = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("tip_bar", 8, new C21247617yh("webcast.api.linkmic.TipBar"), new AObjectS15S0000000_5(972));
        meta_tip_bar = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("skin_type", 9, C260330A2a.LIZJ, null);
        meta_skin_type = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("room2tags", 10, new C1607300ror(c0a2z, new C21247617yh("webcast.api.linkmic.RivalsResponse.Tags")), new AObjectS15S0000000_5(973));
        meta_room2tags = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("tags", 17, new C1607300ror(c0a2z, new C21247617yh("webcast.api.linkmic.RivalsResponse.Tags")), new AObjectS15S0000000_5(974));
        meta_tags = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("activity_data", 11, new C21247617yh("webcast.api.linkmic.RivalsResponse.RivalGroupData"), new AObjectS15S0000000_5(965));
        meta_activity_data = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("top_tips", 14, new C21247617yh("webcast.api.linkmic.RivalsResponse.TopTips"), new AObjectS15S0000000_5(966));
        meta_top_tips = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("tab_locate", 15, c0a2z, null);
        meta_tab_locate = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("pk_available", 16, C260360A2d.LIZJ, null);
        meta_pk_available = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("duration_time", 18, c0a2z, null);
        meta_duration_time = c21247917yk16;
        C21247917yk c21247917yk17 = new C21247917yk("followedlist_group_name", 20, c260390A2g, null);
        meta_followedlist_group_name = c21247917yk17;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk2, c21247917yk13, c21247917yk9, c21247917yk12, c21247917yk6, c21247917yk11, c21247917yk17, c21247917yk3, c21247917yk14, c21247917yk15, c21247917yk10, c21247917yk7, c21247917yk8, c21247917yk16, c21247917yk, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(CompatRivalsListsData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic.RivalsResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 17);
        META = new C21247817yj(CompatRivalsListsData.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalsListsData
    public void setSortedFollowedList(List<? extends IRoom> list) {
        this.sortedFollowedList = list;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CompatRivalsListsData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.autoMatchBannerDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_auto_match_banner, null);
        this.searchBarDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_search_bar, null);
        this.tipBarDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_tip_bar, null);
        this.activityDataDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_activity_data, null);
        this.anchorTopTipsDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_top_tips, null);
        getDataNode().initWith(reader, META);
    }
}
