package X;

import com.bytedance.android.live.ktv.common.model.api.ChangeDressResponse;
import com.bytedance.android.live.ktv.common.model.api.FetchAtmosphereVideoInfoResponse;
import com.bytedance.android.live.ktv.common.model.api.GetAtmosphereVideoResponse;
import com.bytedance.android.live.ktv.common.model.api.GetDressPageListResponse;
import com.bytedance.android.live.ktv.common.model.api.GetHighScoreSungSongsResponse;
import com.bytedance.android.live.ktv.common.model.api.GetKtvSingingHotResultResponse;
import com.bytedance.android.live.ktv.common.model.api.GetListenSongListResponse;
import com.bytedance.android.live.ktv.common.model.api.GetOrderedSongListResponse;
import com.bytedance.android.live.ktv.common.model.api.GetRealTimeChorusSettingResponse;
import com.bytedance.android.live.ktv.common.model.api.GetSongListResponse;
import com.bytedance.android.live.ktv.common.model.api.GetSungSongListResponse;
import com.bytedance.android.live.ktv.common.model.api.GetTabListResponse;
import com.bytedance.android.live.ktv.common.model.api.GetUserFollowRelationResponse;
import com.bytedance.android.live.ktv.common.model.api.GroupData;
import com.bytedance.android.live.ktv.common.model.api.GroupInfo;
import com.bytedance.android.live.ktv.common.model.api.GroupInfoResponse;
import com.bytedance.android.live.ktv.common.model.api.GroupUser;
import com.bytedance.android.live.ktv.common.model.api.GuessWord;
import com.bytedance.android.live.ktv.common.model.api.GuessWordPos;
import com.bytedance.android.live.ktv.common.model.api.HotWord;
import com.bytedance.android.live.ktv.common.model.api.InGroupInfoResponse;
import com.bytedance.android.live.ktv.common.model.api.JoinRealTimeChorusResponse;
import com.bytedance.android.live.ktv.common.model.api.KtvChallengeStatusResponse;
import com.bytedance.android.live.ktv.common.model.api.KtvPreviewSongsResponse;
import com.bytedance.android.live.ktv.common.model.api.KtvSearchGuessResponse;
import com.bytedance.android.live.ktv.common.model.api.KtvSearchHotWordsResponse;
import com.bytedance.android.live.ktv.common.model.api.KtvSearchSongsResponse;
import com.bytedance.android.live.ktv.common.model.api.KtvSingingChallengeOptionParamsResponse;
import com.bytedance.android.live.ktv.common.model.api.KtvUserSongContributorRankResponse;
import com.bytedance.android.live.ktv.common.model.api.KtvUserWeeklyHotRankResponse;
import com.bytedance.android.live.ktv.common.model.api.ListUser;
import com.bytedance.android.live.ktv.common.model.api.MidiSkinList;
import com.bytedance.android.live.ktv.common.model.api.MultiChorusInfo;
import com.bytedance.android.live.ktv.common.model.api.MultiChorusSongListItem;
import com.bytedance.android.live.ktv.common.model.api.MultiChorusUserBase;
import com.bytedance.android.live.ktv.common.model.api.OwnRoom;
import com.bytedance.android.live.ktv.common.model.api.PlayListTabTitleFont;
import com.bytedance.android.live.ktv.common.model.api.PlaylistLabel;
import com.bytedance.android.live.ktv.common.model.api.PromptsResult;
import com.bytedance.android.live.ktv.common.model.api.ReportMidiScoreResponse;
import com.bytedance.android.live.ktv.common.model.api.ReportMidiScoreResponseUserInfo;
import com.bytedance.android.live.ktv.common.model.api.SearchFingerprintResponse;
import com.bytedance.android.live.ktv.common.model.api.SungSongInfo;
import com.bytedance.android.live.ktv.common.model.api.TagList;
import com.bytedance.android.live.ktv.common.model.api.UpdateSingerStateResponse;
import com.bytedance.android.live.ktv.common.model.api.WantSingSongListItem;
import com.bytedance.android.live.ktv.common.model.api.WantToSingSongListResponse;
import com.bytedance.android.live.ktv.common.model.api.WearMidiSkinResponse;
import com.bytedance.android.live.ktv.common.model.bean.GetTuningInfoResponse;
import com.bytedance.android.live.ktv.common.model.bean.KtvSongWaitingUser;
import com.bytedance.android.live.ktv.common.model.bean.TuningEffectItem;
import com.bytedance.android.live.ktv.common.model.bean.UserMultiChorusSongInfo;
import com.bytedance.android.live.liveinteract.linkpanel.model.InteractiveScreenCastOpenResponse;
import com.bytedance.android.live.liveinteract.model.IListUserExtra;
import com.bytedance.android.live.liveinteract.model.IListUserLinkMicAudienceContent;
import com.bytedance.android.live.liveinteract.model.main.IMainListUserExtra;
import com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage;
import com.bytedance.android.live.liveinteract.plantform.model.NewPlayerInfoListData;
import com.bytedance.android.live.liveinteract.plantform.model.WaitingUserList;
import com.bytedance.android.live.liveinteract.wrds.RoomLinkmicMicDisplayInfo;
import com.bytedance.android.live.liveinteract.wrds.RoomLinkmicMicDisplayInfoSyncData;
import com.bytedance.android.live.soloktv.model.GetKaraokeBgMVListResponse;
import com.bytedance.android.live.soloktv.model.GetPersonalKaraokeMediaInfoResponse;
import com.bytedance.android.live.soloktv.model.GetPersonalKtvResponse;
import com.bytedance.android.live.soloktv.model.PersonalKaraokeAnchorGetSongInfoResponse;
import com.bytedance.android.live.soloktv.model.PersonalKaraokeKtvLiveRoomRecommendResponse;
import com.bytedance.android.live.soloktv.model.PersonalKaraokeTabListResponse;
import com.bytedance.android.live.soloktv.model.RecommendItem;
import com.bytedance.android.live.soloktv.model.StartPersonalSingResponse;
import com.bytedance.android.live.soloktv.model.TabInfo;
import com.bytedance.android.live.soloktv.model.TemplateListResponseData;
import com.bytedance.android.live.soloktv.model.TemplateResponseData;
import com.bytedance.android.livesdk.chatroom.model.DelegateSetting;
import com.bytedance.android.livesdk.chatroom.model.IAudienceLeaveInfoResponse;
import com.bytedance.android.livesdk.chatroom.model.IAudienceRecommendRoomResponse;
import com.bytedance.android.livesdk.chatroom.model.IJoinChannelResult;
import com.bytedance.android.livesdk.chatroom.model.IUserInfoInLinkmic;
import com.bytedance.android.livesdk.chatroom.model.LinkFinishResult;
import com.bytedance.android.livesdk.chatroom.model.LinkmicAudienceRecommendItem;
import com.bytedance.android.livesdk.chatroom.model.NoticeInfo;
import com.bytedance.android.livesdk.chatroom.model.OrderSingGenStreamInfoResponse;
import com.bytedance.android.livesdk.chatroom.model.PrepareInviteResponse;
import com.bytedance.android.livesdk.chatroom.model.RoomModeItem__ProtoDecoder;
import com.bytedance.android.livesdk.chatroom.model.interact.IMultiLiveCoreInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.IMultiRtcInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.INormalPaidLinkmicInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.ISwitchSceneResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.KickOutResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.NormalPaidLinkmicInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.PermitResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.ReadPlayModeAnnounceResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.SwitchSceneResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.SwitchSceneResponse__ProtoDecoder;
import com.bytedance.android.livesdk.chatroom.model.interact.UserPaidBenefitInfoResponse;
import com.bytedance.android.livesdk.chatroom.model.multicamera.ICreateCameraInfoResponse;
import com.bytedance.android.livesdk.ktvapi.model.mv.GetMVListResponse;
import com.bytedance.android.livesdk.ktvapi.model.mv.GetOfficialMVListResponse;
import com.bytedance.android.livesdk.ktvimpl.chorus.api.GetChorusOrderedSongListResponse;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.model.KtvComponentSetting;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.model.KtvSongWaitingListResponse;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.model.OpenKtvComponentResponse;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.model.UpdateAudienceAddSongSettingResponse;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.model.UpdateMultiChorusSettingResponse;
import com.bytedance.android.livesdk.ktvimpl.multichorus.api.GetMultiChorusWaitingListResponse;
import com.bytedance.android.livesdk.ktvimpl.multichorus.api.JoinMultiChorusResponse;
import com.bytedance.android.livesdk.ktvimpl.multichorus.model.FinishMultiChorusContent;
import com.bytedance.android.livesdk.ktvimpl.multichorus.model.JoinMultiChorusContent;
import com.bytedance.android.livesdk.ktvimpl.multichorus.model.KtvMultiChorusSyncData;
import com.bytedance.android.livesdk.ktvimpl.multichorus.model.LeaveMultiChorusContent;
import com.bytedance.android.livesdk.ktvimpl.multichorus.model.MultiChorusCommonContent;
import com.bytedance.android.livesdk.ktvimpl.multichorus.model.MultiChorusUpdateMessage;
import com.bytedance.android.livesdk.ktvimpl.multichorus.model.StartSingMultiChorusContent;
import com.bytedance.android.livesdk.message.model.IMainLinkerMessage;
import com.bytedance.android.livesdk.multilink.base.model.InteractCommonWindowConfig$LayoutConfig;
import com.bytedance.android.livesdk.multilink.base.model.guestlink.IGuestLinkEnterChannelResponse;
import com.bytedance.android.livesdk.multilink.base.model.guestlink.IGuestLinkJoinLinkedChannelResponse;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLeaveContent;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.0A51, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A51 extends AbstractC21246917ya {
    public static final C09UG LJ = new AbstractC21247017yb(0) { // from class: X.09UG
        @Override // X.AbstractC21247017yb
        public final AbstractC21246917ya LIZ() {
            return C0A51.LJFF;
        }
    };
    public static final C0A51 LJFF = new C0A51();
    public final Set<Class<?>> LIZJ = SetsKt__SetsKt.setOf((Object[]) new Class[]{ISwitchSceneResponse.class, SwitchSceneResponse.class, C261320A5v.class, InteractiveScreenCastOpenResponse.class, NewPlayerInfoListData.class, WaitingUserList.class, RoomLinkmicMicDisplayInfo.class, DelegateSetting.class, IAudienceLeaveInfoResponse.class, IAudienceRecommendRoomResponse.class, IUserInfoInLinkmic.class, LinkFinishResult.class, PrepareInviteResponse.class, NoticeInfo.class, KickOutResponse.class, PermitResponse.class, UserPaidBenefitInfoResponse.class, ICreateCameraInfoResponse.class, InteractCommonWindowConfig$LayoutConfig.class, InteractCommonWindowConfig$LayoutConfig.Canvas.class, InteractCommonWindowConfig$LayoutConfig.Slot.class, IListUserExtra.class, IListUserLinkMicAudienceContent.class, IMainListUserExtra.class, ILinkMicMessage.class, IJoinChannelResult.class, IMultiLiveCoreInfo.class, IMultiRtcInfo.class, IMainLinkerMessage.class, ILinkerLeaveContent.class, ChangeDressResponse.class, FetchAtmosphereVideoInfoResponse.class, GetAtmosphereVideoResponse.class, GetDressPageListResponse.class, GetHighScoreSungSongsResponse.class, GetKtvSingingHotResultResponse.class, GetListenSongListResponse.class, GetOrderedSongListResponse.class, GetOrderedSongListResponse.ListInfo.class, GetRealTimeChorusSettingResponse.class, GetSongListResponse.class, GetSungSongListResponse.class, GetTabListResponse.class, GetUserFollowRelationResponse.class, GroupData.class, GroupInfo.class, GroupInfoResponse.class, GroupUser.class, GuessWord.class, GuessWordPos.class, HotWord.class, InGroupInfoResponse.class, JoinRealTimeChorusResponse.class, KtvChallengeStatusResponse.class, KtvPreviewSongsResponse.class, KtvSearchGuessResponse.class, KtvSearchHotWordsResponse.class, KtvSearchSongsResponse.class, KtvSingingChallengeOptionParamsResponse.class, KtvUserSongContributorRankResponse.class, KtvUserWeeklyHotRankResponse.class, ListUser.class, MidiSkinList.class, MultiChorusInfo.class, MultiChorusSongListItem.class, MultiChorusUserBase.class, OwnRoom.class, PlayListTabTitleFont.class, PlaylistLabel.class, PromptsResult.class, ReportMidiScoreResponse.class, ReportMidiScoreResponseUserInfo.class, SearchFingerprintResponse.class, C2577209wd.class, SungSongInfo.class, TagList.class, UpdateSingerStateResponse.class, WantSingSongListItem.class, WantToSingSongListResponse.class, WearMidiSkinResponse.class, GetTuningInfoResponse.class, KtvSongWaitingUser.class, C2521409nd.class, TuningEffectItem.class, UserMultiChorusSongInfo.class, RoomLinkmicMicDisplayInfoSyncData.class, GetKaraokeBgMVListResponse.class, GetPersonalKaraokeMediaInfoResponse.class, GetPersonalKtvResponse.class, C0A5V.class, PersonalKaraokeAnchorGetSongInfoResponse.class, PersonalKaraokeKtvLiveRoomRecommendResponse.class, RecommendItem.class, PersonalKaraokeTabListResponse.class, TabInfo.class, StartPersonalSingResponse.class, TemplateListResponseData.class, TemplateResponseData.class, LinkmicAudienceRecommendItem.class, OrderSingGenStreamInfoResponse.class, C2427009Wf.class, INormalPaidLinkmicInfo.class, NormalPaidLinkmicInfo.class, ReadPlayModeAnnounceResponse.class, GetMVListResponse.class, GetOfficialMVListResponse.class, GetChorusOrderedSongListResponse.class, com.bytedance.android.livesdk.ktvimpl.ktvcomponent.model.GetListenSongListResponse.class, KtvComponentSetting.class, KtvSongWaitingListResponse.class, OpenKtvComponentResponse.class, UpdateAudienceAddSongSettingResponse.class, C2467609ex.class, UpdateMultiChorusSettingResponse.class, C2585809y1.class, GetMultiChorusWaitingListResponse.class, JoinMultiChorusResponse.class, FinishMultiChorusContent.class, JoinMultiChorusContent.class, KtvMultiChorusSyncData.class, LeaveMultiChorusContent.class, MultiChorusCommonContent.class, MultiChorusUpdateMessage.class, StartSingMultiChorusContent.class, C2520809nX.class, IGuestLinkEnterChannelResponse.class, IGuestLinkJoinLinkedChannelResponse.class, C2521009nZ.class});
    public final Set<String> LIZLLL = SetsKt__SetsKt.setOf((Object[]) new String[]{"webcast.api.linkmic_audience.SwitchSceneResponse.ResponseData", "webcast.api.linkmic_audience.RoomModeItem", "webcast.api.linkmic_profit.InteractiveScreenCastOpenResponse.ResponseData", "webcast.api.linkmic_audience.ListV2Response.ResponseData", "webcast.api.linkmic_audience.GetWaitingUserInfoResponse.ResponseData", "webcast.im.RoomLinkmicMicDisplayInfo", "webcast.api.linkmic_audience.JoinChannelResponse.DelegateSetting", "webcast.api.linkmic_audience.AudienceLeaveInfoResponse.ResponseData", "webcast.api.linkmic_audience.AudienceRecommendRoomResponse.ResponseData", "webcast.api.linkmic_audience.UserInfoInLinkmic", "webcast.api.linkmic_audience.FinishResponse.ResponseData", "webcast.api.linkmic_audience.PrepareInviteResponse.Data", "webcast.api.linkmic_audience.PrepareInviteResponse.NoticeInfo", "webcast.api.linkmic_audience.KickOutResponse.ResponseData", "webcast.api.linkmic_audience.PermitResponse.ResponseData", "webcast.api.linkmic_profit.GetUserPaidBenefitInfoResponse.ResponseData", "webcast.api.room.CreateCameraInfoResponse.Data", "webcast.api.linkmic_audience.GetLayoutConfigResponse.LayoutConfig", "webcast.api.linkmic_audience.GetLayoutConfigResponse.Canvas", "webcast.api.linkmic_audience.GetLayoutConfigResponse.Slot", "webcast.data.ListUserExtra", "webcast.data.ListUserLinkmicAudienceContent", "webcast.im.LinkMicMethod", "webcast.api.linkmic_audience.JoinChannelResponse.ResponseData", "webcast.data.MultiLiveCoreInfo", "webcast.data.MultiRtcInfo", "webcast.im.LinkMessage", "webcast.im.LinkerLeaveContent", "webcast.api.ktv_profit.ChangeDressResponse.ResponseData", "webcast.api.ktv.FetchAtmosphereVideoInfoResponse.ResponseData", "webcast.api.ktv.GetAtmosphereVideoResponse.ResponseData", "webcast.api.ktv_profit.GetDressPageListResponse.ResponseData", "webcast.api.ktv.GetHighScoreSungSongsResponse.ResponseData", "webcast.api.ktv.GetKtvSingingHotResultResponse.ResponseData", "webcast.api.ktv.GetListenSongListResponse.ResponseData", "webcast.api.linkmic_audience.GetOrderedSongListResponse.ResponseData", "webcast.api.linkmic_audience.GetOrderedSongListResponse.ResponseData.ListInfo", "webcast.api.ktv.GetRealTimeChorusSettingResponse.ResponseData", "webcast.api.ktv.GetSongListResponse.ResponseData", "webcast.api.ktv.GetSungSongListResponse.ResponseData", "webcast.api.ktv.GetTabListResponse.ResponseData", "webcast.api.ktv.GetUserFollowRelationResponse.ResponseData", "webcast.api.linkmic_audience.InGroupDelegateResponse.GroupData", "webcast.api.linkmic_audience.GetGroupInfoResponse.GroupInfo", "webcast.api.linkmic_audience.GetGroupInfoResponse.ResponseData", "webcast.api.linkmic_audience.GroupUser", "webcast.api.ktv.SearchSongSugResponse.SugWord", "webcast.api.ktv.SearchSongSugResponse.SugWord.Pos", "webcast.api.ktv.SearchSongRecommendResponse.Hot", "webcast.api.linkmic_audience.InGroupDelegateResponse.ResponseData", "webcast.api.ktv.JoinChorusResponse.ResponseData", "webcast.api.ktv.GetSingingChallengeStatusResponse.ResponseData", "webcast.api.ktv.GetKTVColdStartingSongListResponse.ResponseData", "webcast.api.ktv.SearchSongSugResponse.Data", "webcast.api.ktv.SearchSongRecommendResponse.Data", "webcast.api.ktv.SearchSongResponse.ResponseData", "webcast.api.ktv.GetSingingChallengeOptionResponse.ResponseData", "webcast.api.ktv.GetKTVUserSongContributorRankResponse.ResponseData", "webcast.api.ktv.GetKtvUserWeeklyHotRankPosResponse.ResponseData", "webcast.api.ktv.GetKTVUserSongContributorRankResponse.ListUser", "webcast.api.ktv_profit.GetDressPageListResponse.MidiSkinList", "webcast.data.MultiChorusInfo", "webcast.data.MultiChorusSongListItem", "webcast.data.MultiChorusUserBase", "webcast.api.linkmic_audience.GroupUser.OwnRoom", "webcast.api.ktv.PlayListTabTitleFont", "webcast.api.ktv.PlaylistTab", "webcast.api.linkmic_audience.AddSongResponse.ResponseData", "webcast.api.ktv.ReportMidiScoreResponse.ResponseData", "webcast.api.ktv.ReportMidiScoreResponse.UserInfo", "webcast.api.ktv.SearchFingerprintResponse.ResponseData", "webcast.api.ktv.SearchFingerprintResponse.SearchFingerprintResult", "webcast.api.ktv.GetSungSongListResponse.ResponseData.SungSongInfo", "webcast.api.ktv_profit.GetDressPageListResponse.TagList", "webcast.api.linkmic_audience.UpdateSingerStateResponse.ResponseData", "webcast.api.ktv.WantToSingSongListResponse.SongListItem", "webcast.api.ktv.WantToSingSongListResponse.ResponseData", "webcast.api.ktv_profit.WearMidiSkinResponse.ResponseData", "webcast.api.ktv.GetTuningInfoResponse.ResponseData", "webcast.data.SongWaitingUser", "webcast.data.MultiChorusSimpleSong", "webcast.api.ktv.GetTuningInfoResponse.EffectItem", "webcast.data.UserMultiChorusSongInfo", "webcast.im.RoomLinkmicMicDisplayInfoSyncData", "webcast.api.ktv_profit.GetKaraokeBgMVListResponse.ResponseData", "webcast.api.ktv_profit.GetPersonalKaraokeMediaInfoResponse.ResponseData", "webcast.api.ktv_profit.GetPersonalKaraokeDataResponse.ResponseData", "webcast.api.ktv.JumpRealTimeChorusRoomResponse.ResponseData", "webcast.api.ktv_profit.PersonalKaraokeAnchorGetSongInfoResponse.ResponseData", "webcast.api.ktv_profit.PersonalKaraokeKtvLiveRoomRecommendResponse.ResponseData", "webcast.api.ktv_profit.PersonalKaraokeKtvLiveRoomRecommendResponse.RecommendItem", "webcast.api.ktv_profit.PersonalKaraokeTabListResponse.ResponseData", "webcast.api.ktv_profit.PersonalKaraokeTabListResponse.TabInfo", "webcast.api.ktv_profit.PersonalKaraokeStartResponse.ResponseData", "webcast.api.ktv_profit.GetKaraokeLyricTemplateListResponse.ResponseData", "webcast.api.ktv_profit.GetKaraokeLyricTemplateListResponse.TemplateInfo", "webcast.data.linkmicAudienceRecommendItem", "webcast.api.linkmic_profit.OrderSingGenStreamInfoResponse.ResponseData", "webcast.api.linkmic_profit.OrderSingGenStreamInfoResponse.OrderSingStreamInfo", "webcast.data.NormalPaidLinkmicInfo", "webcast.api.linkmic_profit.ReadPlayModeAnnounceResponse.ResponseData", "webcast.api.ktv_profit.GetMVListResponse.ResponseData", "webcast.api.ktv_profit.ChangeMVResponse.ResponseData", "webcast.api.ktv.GetChorusOrderedSongListResponse.ResponseData", "webcast.api.ktv.GetKTVComponentSettingResponse.ResponseData", "webcast.api.ktv.GetSongWaitingListResponse.ResponseData", "webcast.api.ktv.OpenKTVComponentResponse.ResponseData", "webcast.api.ktv.UpdateAudienceAddSongSettingResponse.ResponseData", "webcast.api.ktv.UpdateKTVComponentFeatureSettingsResponse.ResponseData", "webcast.api.ktv.UpdateMultiChorusSettingResponse.ResponseData", "webcast.api.ktv.UpdateRealTimeChorusSwitchResponse.ResponseData", "webcast.api.ktv.GetMultiChorusWaitingListResponse.ResponseData", "webcast.api.ktv.JoinMultiChorusResponse.ResponseData", "webcast.data.FinishMultiChorusContent", "webcast.data.JoinMultiChorusContent", "webcast.im.KtvMultiChorusSyncData", "webcast.data.LeaveMultiChorusContent", "webcast.data.MultiChorusCommonContent", "webcast.data.MultiChorusUpdateMessage", "webcast.data.StartSingMultiChorusContent", "webcast.api.linkmic_audience.GuestLinkChannelFinishResponse.ResponseData", "webcast.api.linkmic_audience.GuestLinkEnterChannelResponse.ResponseData", "webcast.api.linkmic_audience.GuestLinkJoinLinkedChannelResponse.ResponseData", "webcast.api.linkmic_audience.GuestLinkLeaveChannelResponse.ResponseData"});

    @Override // X.AbstractC21246917ya
    public final Set<String> LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC21246917ya
    public final Set<Class<?>> LIZJ() {
        return this.LIZJ;
    }

    @Override // X.AbstractC21246917ya
    public final Map<Class<?>, InterfaceC21248117ym<?>> LIZ() {
        SwitchSceneResponse__ProtoDecoder.Companion.getClass();
        InterfaceC21248117ym<SwitchSceneResponse> interfaceC21248117ym = SwitchSceneResponse__ProtoDecoder.META;
        RoomModeItem__ProtoDecoder.Companion.getClass();
        InteractiveScreenCastOpenResponse.Companion.getClass();
        NewPlayerInfoListData.Companion.getClass();
        WaitingUserList.Companion.getClass();
        RoomLinkmicMicDisplayInfo.Companion.getClass();
        DelegateSetting.Companion.getClass();
        IAudienceLeaveInfoResponse.Companion.getClass();
        IAudienceRecommendRoomResponse.Companion.getClass();
        IUserInfoInLinkmic.Companion.getClass();
        LinkFinishResult.Companion.getClass();
        PrepareInviteResponse.Companion.getClass();
        NoticeInfo.Companion.getClass();
        KickOutResponse.Companion.getClass();
        PermitResponse.Companion.getClass();
        UserPaidBenefitInfoResponse.Companion.getClass();
        ICreateCameraInfoResponse.Companion.getClass();
        InteractCommonWindowConfig$LayoutConfig.Companion.getClass();
        InteractCommonWindowConfig$LayoutConfig.Canvas.Companion.getClass();
        InteractCommonWindowConfig$LayoutConfig.Slot.Companion.getClass();
        IListUserExtra.Companion.getClass();
        IListUserLinkMicAudienceContent.Companion.getClass();
        IMainListUserExtra.Companion.getClass();
        ILinkMicMessage.Companion.getClass();
        IJoinChannelResult.Companion.getClass();
        IMultiLiveCoreInfo.Companion.getClass();
        IMultiRtcInfo.Companion.getClass();
        IMainLinkerMessage.Companion.getClass();
        ILinkerLeaveContent.Companion.getClass();
        ChangeDressResponse.Companion.getClass();
        PlaylistLabel.Companion.getClass();
        RoomLinkmicMicDisplayInfoSyncData.Companion.getClass();
        GetPersonalKaraokeMediaInfoResponse.Companion.getClass();
        LinkmicAudienceRecommendItem.Companion.getClass();
        NormalPaidLinkmicInfo.Companion.getClass();
        InterfaceC21248117ym<NormalPaidLinkmicInfo> interfaceC21248117ym2 = NormalPaidLinkmicInfo.META;
        KtvMultiChorusSyncData.Companion.getClass();
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to(ISwitchSceneResponse.class, interfaceC21248117ym), TuplesKt.to(SwitchSceneResponse.class, interfaceC21248117ym), TuplesKt.to(C261320A5v.class, RoomModeItem__ProtoDecoder.META), TuplesKt.to(InteractiveScreenCastOpenResponse.class, InteractiveScreenCastOpenResponse.Companion.LJFF), TuplesKt.to(NewPlayerInfoListData.class, NewPlayerInfoListData.Companion.LJIIJJI), TuplesKt.to(WaitingUserList.class, WaitingUserList.Companion.LIZJ), TuplesKt.to(RoomLinkmicMicDisplayInfo.class, RoomLinkmicMicDisplayInfo.Companion.LJ), TuplesKt.to(DelegateSetting.class, DelegateSetting.Companion.LJI), TuplesKt.to(IAudienceLeaveInfoResponse.class, IAudienceLeaveInfoResponse.Companion.LIZLLL), TuplesKt.to(IAudienceRecommendRoomResponse.class, IAudienceRecommendRoomResponse.Companion.LIZJ), TuplesKt.to(IUserInfoInLinkmic.class, IUserInfoInLinkmic.Companion.LJIIIZ), TuplesKt.to(LinkFinishResult.class, C0A5J.LIZLLL), TuplesKt.to(PrepareInviteResponse.class, PrepareInviteResponse.Companion.LIZLLL), TuplesKt.to(NoticeInfo.class, C0A52.LJFF), TuplesKt.to(KickOutResponse.class, C0A50.LIZJ), TuplesKt.to(PermitResponse.class, C261340A5x.LJIIIZ), TuplesKt.to(UserPaidBenefitInfoResponse.class, C0A5A.LIZJ), TuplesKt.to(ICreateCameraInfoResponse.class, ICreateCameraInfoResponse.Companion.LIZJ), TuplesKt.to(InteractCommonWindowConfig$LayoutConfig.class, InteractCommonWindowConfig$LayoutConfig.Companion.LIZLLL), TuplesKt.to(InteractCommonWindowConfig$LayoutConfig.Canvas.class, C0A2N.LIZLLL), TuplesKt.to(InteractCommonWindowConfig$LayoutConfig.Slot.class, C0A2O.LJII), TuplesKt.to(IListUserExtra.class, C0A5N.LIZJ), TuplesKt.to(IListUserLinkMicAudienceContent.class, C0A5C.LIZIZ), TuplesKt.to(IMainListUserExtra.class, C0A5M.LIZJ), TuplesKt.to(ILinkMicMessage.class, ILinkMicMessage.Companion.LJJIJ), TuplesKt.to(IJoinChannelResult.class, IJoinChannelResult.Companion.LJIILL), TuplesKt.to(IMultiLiveCoreInfo.class, IMultiLiveCoreInfo.Companion.LJ), TuplesKt.to(IMultiRtcInfo.class, IMultiRtcInfo.Companion.LJIIIIZZ), TuplesKt.to(IMainLinkerMessage.class, IMainLinkerMessage.Companion.LJ), TuplesKt.to(ILinkerLeaveContent.class, ILinkerLeaveContent.Companion.LIZLLL), TuplesKt.to(ChangeDressResponse.class, ChangeDressResponse.META), TuplesKt.to(FetchAtmosphereVideoInfoResponse.class, FetchAtmosphereVideoInfoResponse.d), TuplesKt.to(GetAtmosphereVideoResponse.class, GetAtmosphereVideoResponse.c), TuplesKt.to(GetDressPageListResponse.class, GetDressPageListResponse.d), TuplesKt.to(GetHighScoreSungSongsResponse.class, GetHighScoreSungSongsResponse.e), TuplesKt.to(GetKtvSingingHotResultResponse.class, GetKtvSingingHotResultResponse.i), TuplesKt.to(GetListenSongListResponse.class, GetListenSongListResponse.f), TuplesKt.to(GetOrderedSongListResponse.class, GetOrderedSongListResponse.g), TuplesKt.to(GetOrderedSongListResponse.ListInfo.class, GetOrderedSongListResponse.ListInfo.e), TuplesKt.to(GetRealTimeChorusSettingResponse.class, GetRealTimeChorusSettingResponse.f5824m), TuplesKt.to(GetSongListResponse.class, GetSongListResponse.e), TuplesKt.to(GetSungSongListResponse.class, GetSungSongListResponse.e), TuplesKt.to(GetTabListResponse.class, GetTabListResponse.e), TuplesKt.to(GetUserFollowRelationResponse.class, GetUserFollowRelationResponse.c), TuplesKt.to(GroupData.class, GroupData.d), TuplesKt.to(GroupInfo.class, GroupInfo.g), TuplesKt.to(GroupInfoResponse.class, GroupInfoResponse.c), TuplesKt.to(GroupUser.class, GroupUser.j), TuplesKt.to(GuessWord.class, GuessWord.g), TuplesKt.to(GuessWordPos.class, GuessWordPos.d), TuplesKt.to(HotWord.class, HotWord.d), TuplesKt.to(InGroupInfoResponse.class, InGroupInfoResponse.c), TuplesKt.to(JoinRealTimeChorusResponse.class, JoinRealTimeChorusResponse.h), TuplesKt.to(KtvChallengeStatusResponse.class, KtvChallengeStatusResponse.f5825m), TuplesKt.to(KtvPreviewSongsResponse.class, KtvPreviewSongsResponse.c), TuplesKt.to(KtvSearchGuessResponse.class, KtvSearchGuessResponse.d), TuplesKt.to(KtvSearchHotWordsResponse.class, KtvSearchHotWordsResponse.c), TuplesKt.to(KtvSearchSongsResponse.class, KtvSearchSongsResponse.g), TuplesKt.to(KtvSingingChallengeOptionParamsResponse.class, KtvSingingChallengeOptionParamsResponse.h), TuplesKt.to(KtvUserSongContributorRankResponse.class, KtvUserSongContributorRankResponse.e), TuplesKt.to(KtvUserWeeklyHotRankResponse.class, KtvUserWeeklyHotRankResponse.d), TuplesKt.to(ListUser.class, ListUser.e), TuplesKt.to(MidiSkinList.class, MidiSkinList.c), TuplesKt.to(MultiChorusInfo.class, MultiChorusInfo.k), TuplesKt.to(MultiChorusSongListItem.class, MultiChorusSongListItem.d), TuplesKt.to(MultiChorusUserBase.class, MultiChorusUserBase.h), TuplesKt.to(OwnRoom.class, OwnRoom.d), TuplesKt.to(PlayListTabTitleFont.class, PlayListTabTitleFont.g), TuplesKt.to(PlaylistLabel.class, PlaylistLabel.j), TuplesKt.to(PromptsResult.class, PromptsResult.f), TuplesKt.to(ReportMidiScoreResponse.class, ReportMidiScoreResponse.k), TuplesKt.to(ReportMidiScoreResponseUserInfo.class, ReportMidiScoreResponseUserInfo.h), TuplesKt.to(SearchFingerprintResponse.class, SearchFingerprintResponse.c), TuplesKt.to(C2577209wd.class, C2577209wd.d), TuplesKt.to(SungSongInfo.class, SungSongInfo.d), TuplesKt.to(TagList.class, TagList.d), TuplesKt.to(UpdateSingerStateResponse.class, UpdateSingerStateResponse.c), TuplesKt.to(WantSingSongListItem.class, WantSingSongListItem.e), TuplesKt.to(WantToSingSongListResponse.class, WantToSingSongListResponse.g), TuplesKt.to(WearMidiSkinResponse.class, WearMidiSkinResponse.c), TuplesKt.to(GetTuningInfoResponse.class, GetTuningInfoResponse.d), TuplesKt.to(KtvSongWaitingUser.class, KtvSongWaitingUser.g), TuplesKt.to(C2521409nd.class, C2521409nd.d), TuplesKt.to(TuningEffectItem.class, TuningEffectItem.h), TuplesKt.to(UserMultiChorusSongInfo.class, UserMultiChorusSongInfo.d), TuplesKt.to(RoomLinkmicMicDisplayInfoSyncData.class, RoomLinkmicMicDisplayInfoSyncData.META), TuplesKt.to(GetKaraokeBgMVListResponse.class, GetKaraokeBgMVListResponse.f), TuplesKt.to(GetPersonalKaraokeMediaInfoResponse.class, GetPersonalKaraokeMediaInfoResponse.META), TuplesKt.to(GetPersonalKtvResponse.class, GetPersonalKtvResponse.d), TuplesKt.to(C0A5V.class, C0A5V.f), TuplesKt.to(PersonalKaraokeAnchorGetSongInfoResponse.class, PersonalKaraokeAnchorGetSongInfoResponse.d), TuplesKt.to(PersonalKaraokeKtvLiveRoomRecommendResponse.class, PersonalKaraokeKtvLiveRoomRecommendResponse.c), TuplesKt.to(RecommendItem.class, RecommendItem.e), TuplesKt.to(PersonalKaraokeTabListResponse.class, PersonalKaraokeTabListResponse.c), TuplesKt.to(TabInfo.class, TabInfo.f), TuplesKt.to(StartPersonalSingResponse.class, StartPersonalSingResponse.c), TuplesKt.to(TemplateListResponseData.class, TemplateListResponseData.d), TuplesKt.to(TemplateResponseData.class, TemplateResponseData.d), TuplesKt.to(LinkmicAudienceRecommendItem.class, LinkmicAudienceRecommendItem.META), TuplesKt.to(OrderSingGenStreamInfoResponse.class, OrderSingGenStreamInfoResponse.c), TuplesKt.to(C2427009Wf.class, C2427009Wf.g), TuplesKt.to(INormalPaidLinkmicInfo.class, interfaceC21248117ym2), TuplesKt.to(NormalPaidLinkmicInfo.class, interfaceC21248117ym2), TuplesKt.to(ReadPlayModeAnnounceResponse.class, ReadPlayModeAnnounceResponse.b), TuplesKt.to(GetMVListResponse.class, GetMVListResponse.g), TuplesKt.to(GetOfficialMVListResponse.class, GetOfficialMVListResponse.c), TuplesKt.to(GetChorusOrderedSongListResponse.class, GetChorusOrderedSongListResponse.c), TuplesKt.to(com.bytedance.android.livesdk.ktvimpl.ktvcomponent.model.GetListenSongListResponse.class, com.bytedance.android.livesdk.ktvimpl.ktvcomponent.model.GetListenSongListResponse.f), TuplesKt.to(KtvComponentSetting.class, KtvComponentSetting.g), TuplesKt.to(KtvSongWaitingListResponse.class, KtvSongWaitingListResponse.g), TuplesKt.to(OpenKtvComponentResponse.class, OpenKtvComponentResponse.g), TuplesKt.to(UpdateAudienceAddSongSettingResponse.class, UpdateAudienceAddSongSettingResponse.c), TuplesKt.to(C2467609ex.class, C2467609ex.c), TuplesKt.to(UpdateMultiChorusSettingResponse.class, UpdateMultiChorusSettingResponse.c), TuplesKt.to(C2585809y1.class, C2585809y1.c), TuplesKt.to(GetMultiChorusWaitingListResponse.class, GetMultiChorusWaitingListResponse.f), TuplesKt.to(JoinMultiChorusResponse.class, JoinMultiChorusResponse.c), TuplesKt.to(FinishMultiChorusContent.class, FinishMultiChorusContent.e), TuplesKt.to(JoinMultiChorusContent.class, JoinMultiChorusContent.c), TuplesKt.to(KtvMultiChorusSyncData.class, KtvMultiChorusSyncData.META), TuplesKt.to(LeaveMultiChorusContent.class, LeaveMultiChorusContent.c), TuplesKt.to(MultiChorusCommonContent.class, MultiChorusCommonContent.e), TuplesKt.to(MultiChorusUpdateMessage.class, MultiChorusUpdateMessage.g), TuplesKt.to(StartSingMultiChorusContent.class, StartSingMultiChorusContent.c), TuplesKt.to(C2520809nX.class, C2520809nX.b), TuplesKt.to(IGuestLinkEnterChannelResponse.class, IGuestLinkEnterChannelResponse.e), TuplesKt.to(IGuestLinkJoinLinkedChannelResponse.class, IGuestLinkJoinLinkedChannelResponse.d), TuplesKt.to(C2521009nZ.class, C2521009nZ.b));
    }
}
