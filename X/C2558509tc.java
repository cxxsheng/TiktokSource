package X;

import com.bytedance.android.live.liveinteract.chatroom.chatroom.model.AdventureInviteResponse__ProtoDecoder;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.model.FastMatchV2Response;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.model.FastMatchV2ResultItem;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.model.FastMatchV2Tag;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.model.GetPositionPanelResponse;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.model.PlayModeAnnounceResponse;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.model.PositionItem;
import com.bytedance.android.live.liveinteract.hamlet.model.GetXplayInitInfoResponse;
import com.bytedance.android.live.liveinteract.plantform.model.PaidExplainCardInfoResponse;
import com.bytedance.android.live.liveinteract.revenue.linkroomfight.api.GetRoomBattleMatchInfoResponse;
import com.bytedance.android.live.liveinteract.revenue.linkroomfight.api.LinkRoomFightCreateRoomBattleResult;
import com.bytedance.android.live.liveinteract.revenue.linkroomfight.api.LinkRoomFightFetchListResult;
import com.bytedance.android.live.liveinteract.revenue.linkroomfight.api.LinkRoomFightFinishRoomBattleResult;
import com.bytedance.android.live.liveinteract.revenue.linkroomfight.api.LinkRoomFightInviteResult;
import com.bytedance.android.live.liveinteract.revenue.linkroomfight.api.LinkRoomFightRecordResult;
import com.bytedance.android.live.liveinteract.revenue.linkroomfight.api.LinkRoomFightReplyResult;
import com.bytedance.android.live.liveinteract.revenue.linkroomfight.api.LinkRoomFightSelectGuestsResult;
import com.bytedance.android.live.liveinteract.revenue.linkroomfight.api.RoomBattleCancelMatchResponse;
import com.bytedance.android.live.liveinteract.revenue.linkroomfight.api.RoomBattleMatchCancelReserveResponse;
import com.bytedance.android.live.liveinteract.revenue.linkroomfight.api.RoomBattleMatchContent;
import com.bytedance.android.live.liveinteract.revenue.linkroomfight.api.RoomBattleMatchReserveResponse;
import com.bytedance.android.live.liveinteract.revenue.linkroomfight.api.RoomBattleMatchResponse;
import com.bytedance.android.live.liveinteract.revenue.linkroomfight.api.RoomBattleMatchStatusContent;
import com.bytedance.android.live.liveinteract.revenue.linkroomfight.api.RoomBattleRandomMatchMatchingContent;
import com.bytedance.android.live.liveinteract.revenue.linkroomfight.api.RoomBattleRandomMatchNoExTimeLeftContent;
import com.bytedance.android.live.liveinteract.revenue.linkroomfight.api.RoomBattleRandomMatchReservationContent;
import com.bytedance.android.live.liveinteract.revenue.linkroomfight.model.LinkRoomFightRoomInfo;
import com.bytedance.android.live.liveinteract.revenue.starwish.net.GetStarWishSettingResponse;
import com.bytedance.android.live.liveinteract.revenue.starwish.net.StarWishOpenResponse;
import com.bytedance.android.live.liveinteract.videotalk.selfdiscipline.api.PunchInfo;
import com.bytedance.android.live.liveinteract.videotalk.selfdiscipline.api.SelfDisciplinePunchInfoResponse;
import com.bytedance.android.livesdk.multilink.base.model.IBattleRecord;
import com.bytedance.android.livesdk.multilink.base.model.IGetPositionPanelResponse;
import com.bytedance.android.livesdk.multilink.base.model.IGetRoomBattleMatchInfoResponse;
import com.bytedance.android.livesdk.multilink.base.model.ILinkRoomFightCreateRoomBattleResult;
import com.bytedance.android.livesdk.multilink.base.model.ILinkRoomFightFetchListResult;
import com.bytedance.android.livesdk.multilink.base.model.ILinkRoomFightInviteResult;
import com.bytedance.android.livesdk.multilink.base.model.ILinkRoomFightRecordResult;
import com.bytedance.android.livesdk.multilink.base.model.ILinkRoomFightReplyResult;
import com.bytedance.android.livesdk.multilink.base.model.ILinkRoomFightRoomInfo;
import com.bytedance.android.livesdk.multilink.base.model.ILinkRoomFightSelectGuestsResult;
import com.bytedance.android.livesdk.multilink.base.model.IPositionItem;
import com.bytedance.android.livesdk.multilink.base.model.IPunchInfo;
import com.bytedance.android.livesdk.multilink.base.model.IRoomBattleCancelMatchResponse;
import com.bytedance.android.livesdk.multilink.base.model.IRoomBattleMatchCancelReserveResponse;
import com.bytedance.android.livesdk.multilink.base.model.IRoomBattleMatchContent;
import com.bytedance.android.livesdk.multilink.base.model.IRoomBattleMatchReserveResponse;
import com.bytedance.android.livesdk.multilink.base.model.IRoomBattleMatchResponse;
import com.bytedance.android.livesdk.multilink.base.model.IRoomBattleMatchStatusContent;
import com.bytedance.android.livesdk.multilink.base.model.IRoomBattleRandomMatchMatchingContent;
import com.bytedance.android.livesdk.multilink.base.model.IRoomBattleRandomMatchNoExTimeLeftContent;
import com.bytedance.android.livesdk.multilink.base.model.IRoomBattleRandomMatchReservationContent;
import com.bytedance.android.livesdk.multilink.base.model.IRoomList;
import com.bytedance.android.livesdk.multilink.base.model.ISelfDisciplinePunchInfoResponse;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.09tc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2558509tc extends AbstractC21246917ya {
    public static final C09SH LJ;
    public static final C2558509tc LJFF = new C2558509tc();
    public final Set<Class<?>> LIZJ = SetsKt__SetsKt.setOf((Object[]) new Class[]{C2560809tz.class, FastMatchV2Response.class, FastMatchV2ResultItem.class, FastMatchV2Tag.class, IGetPositionPanelResponse.class, GetPositionPanelResponse.class, IPositionItem.class, PositionItem.class, PlayModeAnnounceResponse.class, C2454109cm.class, GetXplayInitInfoResponse.class, PaidExplainCardInfoResponse.class, C2558609td.class, IGetRoomBattleMatchInfoResponse.class, GetRoomBattleMatchInfoResponse.class, IRoomBattleMatchContent.class, RoomBattleMatchContent.class, IRoomBattleRandomMatchReservationContent.class, RoomBattleRandomMatchReservationContent.class, IRoomBattleRandomMatchMatchingContent.class, RoomBattleRandomMatchMatchingContent.class, ILinkRoomFightCreateRoomBattleResult.class, LinkRoomFightCreateRoomBattleResult.class, ILinkRoomFightFetchListResult.class, LinkRoomFightFetchListResult.class, IRoomList.class, LinkRoomFightFetchListResult.RoomList.class, LinkRoomFightFinishRoomBattleResult.class, ILinkRoomFightInviteResult.class, LinkRoomFightInviteResult.class, ILinkRoomFightRecordResult.class, LinkRoomFightRecordResult.class, IBattleRecord.class, LinkRoomFightRecordResult.BattleRecord.class, ILinkRoomFightReplyResult.class, LinkRoomFightReplyResult.class, ILinkRoomFightSelectGuestsResult.class, LinkRoomFightSelectGuestsResult.class, IRoomBattleCancelMatchResponse.class, RoomBattleCancelMatchResponse.class, IRoomBattleMatchCancelReserveResponse.class, RoomBattleMatchCancelReserveResponse.class, IRoomBattleMatchReserveResponse.class, RoomBattleMatchReserveResponse.class, IRoomBattleMatchResponse.class, RoomBattleMatchResponse.class, IRoomBattleMatchStatusContent.class, RoomBattleMatchStatusContent.class, IRoomBattleRandomMatchNoExTimeLeftContent.class, RoomBattleRandomMatchNoExTimeLeftContent.class, ILinkRoomFightRoomInfo.class, LinkRoomFightRoomInfo.class, GetStarWishSettingResponse.class, C2508109lU.class, StarWishOpenResponse.class, ISelfDisciplinePunchInfoResponse.class, SelfDisciplinePunchInfoResponse.class, IPunchInfo.class, PunchInfo.class});
    public final Set<String> LIZLLL = SetsKt__SetsKt.setOf((Object[]) new String[]{"webcast.api.linkmic_profit.AdventureInviteResponse.ResponseData", "webcast.api.linkmic_audience.FastMatchV2Response.ResponseData", "webcast.api.linkmic_audience.FastMatchV2ResultItem", "webcast.api.linkmic_audience.FastMatchV2Tag", "webcast.api.linkmic_audience.GetPositionPanelResponse.ResponseData", "webcast.api.linkmic_audience.GetPositionPanelResponse.PositionItem", "webcast.api.linkmic_profit.GetPlayModeAnnounceResponse.ResponseData", "webcast.api.linkmic_profit.GetPlayModeAnnounceResponse.Announce", "webcast.api.linkmic_audience.GetXPlayInitInfoResponse.ResponseData", "webcast.api.linkmic_profit.GetPaidLinkmicExplainCardInfoResponse.ResponseData", "webcast.api.linkmic_audience.PositionStashPopResponse.ResponseData", "webcast.api.linkmic_profit.GetRoomBattleMatchInfoResponse.ResponseData", "webcast.api.linkmic_profit.RoomBattleMatchContent", "webcast.api.linkmic_profit.RoomBattleRandomMatchReservationContent", "webcast.api.linkmic_profit.RoomBattleRandomMatchMatchingContent", "webcast.api.linkmic_profit.CreateRoomBattleResponse.ResponseData", "webcast.api.linkmic_audience.InviteCrossRoomLinkListResponse.ResponseData", "webcast.api.linkmic_audience.InviteCrossRoomLinkListResponse.RoomList", "webcast.api.linkmic_profit.FinishRoomBattleResponse.ResponseData", "webcast.api.linkmic_audience.InviteCrossRoomLinkResponse.ResponseData", "webcast.api.linkmic_profit.ListRoomBattleRecordResponse.ResponseData", "webcast.api.linkmic_profit.ListRoomBattleRecordResponse.BattleRecord", "webcast.api.linkmic_audience.ReplyCrossRoomLinkResponse.ResponseData", "webcast.api.linkmic_audience.SelectGuestsResponse.ResponseData", "webcast.api.linkmic_profit.RoomBattleCancelMatchResponse.ResponseData", "webcast.api.linkmic_profit.RoomBattleMatchCancelReserveResponse.ResponseData", "webcast.api.linkmic_profit.RoomBattleMatchReserveResponse.ResponseData", "webcast.api.linkmic_profit.RoomBattleMatchResponse.ResponseData", "webcast.api.linkmic_profit.RoomBattleMatchStatusContent", "webcast.api.linkmic_profit.RoomBattleRandomMatchNoExTimeLeftContent", "webcast.api.linkmic_audience.LinkRoomInfo", "webcast.api.linkmic_profit.GetStarWishSettingResponse.ResponseData", "webcast.data.StarWishConfigContent", "webcast.api.linkmic_profit.StarWishOpenResponse.ResponseData", "webcast.api.linkmic_profit.GetSelfDisciplinePunchInfoResponse.ResponseData", "webcast.api.linkmic_profit.PunchInfo"});

    @Override // X.AbstractC21246917ya
    public final Set<String> LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC21246917ya
    public final Set<Class<?>> LIZJ() {
        return this.LIZJ;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.09SH] */
    static {
        final int i = 0;
        LJ = new AbstractC21247017yb(i) { // from class: X.09SH
            @Override // X.AbstractC21247017yb
            public final AbstractC21246917ya LIZ() {
                return C2558509tc.LJFF;
            }
        };
    }

    @Override // X.AbstractC21246917ya
    public final Map<Class<?>, InterfaceC21248117ym<?>> LIZ() {
        AdventureInviteResponse__ProtoDecoder.Companion.getClass();
        FastMatchV2Response.Companion.getClass();
        FastMatchV2ResultItem.Companion.getClass();
        FastMatchV2Tag.Companion.getClass();
        GetPositionPanelResponse.Companion.getClass();
        InterfaceC21248117ym<GetPositionPanelResponse> interfaceC21248117ym = GetPositionPanelResponse.META;
        PositionItem.Companion.getClass();
        InterfaceC21248117ym<PositionItem> interfaceC21248117ym2 = PositionItem.META;
        GetRoomBattleMatchInfoResponse.Companion.getClass();
        InterfaceC21248117ym<GetRoomBattleMatchInfoResponse> interfaceC21248117ym3 = GetRoomBattleMatchInfoResponse.META;
        RoomBattleMatchContent.Companion.getClass();
        InterfaceC21248117ym<RoomBattleMatchContent> interfaceC21248117ym4 = RoomBattleMatchContent.META;
        RoomBattleRandomMatchReservationContent.Companion.getClass();
        InterfaceC21248117ym<RoomBattleRandomMatchReservationContent> interfaceC21248117ym5 = RoomBattleRandomMatchReservationContent.META;
        RoomBattleRandomMatchMatchingContent.Companion.getClass();
        InterfaceC21248117ym<RoomBattleRandomMatchMatchingContent> interfaceC21248117ym6 = RoomBattleRandomMatchMatchingContent.META;
        LinkRoomFightCreateRoomBattleResult.Companion.getClass();
        InterfaceC21248117ym<LinkRoomFightCreateRoomBattleResult> interfaceC21248117ym7 = LinkRoomFightCreateRoomBattleResult.META;
        LinkRoomFightFetchListResult.Companion.getClass();
        InterfaceC21248117ym<LinkRoomFightFetchListResult> interfaceC21248117ym8 = LinkRoomFightFetchListResult.META;
        LinkRoomFightFetchListResult.RoomList.Companion.getClass();
        InterfaceC21248117ym<LinkRoomFightFetchListResult.RoomList> interfaceC21248117ym9 = LinkRoomFightFetchListResult.RoomList.META;
        LinkRoomFightInviteResult.Companion.getClass();
        InterfaceC21248117ym<LinkRoomFightInviteResult> interfaceC21248117ym10 = LinkRoomFightInviteResult.META;
        LinkRoomFightRecordResult.Companion.getClass();
        InterfaceC21248117ym<LinkRoomFightRecordResult> interfaceC21248117ym11 = LinkRoomFightRecordResult.META;
        LinkRoomFightRecordResult.BattleRecord.Companion.getClass();
        InterfaceC21248117ym<LinkRoomFightRecordResult.BattleRecord> interfaceC21248117ym12 = LinkRoomFightRecordResult.BattleRecord.META;
        LinkRoomFightReplyResult.Companion.getClass();
        InterfaceC21248117ym<LinkRoomFightReplyResult> interfaceC21248117ym13 = LinkRoomFightReplyResult.META;
        LinkRoomFightSelectGuestsResult.Companion.getClass();
        InterfaceC21248117ym<LinkRoomFightSelectGuestsResult> interfaceC21248117ym14 = LinkRoomFightSelectGuestsResult.META;
        RoomBattleCancelMatchResponse.Companion.getClass();
        InterfaceC21248117ym<RoomBattleCancelMatchResponse> interfaceC21248117ym15 = RoomBattleCancelMatchResponse.META;
        RoomBattleMatchCancelReserveResponse.Companion.getClass();
        InterfaceC21248117ym<RoomBattleMatchCancelReserveResponse> interfaceC21248117ym16 = RoomBattleMatchCancelReserveResponse.META;
        RoomBattleMatchReserveResponse.Companion.getClass();
        InterfaceC21248117ym<RoomBattleMatchReserveResponse> interfaceC21248117ym17 = RoomBattleMatchReserveResponse.META;
        RoomBattleMatchResponse.Companion.getClass();
        InterfaceC21248117ym<RoomBattleMatchResponse> interfaceC21248117ym18 = RoomBattleMatchResponse.META;
        RoomBattleMatchStatusContent.Companion.getClass();
        InterfaceC21248117ym<RoomBattleMatchStatusContent> interfaceC21248117ym19 = RoomBattleMatchStatusContent.META;
        RoomBattleRandomMatchNoExTimeLeftContent.Companion.getClass();
        InterfaceC21248117ym<RoomBattleRandomMatchNoExTimeLeftContent> interfaceC21248117ym20 = RoomBattleRandomMatchNoExTimeLeftContent.META;
        LinkRoomFightRoomInfo.Companion.getClass();
        InterfaceC21248117ym<LinkRoomFightRoomInfo> interfaceC21248117ym21 = LinkRoomFightRoomInfo.META;
        SelfDisciplinePunchInfoResponse.Companion.getClass();
        InterfaceC21248117ym<SelfDisciplinePunchInfoResponse> interfaceC21248117ym22 = SelfDisciplinePunchInfoResponse.META;
        PunchInfo.Companion.getClass();
        InterfaceC21248117ym<PunchInfo> interfaceC21248117ym23 = PunchInfo.META;
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to(C2560809tz.class, AdventureInviteResponse__ProtoDecoder.META), TuplesKt.to(FastMatchV2Response.class, FastMatchV2Response.META), TuplesKt.to(FastMatchV2ResultItem.class, FastMatchV2ResultItem.META), TuplesKt.to(FastMatchV2Tag.class, FastMatchV2Tag.META), TuplesKt.to(IGetPositionPanelResponse.class, interfaceC21248117ym), TuplesKt.to(GetPositionPanelResponse.class, interfaceC21248117ym), TuplesKt.to(IPositionItem.class, interfaceC21248117ym2), TuplesKt.to(PositionItem.class, interfaceC21248117ym2), TuplesKt.to(PlayModeAnnounceResponse.class, PlayModeAnnounceResponse.c), TuplesKt.to(C2454109cm.class, C2454109cm.d), TuplesKt.to(GetXplayInitInfoResponse.class, GetXplayInitInfoResponse.c), TuplesKt.to(PaidExplainCardInfoResponse.class, PaidExplainCardInfoResponse.d), TuplesKt.to(C2558609td.class, C2558609td.b), TuplesKt.to(IGetRoomBattleMatchInfoResponse.class, interfaceC21248117ym3), TuplesKt.to(GetRoomBattleMatchInfoResponse.class, interfaceC21248117ym3), TuplesKt.to(IRoomBattleMatchContent.class, interfaceC21248117ym4), TuplesKt.to(RoomBattleMatchContent.class, interfaceC21248117ym4), TuplesKt.to(IRoomBattleRandomMatchReservationContent.class, interfaceC21248117ym5), TuplesKt.to(RoomBattleRandomMatchReservationContent.class, interfaceC21248117ym5), TuplesKt.to(IRoomBattleRandomMatchMatchingContent.class, interfaceC21248117ym6), TuplesKt.to(RoomBattleRandomMatchMatchingContent.class, interfaceC21248117ym6), TuplesKt.to(ILinkRoomFightCreateRoomBattleResult.class, interfaceC21248117ym7), TuplesKt.to(LinkRoomFightCreateRoomBattleResult.class, interfaceC21248117ym7), TuplesKt.to(ILinkRoomFightFetchListResult.class, interfaceC21248117ym8), TuplesKt.to(LinkRoomFightFetchListResult.class, interfaceC21248117ym8), TuplesKt.to(IRoomList.class, interfaceC21248117ym9), TuplesKt.to(LinkRoomFightFetchListResult.RoomList.class, interfaceC21248117ym9), TuplesKt.to(LinkRoomFightFinishRoomBattleResult.class, LinkRoomFightFinishRoomBattleResult.c), TuplesKt.to(ILinkRoomFightInviteResult.class, interfaceC21248117ym10), TuplesKt.to(LinkRoomFightInviteResult.class, interfaceC21248117ym10), TuplesKt.to(ILinkRoomFightRecordResult.class, interfaceC21248117ym11), TuplesKt.to(LinkRoomFightRecordResult.class, interfaceC21248117ym11), TuplesKt.to(IBattleRecord.class, interfaceC21248117ym12), TuplesKt.to(LinkRoomFightRecordResult.BattleRecord.class, interfaceC21248117ym12), TuplesKt.to(ILinkRoomFightReplyResult.class, interfaceC21248117ym13), TuplesKt.to(LinkRoomFightReplyResult.class, interfaceC21248117ym13), TuplesKt.to(ILinkRoomFightSelectGuestsResult.class, interfaceC21248117ym14), TuplesKt.to(LinkRoomFightSelectGuestsResult.class, interfaceC21248117ym14), TuplesKt.to(IRoomBattleCancelMatchResponse.class, interfaceC21248117ym15), TuplesKt.to(RoomBattleCancelMatchResponse.class, interfaceC21248117ym15), TuplesKt.to(IRoomBattleMatchCancelReserveResponse.class, interfaceC21248117ym16), TuplesKt.to(RoomBattleMatchCancelReserveResponse.class, interfaceC21248117ym16), TuplesKt.to(IRoomBattleMatchReserveResponse.class, interfaceC21248117ym17), TuplesKt.to(RoomBattleMatchReserveResponse.class, interfaceC21248117ym17), TuplesKt.to(IRoomBattleMatchResponse.class, interfaceC21248117ym18), TuplesKt.to(RoomBattleMatchResponse.class, interfaceC21248117ym18), TuplesKt.to(IRoomBattleMatchStatusContent.class, interfaceC21248117ym19), TuplesKt.to(RoomBattleMatchStatusContent.class, interfaceC21248117ym19), TuplesKt.to(IRoomBattleRandomMatchNoExTimeLeftContent.class, interfaceC21248117ym20), TuplesKt.to(RoomBattleRandomMatchNoExTimeLeftContent.class, interfaceC21248117ym20), TuplesKt.to(ILinkRoomFightRoomInfo.class, interfaceC21248117ym21), TuplesKt.to(LinkRoomFightRoomInfo.class, interfaceC21248117ym21), TuplesKt.to(GetStarWishSettingResponse.class, GetStarWishSettingResponse.c), TuplesKt.to(C2508109lU.class, C2508109lU.i), TuplesKt.to(StarWishOpenResponse.class, StarWishOpenResponse.c), TuplesKt.to(ISelfDisciplinePunchInfoResponse.class, interfaceC21248117ym22), TuplesKt.to(SelfDisciplinePunchInfoResponse.class, interfaceC21248117ym22), TuplesKt.to(IPunchInfo.class, interfaceC21248117ym23), TuplesKt.to(PunchInfo.class, interfaceC21248117ym23));
    }
}
