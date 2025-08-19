package com.bytedance.android.livesdk.link.model;

import X.AnonymousClass1787;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface IGroupRivals extends FlexModel<IGroupRivals> {
    public static final AnonymousClass1787 Companion = new Object() { // from class: X.1787
    };

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    /* synthetic */ String getDetailType();

    /* synthetic */ IText getGroupInfo();

    /* synthetic */ String getGroupName();

    /* synthetic */ int getGroupType();

    /* synthetic */ boolean getHasSelectButton();

    /* synthetic */ String getImprId();

    /* synthetic */ List<IBattleRival> getRivals();

    /* synthetic */ int getSelectType();

    List<IBattleRival> getSortRivals();

    /* synthetic */ int getStatus();

    /* synthetic */ void setRivals(List<? extends IBattleRival> list);

    void setSortRivals(List<? extends IBattleRival> list);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class GroupType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ GroupType[] $VALUES;
        public static final GroupType GroupFeedFollowed;
        public static final GroupType GroupFeedRecommend;
        public static final GroupType GroupRivalsActivity;
        public static final GroupType GroupRivalsFeedAutoMatchSelfIn;
        public static final GroupType GroupRivalsMultipleFeedRecommend;
        public static final GroupType GroupRivalsNewFollowed;
        public static final GroupType GroupRivalsNewRecommend;
        public static final GroupType GroupRivalsSearchHourlyRank;
        public static final GroupType GroupRivalsSearchPopularityRank;
        public static final GroupType GroupUndefined;

        public static EnumEntries<GroupType> getEntries() {
            return $ENTRIES;
        }

        public static GroupType[] values() {
            return (GroupType[]) $VALUES.clone();
        }

        static {
            GroupType groupType = new GroupType("GroupUndefined", 0);
            GroupUndefined = groupType;
            GroupType groupType2 = new GroupType("GroupFeedFollowed", 1);
            GroupFeedFollowed = groupType2;
            GroupType groupType3 = new GroupType("GroupFeedRecommend", 2);
            GroupFeedRecommend = groupType3;
            GroupType groupType4 = new GroupType("GroupRivalsSearchHourlyRank", 3);
            GroupRivalsSearchHourlyRank = groupType4;
            GroupType groupType5 = new GroupType("GroupRivalsActivity", 4);
            GroupRivalsActivity = groupType5;
            GroupType groupType6 = new GroupType("GroupRivalsSearchPopularityRank", 5);
            GroupRivalsSearchPopularityRank = groupType6;
            GroupType groupType7 = new GroupType("GroupRivalsFeedAutoMatchSelfIn", 6);
            GroupRivalsFeedAutoMatchSelfIn = groupType7;
            GroupType groupType8 = new GroupType("GroupRivalsMultipleFeedRecommend", 7);
            GroupRivalsMultipleFeedRecommend = groupType8;
            GroupType groupType9 = new GroupType("GroupRivalsNewRecommend", 8);
            GroupRivalsNewRecommend = groupType9;
            GroupType groupType10 = new GroupType("GroupRivalsNewFollowed", 9);
            GroupRivalsNewFollowed = groupType10;
            GroupType[] groupTypeArr = {groupType, groupType2, groupType3, groupType4, groupType5, groupType6, groupType7, groupType8, groupType9, groupType10};
            $VALUES = groupTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(groupTypeArr);
        }

        public static GroupType valueOf(String str) {
            return (GroupType) Enum.valueOf(GroupType.class, str);
        }

        public GroupType(String str, int i) {
        }
    }
}
