package com.bytedance.android.livesdk.link.model;

import X.C0AWW;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface IBattleLinkerInviteMessageExtra extends FlexModel<IBattleLinkerInviteMessageExtra> {
    public static final C0AWW Companion = C0AWW.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getActivityName();

    IBattleActivityUser getActivityUser();

    IBattleConfigSetting getBattleConfigSetting();

    List<String> getCannotPkAnchorUidList();

    long getDuration();

    IInviterRivalExtra getExtra();

    long getInvitePanelStyle();

    IRoom getInviteRoom();

    Integer getInviteStatus();

    long getInviteType();

    List<String> getInviterFollowIds();

    ILinkMicBizExtra getLinkMicBizExtra();

    List<IBattleRivalTag> getMatchTags();

    long getMatchType();

    int getPkCheckState();

    IBattleInviteRankSeasonInfo getRankSeasonInfo();

    String getRecommendReason();

    long getScene();

    List<IBattleRivalTag> getSemiFriendTags();

    int getSwitchPlayMode();

    List<IBattleRivalTag> getTagList();

    String getTheme();

    String getTips();

    IVoteSetting getVoteSetting();

    void setLinkMicBizExtra(ILinkMicBizExtra iLinkMicBizExtra);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes36.dex */
    public static final class InviteStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ InviteStatus[] $VALUES;
        public static final InviteStatus InviteStatusInAudienceLinkMic;
        public static final InviteStatus InviteStatusInLinkMic;
        public static final InviteStatus InviteStatusInPK;
        public static final InviteStatus InviteStatusUnknown;

        public static EnumEntries<InviteStatus> getEntries() {
            return $ENTRIES;
        }

        public static InviteStatus[] values() {
            return (InviteStatus[]) $VALUES.clone();
        }

        static {
            InviteStatus inviteStatus = new InviteStatus("InviteStatusUnknown", 0);
            InviteStatusUnknown = inviteStatus;
            InviteStatus inviteStatus2 = new InviteStatus("InviteStatusInPK", 1);
            InviteStatusInPK = inviteStatus2;
            InviteStatus inviteStatus3 = new InviteStatus("InviteStatusInLinkMic", 2);
            InviteStatusInLinkMic = inviteStatus3;
            InviteStatus inviteStatus4 = new InviteStatus("InviteStatusInAudienceLinkMic", 3);
            InviteStatusInAudienceLinkMic = inviteStatus4;
            InviteStatus[] inviteStatusArr = {inviteStatus, inviteStatus2, inviteStatus3, inviteStatus4};
            $VALUES = inviteStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(inviteStatusArr);
        }

        public static InviteStatus valueOf(String str) {
            return (InviteStatus) Enum.valueOf(InviteStatus.class, str);
        }

        public InviteStatus(String str, int i) {
        }
    }
}
