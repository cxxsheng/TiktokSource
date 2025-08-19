package X;

import com.bytedance.android.live.broadcastgame.channel.GameEffectResponse__ProtoDecoder;
import com.bytedance.android.live.broadcastgame.opengame.network.BootConfigResponse_Ability__ProtoDecoder;
import com.bytedance.android.live.broadcastgame.opengame.network.BootConfigResponse_Crypt__ProtoDecoder;
import com.bytedance.android.live.broadcastgame.opengame.network.BootConfigResponse_Domain__ProtoDecoder;
import com.bytedance.android.live.broadcastgame.opengame.network.BootConfigResponse__ProtoDecoder;
import com.bytedance.android.live.broadcastgame.opengame.network.CheckIndividualPlayerResponse__ProtoDecoder;
import com.bytedance.android.live.broadcastgame.opengame.network.CreateOrderIdResponse__ProtoDecoder;
import com.bytedance.android.live.broadcastgame.opengame.network.EntranceVisiableResponse__ProtoDecoder;
import com.bytedance.android.live.broadcastgame.opengame.network.EntranceVisibleResponseV2;
import com.bytedance.android.live.broadcastgame.opengame.network.EntranceVisionResponse;
import com.bytedance.android.live.broadcastgame.opengame.network.FollowStatusResponse_FollowInfo__ProtoDecoder;
import com.bytedance.android.live.broadcastgame.opengame.network.FollowStatusResponse__ProtoDecoder;
import com.bytedance.android.live.broadcastgame.opengame.network.GetApiConfigResponse__ProtoDecoder;
import com.bytedance.android.live.broadcastgame.opengame.network.GetCryptResponse_Crypt__ProtoDecoder;
import com.bytedance.android.live.broadcastgame.opengame.network.GetCryptResponse__ProtoDecoder;
import com.bytedance.android.live.broadcastgame.opengame.network.GetReportReasonListResponse_ReasonInfo__ProtoDecoder;
import com.bytedance.android.live.broadcastgame.opengame.network.GetReportReasonListResponse__ProtoDecoder;
import com.bytedance.android.live.broadcastgame.opengame.network.GetUserCollectionStatusResponse_UserCollectionStatus__ProtoDecoder;
import com.bytedance.android.live.broadcastgame.opengame.network.GetUserCollectionStatusResponse__ProtoDecoder;
import com.bytedance.android.live.broadcastgame.opengame.network.GetUserPropInfoResponse;
import com.bytedance.android.live.broadcastgame.opengame.network.OpenAppStartResponse__ProtoDecoder;
import com.bytedance.android.live.broadcastgame.opengame.network.OpenAppStopResponse__ProtoDecoder;
import com.bytedance.android.live.broadcastgame.opengame.network.OpenAudienceStartResponse__ProtoDecoder;
import com.bytedance.android.live.broadcastgame.opengame.network.OpenAudienceStopResponse__ProtoDecoder;
import com.bytedance.android.live.broadcastgame.opengame.network.OpenRoomInfoResponse_RoomInfo__ProtoDecoder;
import com.bytedance.android.live.broadcastgame.opengame.network.OpenRoomInfoResponse__ProtoDecoder;
import com.bytedance.android.live.broadcastgame.opengame.network.OpenUserInfoResponse_UserInfo__ProtoDecoder;
import com.bytedance.android.live.broadcastgame.opengame.network.OpenUserInfoResponse__ProtoDecoder;
import com.bytedance.android.live.broadcastgame.opengame.network.OpenUserInfoV2Response_UserInfo__ProtoDecoder;
import com.bytedance.android.live.broadcastgame.opengame.network.OpenUserInfoV2Response__ProtoDecoder;
import com.bytedance.android.live.broadcastgame.opengame.network.PayDiamondsResponse__ProtoDecoder;
import com.bytedance.android.live.broadcastgame.opengame.network.PayDiamondsV2Response__ProtoDecoder;
import com.bytedance.android.live.broadcastgame.opengame.network.PayOrderStatusResponse__ProtoDecoder;
import com.bytedance.android.live.broadcastgame.opengame.network.SubmitReportBaseInfoResponse__ProtoDecoder;
import com.bytedance.android.live.broadcastgame.opengame.network.TotalDiamondResponse__ProtoDecoder;
import com.bytedance.android.live.broadcastgame.opengame.network.model.CancelCollectResponse;
import com.bytedance.android.live.broadcastgame.opengame.network.model.CardImage;
import com.bytedance.android.live.broadcastgame.opengame.network.model.CollectResponse;
import com.bytedance.android.live.broadcastgame.opengame.network.model.GetGameCardInfoResponse;
import com.bytedance.android.live.broadcastgame.opengame.network.model.QueryUserStatusResponse;
import com.bytedance.android.live.broadcastgame.xplay.XplayApi;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.0oOK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1475530oOK extends AbstractC21246917ya {
    public static final C2417709Sq LJ = new AbstractC21247017yb(0) { // from class: X.09Sq
        @Override // X.AbstractC21247017yb
        public final AbstractC21246917ya LIZ() {
            return C1475530oOK.LJFF;
        }
    };
    public static final C1475530oOK LJFF = new C1475530oOK();
    public final Set<Class<?>> LIZJ = SetsKt__SetsKt.setOf((Object[]) new Class[]{C1475870oOs.class, C1475500oOH.class, C1475480oOF.class, C1475800oOl.class, C1475810oOm.class, C1475710oOc.class, C1475730oOe.class, C1476130oPI.class, C1475690oOa.class, C1475140oNh.class, C1475190oNm.class, C1475170oNk.class, C1475160oNj.class, C1475760oOh.class, C1475850oOq.class, C1475840oOp.class, C1475350oO2.class, C1475440oOB.class, C1459260ny5.class, C1459240ny3.class, C1475700oOb.class, C1474060oLx.class, C1459430nyM.class, C1475340oO1.class, C1475270oNu.class, C1475750oOg.class, C1465910o8o.class, C1474100oM1.class, C1474110oM2.class, C1468480oCx.class, C1473990oLq.class, C1473840oLb.class, C2478709gk.class, C2526409oR.class, C2526609oT.class, C2436509Zw.class, C2507509lO.class, EntranceVisibleResponseV2.class, C2495309jQ.class, EntranceVisionResponse.class, C2573209vz.class, GetUserPropInfoResponse.class, C2431209Xv.class, C2431409Xx.class, C09ZV.class, C09ZX.class, C2502109kW.class, C2466709eo.class, C2502309kY.class, C2502509ka.class, C2502709kc.class, CardImage.class, C09XT.class, C09Y4.class, C09XX.class, CollectResponse.class, C0A9M.class, C09XV.class, CancelCollectResponse.class, C0A9J.class, C09XZ.class, C2554509sy.class, QueryUserStatusResponse.class, QueryUserStatusResponse.Data.class, GetGameCardInfoResponse.class, C2431809Yb.class, C2462209e5.class, C2462409e7.class, XplayApi.GetInteractEntranceCellResponse.class});
    public final Set<String> LIZLLL = SetsKt__SetsKt.setOf((Object[]) new String[]{"webcast.game.api.GameEffectResponse.Data", "webcast.open.api.GetRoomInfoResponse.Data", "webcast.open.api.GetRoomInfoResponse.Data.RoomInfo", "webcast.open.api.PayOrderResponse.Data", "webcast.open.api.SimpleGetDiamondOrderResponse.Data", "webcast.open.api.GetUserCollectionStatusResponse.Data", "webcast.open.api.GetUserCollectionStatusResponse.Data.UserCollectionStatus", "webcast.open.api.GetAPIConfigResponse.Data", "webcast.open.api.IsIndividualPlayerResponse.Data", "webcast.open.api.GetBootConfigResponse.Data", "webcast.open.api.GetBootConfigResponse.Data.RoomCrypt", "webcast.open.api.GetBootConfigResponse.Data.Ability", "webcast.open.api.GetBootConfigResponse.Data.Domain", "webcast.open.api.PayDiamondsResponse.Data", "webcast.open.api.AudienceStopAppletResponse", "webcast.open.api.StopAppResponse.Data", "webcast.open.api.GetFollowAnchorStatusResponse.Data", "webcast.open.api.GetFollowAnchorStatusResponse.Data.FollowInfo", "webcast.open.api.GetReportReasonListResponse.Data", "webcast.open.api.GetReportReasonListResponse.ReasonInfo", "webcast.open.api.CreateOrderIDResponse.Data", "webcast.open.api.StartAppResponse.Data", "webcast.open.api.SubmitReportBaseInfoResponse.Data", "webcast.open.api.GetMineInfoResponse.Data", "webcast.open.api.GetMineInfoResponse.Data.UserInfo", "webcast.open.api.GetTotalDiamondsResponse.Data", "webcast.open.api.AudienceStartAppletResponse.Data", "webcast.open.api.GetRoomCryptResponse.Data", "webcast.open.api.GetRoomCryptResponse.Data.Crypt", "webcast.api.stamp.EntranceVisiableResponse.Data", "webcast.open.api.GetMineUnencryptedInfoResponse.Data", "webcast.open.api.GetMineUnencryptedInfoResponse.Data.UserUnencryptedInfo", "webcast.game.api.ConfigExtraResponse.Data", "webcast.api.linkmic_profit.GameStartResponse.ResponseData", "webcast.api.linkmic_profit.GameStopResponse.ResponseData", "webcast.open.api.IsIntermediateIndividualPlayerResponse.Data", "webcast.open.api.CreatePropUsageOrderResponse.Data", "webcast.open.user_interact.EntranceVisibleV2Response.Data", "webcast.open.user_interact.EntranceVision", "webcast.open.user_interact.EntranceVisionResponse.Data", "webcast.open.api.PropStruct", "webcast.open.api.GetPlayerPropInfoResponse.Data", "webcast.open.api.InviteUserResponse.Data", "webcast.open.api.KickOutUserResponse.Data", "webcast.open.api.DisableUserCameraResponse.Data", "webcast.open.api.DisableUserMicrophoneResponse.Data", "webcast.open.api.RunPerformanceTaskResponse.Data", "webcast.open.api.GetPerformanceTaskStatusResponse.Data", "webcast.open.api.FinishPerformanceTaskResponse.Data", "webcast.open.api.UploadPerformanceDataResponse.Data", "webcast.open.api.UserCollectAppResponse.Data", "webcast.data.CardImage", "webcast.gameplay.api.AudienceStartGameRequest", "webcast.gameplay.api.AudienceStopGameRequest", "webcast.gameplay.api.CollectRequest", "webcast.gameplay.api.CollectResponse", "webcast.gameplay.api.CollectResponse.Data", "webcast.gameplay.api.CancelCollectRequest", "webcast.gameplay.api.CancelCollectResponse", "webcast.gameplay.api.CancelCollectResponse.Data", "webcast.gameplay.api.QueryUserStatusRequest", "webcast.gameplay.api.AppletUserInfo", "webcast.gameplay.api.QueryUserStatusResponse", "webcast.gameplay.api.QueryUserStatusResponse.Data", "webcast.api.stamp.GetGameCardInfoResponse.Data", "webcast.api.stamp.GetGameCardStatusResponse.Data", "webcast.api.stamp.PreModifyCheckRequest", "webcast.api.stamp.PreModifyCheckResponse.Data", "webcast.open.anchor_mount_mobile.GetInteractEntranceCellResponse.ResponseData"});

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
        GameEffectResponse__ProtoDecoder.Companion.getClass();
        OpenRoomInfoResponse__ProtoDecoder.Companion.getClass();
        OpenRoomInfoResponse_RoomInfo__ProtoDecoder.Companion.getClass();
        PayDiamondsV2Response__ProtoDecoder.Companion.getClass();
        PayOrderStatusResponse__ProtoDecoder.Companion.getClass();
        GetUserCollectionStatusResponse__ProtoDecoder.Companion.getClass();
        GetUserCollectionStatusResponse_UserCollectionStatus__ProtoDecoder.Companion.getClass();
        GetApiConfigResponse__ProtoDecoder.Companion.getClass();
        CheckIndividualPlayerResponse__ProtoDecoder.Companion.getClass();
        BootConfigResponse__ProtoDecoder.Companion.getClass();
        BootConfigResponse_Crypt__ProtoDecoder.Companion.getClass();
        BootConfigResponse_Ability__ProtoDecoder.Companion.getClass();
        BootConfigResponse_Domain__ProtoDecoder.Companion.getClass();
        PayDiamondsResponse__ProtoDecoder.Companion.getClass();
        OpenAudienceStopResponse__ProtoDecoder.Companion.getClass();
        OpenAppStopResponse__ProtoDecoder.Companion.getClass();
        FollowStatusResponse__ProtoDecoder.Companion.getClass();
        FollowStatusResponse_FollowInfo__ProtoDecoder.Companion.getClass();
        GetReportReasonListResponse__ProtoDecoder.Companion.getClass();
        GetReportReasonListResponse_ReasonInfo__ProtoDecoder.Companion.getClass();
        CreateOrderIdResponse__ProtoDecoder.Companion.getClass();
        OpenAppStartResponse__ProtoDecoder.Companion.getClass();
        SubmitReportBaseInfoResponse__ProtoDecoder.Companion.getClass();
        OpenUserInfoResponse__ProtoDecoder.Companion.getClass();
        OpenUserInfoResponse_UserInfo__ProtoDecoder.Companion.getClass();
        TotalDiamondResponse__ProtoDecoder.Companion.getClass();
        OpenAudienceStartResponse__ProtoDecoder.Companion.getClass();
        GetCryptResponse__ProtoDecoder.Companion.getClass();
        GetCryptResponse_Crypt__ProtoDecoder.Companion.getClass();
        EntranceVisiableResponse__ProtoDecoder.Companion.getClass();
        OpenUserInfoV2Response__ProtoDecoder.Companion.getClass();
        OpenUserInfoV2Response_UserInfo__ProtoDecoder.Companion.getClass();
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to(C1475870oOs.class, GameEffectResponse__ProtoDecoder.META), TuplesKt.to(C1475500oOH.class, OpenRoomInfoResponse__ProtoDecoder.META), TuplesKt.to(C1475480oOF.class, OpenRoomInfoResponse_RoomInfo__ProtoDecoder.META), TuplesKt.to(C1475800oOl.class, PayDiamondsV2Response__ProtoDecoder.META), TuplesKt.to(C1475810oOm.class, PayOrderStatusResponse__ProtoDecoder.META), TuplesKt.to(C1475710oOc.class, GetUserCollectionStatusResponse__ProtoDecoder.META), TuplesKt.to(C1475730oOe.class, GetUserCollectionStatusResponse_UserCollectionStatus__ProtoDecoder.META), TuplesKt.to(C1476130oPI.class, GetApiConfigResponse__ProtoDecoder.META), TuplesKt.to(C1475690oOa.class, CheckIndividualPlayerResponse__ProtoDecoder.META), TuplesKt.to(C1475140oNh.class, BootConfigResponse__ProtoDecoder.META), TuplesKt.to(C1475190oNm.class, BootConfigResponse_Crypt__ProtoDecoder.META), TuplesKt.to(C1475170oNk.class, BootConfigResponse_Ability__ProtoDecoder.META), TuplesKt.to(C1475160oNj.class, BootConfigResponse_Domain__ProtoDecoder.META), TuplesKt.to(C1475760oOh.class, PayDiamondsResponse__ProtoDecoder.META), TuplesKt.to(C1475850oOq.class, OpenAudienceStopResponse__ProtoDecoder.META), TuplesKt.to(C1475840oOp.class, OpenAppStopResponse__ProtoDecoder.META), TuplesKt.to(C1475350oO2.class, FollowStatusResponse__ProtoDecoder.META), TuplesKt.to(C1475440oOB.class, FollowStatusResponse_FollowInfo__ProtoDecoder.META), TuplesKt.to(C1459260ny5.class, GetReportReasonListResponse__ProtoDecoder.META), TuplesKt.to(C1459240ny3.class, GetReportReasonListResponse_ReasonInfo__ProtoDecoder.META), TuplesKt.to(C1475700oOb.class, CreateOrderIdResponse__ProtoDecoder.META), TuplesKt.to(C1474060oLx.class, OpenAppStartResponse__ProtoDecoder.META), TuplesKt.to(C1459430nyM.class, SubmitReportBaseInfoResponse__ProtoDecoder.META), TuplesKt.to(C1475340oO1.class, OpenUserInfoResponse__ProtoDecoder.META), TuplesKt.to(C1475270oNu.class, OpenUserInfoResponse_UserInfo__ProtoDecoder.META), TuplesKt.to(C1475750oOg.class, TotalDiamondResponse__ProtoDecoder.META), TuplesKt.to(C1465910o8o.class, OpenAudienceStartResponse__ProtoDecoder.META), TuplesKt.to(C1474100oM1.class, GetCryptResponse__ProtoDecoder.META), TuplesKt.to(C1474110oM2.class, GetCryptResponse_Crypt__ProtoDecoder.META), TuplesKt.to(C1468480oCx.class, EntranceVisiableResponse__ProtoDecoder.META), TuplesKt.to(C1473990oLq.class, OpenUserInfoV2Response__ProtoDecoder.META), TuplesKt.to(C1473840oLb.class, OpenUserInfoV2Response_UserInfo__ProtoDecoder.META), TuplesKt.to(C2478709gk.class, C2478709gk.e), TuplesKt.to(C2526409oR.class, C2526409oR.c), TuplesKt.to(C2526609oT.class, C2526609oT.b), TuplesKt.to(C2436509Zw.class, C2436509Zw.c), TuplesKt.to(C2507509lO.class, C2507509lO.c), TuplesKt.to(EntranceVisibleResponseV2.class, EntranceVisibleResponseV2.c), TuplesKt.to(C2495309jQ.class, C2495309jQ.c), TuplesKt.to(EntranceVisionResponse.class, EntranceVisionResponse.c), TuplesKt.to(C2573209vz.class, C2573209vz.d), TuplesKt.to(GetUserPropInfoResponse.class, GetUserPropInfoResponse.d), TuplesKt.to(C2431209Xv.class, C2431209Xv.c), TuplesKt.to(C2431409Xx.class, C2431409Xx.c), TuplesKt.to(C09ZV.class, C09ZV.c), TuplesKt.to(C09ZX.class, C09ZX.c), TuplesKt.to(C2502109kW.class, C2502109kW.b), TuplesKt.to(C2466709eo.class, C2466709eo.e), TuplesKt.to(C2502309kY.class, C2502309kY.b), TuplesKt.to(C2502509ka.class, C2502509ka.b), TuplesKt.to(C2502709kc.class, C2502709kc.b), TuplesKt.to(CardImage.class, CardImage.d), TuplesKt.to(C09XT.class, C09XT.d), TuplesKt.to(C09Y4.class, C09Y4.c), TuplesKt.to(C09XX.class, C09XX.d), TuplesKt.to(CollectResponse.class, CollectResponse.c), TuplesKt.to(C0A9M.class, C0A9M.b), TuplesKt.to(C09XV.class, C09XV.d), TuplesKt.to(CancelCollectResponse.class, CancelCollectResponse.c), TuplesKt.to(C0A9J.class, C0A9J.b), TuplesKt.to(C09XZ.class, C09XZ.d), TuplesKt.to(C2554509sy.class, C2554509sy.d), TuplesKt.to(QueryUserStatusResponse.class, QueryUserStatusResponse.c), TuplesKt.to(QueryUserStatusResponse.Data.class, QueryUserStatusResponse.Data.c), TuplesKt.to(GetGameCardInfoResponse.class, GetGameCardInfoResponse.c), TuplesKt.to(C2431809Yb.class, C2431809Yb.c), TuplesKt.to(C2462209e5.class, C2462209e5.c), TuplesKt.to(C2462409e7.class, C2462409e7.c), TuplesKt.to(XplayApi.GetInteractEntranceCellResponse.class, XplayApi.GetInteractEntranceCellResponse.c));
    }
}
