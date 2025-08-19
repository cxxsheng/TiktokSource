package X;

import com.bytedance.android.live.broadcast.api.model.AnchorApplyDetail;
import com.bytedance.android.live.broadcast.api.model.AnchorPermissionResponse__ProtoDecoder;
import com.bytedance.android.live.broadcast.api.model.BroadcastConfig_BroadcastGuideConfig__ProtoDecoder;
import com.bytedance.android.live.broadcast.api.model.BroadcastConfig__ProtoDecoder;
import com.bytedance.android.live.broadcast.api.model.CategoryNode;
import com.bytedance.android.live.broadcast.api.model.CategoryNode__ProtoDecoder;
import com.bytedance.android.live.broadcast.api.model.ConfigItemPre;
import com.bytedance.android.live.broadcast.api.model.CounteractInfo;
import com.bytedance.android.live.broadcast.api.model.CounteractInfo__ProtoDecoder;
import com.bytedance.android.live.broadcast.api.model.CreatePageConfigPre;
import com.bytedance.android.live.broadcast.api.model.GetExemptionListResponse;
import com.bytedance.android.live.broadcast.api.model.GetGroupListResponse;
import com.bytedance.android.live.broadcast.api.model.GroupConfigPre;
import com.bytedance.android.live.broadcast.api.model.LatestBanRecord;
import com.bytedance.android.live.broadcast.api.model.LiveDurationMissionInfoMessage;
import com.bytedance.android.live.broadcast.api.model.LiveDurationMissionInfoMessage__ProtoDecoder;
import com.bytedance.android.live.broadcast.api.model.ObsAuditStatusInfo__ProtoDecoder;
import com.bytedance.android.live.broadcast.api.model.PreBlockInfoResponse;
import com.bytedance.android.live.broadcast.api.model.PreCreateInfoResponse;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.api.model.RoomIntroInfo;
import com.bytedance.android.live.broadcast.api.model.RoomStatusData;
import com.bytedance.android.live.broadcast.api.model.RoomStatusResponse;
import com.bytedance.android.live.broadcast.api.model.ScreenChatSettingGetResponse;
import com.bytedance.android.live.broadcast.api.model.SensitiveWordsCheckResult__ProtoDecoder;
import com.bytedance.android.live.broadcast.api.model.ShareListResponse;
import com.bytedance.android.live.broadcast.api.model.StartLiveVisibilityUserList;
import com.bytedance.android.live.broadcast.api.model.TabConfigPre;
import com.bytedance.android.live.broadcast.api.model.ToolbarPermissionAlertResponse;
import com.bytedance.android.live.broadcast.api.model.UserFollowList;
import com.bytedance.android.live.broadcast.api.model.UserFriendsList;
import com.bytedance.android.live.broadcast.api.model.VisibilityHistoryUser;
import com.bytedance.android.live.broadcast.api.model.WelfarePermissionInfo;
import com.bytedance.android.live.broadcast.api.model.WelfarePermissionInfo__ProtoDecoder;
import com.bytedance.android.live.broadcast.api.model.component.AudienceLimitSubComponent;
import com.bytedance.android.live.broadcast.api.model.component.BaseComponentModel;
import com.bytedance.android.live.broadcast.api.model.component.BottomToolBarComponent;
import com.bytedance.android.live.broadcast.api.model.component.CategoryComponent;
import com.bytedance.android.live.broadcast.api.model.component.ComponentConfig;
import com.bytedance.android.live.broadcast.api.model.component.ComponentDescription;
import com.bytedance.android.live.broadcast.api.model.component.CoverSubComponent;
import com.bytedance.android.live.broadcast.api.model.component.CreateButtonComponent;
import com.bytedance.android.live.broadcast.api.model.component.CreateModeComponent;
import com.bytedance.android.live.broadcast.api.model.component.CustomerServiceComponent;
import com.bytedance.android.live.broadcast.api.model.component.LiveTopicComponent;
import com.bytedance.android.live.broadcast.api.model.component.LocationSubComponent;
import com.bytedance.android.live.broadcast.api.model.component.TitleSubComponent;
import com.bytedance.android.live.broadcast.api.model.component.TopAreaComponent;
import com.bytedance.android.live.broadcast.api.model.component.VisibilitySubComponent;
import com.bytedance.android.live.broadcast.api.model.multicamera.RTCInfo;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.0o52, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1463570o52 extends AbstractC21246917ya {
    public static final C09TU LJ = new AbstractC21247017yb(0) { // from class: X.09TU
        @Override // X.AbstractC21247017yb
        public final AbstractC21246917ya LIZ() {
            return C1463570o52.LJFF;
        }
    };
    public static final C1463570o52 LJFF = new C1463570o52();
    public final Set<Class<?>> LIZJ = SetsKt__SetsKt.setOf((Object[]) new Class[]{C1463680o5D.class, C1463650o5A.class, C1445510nbu.class, CounteractInfo.class, WelfarePermissionInfo.class, CategoryNode.class, LiveDurationMissionInfoMessage.class, C1463640o59.class, C1448410nga.class, AnchorApplyDetail.class, C261910A8c.class, C2501909kU.class, LatestBanRecord.class, PreBlockInfoResponse.class, PreCreateInfoResponse.class, ConfigItemPre.class, CreatePageConfigPre.class, TabConfigPre.class, GroupConfigPre.class, RoomCreateInfo.class, RoomCreateInfo.ActivityBanner.class, RoomCreateInfo.BannerList.class, C1463550o50.class, RoomCreateInfo.AnchorFansInfo.class, RoomCreateInfo.PushStreamInfo.class, C0ACJ.class, RoomCreateInfo.AnchorInfoBarData.class, C2538209qL.class, C2537709qG.class, RoomCreateInfo.BlockDetail.class, RoomCreateInfo.ConfigItem.class, RoomCreateInfo.GroupConfig.class, RoomCreateInfo.TabConfig.class, RoomCreateInfo.CreatePageConfig.class, C2537909qI.class, C2585009xt.class, C2458809dX.class, C2436309Zu.class, C1463560o51.class, C0A9W.class, C1463590o54.class, C1463540o4z.class, C2491509io.class, C2526109oO.class, C2473909fy.class, C0A70.class, C261070A4w.class, C1463580o53.class, C2491709iq.class, RoomIntroInfo.class, RoomStatusData.class, RoomStatusResponse.class, ScreenChatSettingGetResponse.class, C260130A1g.class, ShareListResponse.class, C263120ACt.class, C2533209pX.class, StartLiveVisibilityUserList.class, VisibilityHistoryUser.class, C2553909ss.class, UserFollowList.class, GetGroupListResponse.class, C2552809sh.class, UserFriendsList.class, C2524709oA.class, GetExemptionListResponse.class, C2524509o8.class, ToolbarPermissionAlertResponse.class, C2570509vY.class, BaseComponentModel.class, ComponentConfig.class, ComponentDescription.class, TopAreaComponent.class, TitleSubComponent.class, CoverSubComponent.class, LocationSubComponent.class, VisibilitySubComponent.class, AudienceLimitSubComponent.class, CategoryComponent.class, CreateButtonComponent.class, LiveTopicComponent.class, BottomToolBarComponent.class, CreateModeComponent.class, C2580609xB.class, CustomerServiceComponent.class, RTCInfo.class});
    public final Set<String> LIZLLL = SetsKt__SetsKt.setOf((Object[]) new String[]{"webcast.api.room.LiveSenarioMessage", "webcast.api.room.LiveSenarioMessage.LiveToastMessage", "webcast.api.room.GetObsAuditStatusResponse.AuditStatus", "webcast.api.room.RoomEndingCounteractInfoResponse.CounteractInfo", "webcast.api.user.PermissionData.WelfarePermissionInfo", "webcast.api.room.ListCategoryResponse.CategoryNode", "webcast.api.room.RoomEndingCounteractInfoResponse.LiveDurationMissionInfoMessage", "webcast.api.gamelive.CreateCategoryReviewResponse.Data", "webcast.api.anchor.AnchorPermissionStatusResponse.Data", "webcast.api.anchor.AnchorPermissionStatusResponse.ApplyDetail", "webcast.api.anchor.AnchorPermissionStatusResponse.ApplyRule", "webcast.ugm.api.webcast_anchor_manager.GenLiveRoomTopicResponse.ResponseData", "webcast.api.review.GetLatestBanRecordResponseData", "webcast.api.room.PreBlockInfoResponse.Data", "webcast.api.room.PreCreateInfoResponse.Data", "webcast.api.room.ConfigItemPre", "webcast.api.room.CreatePageConfigPre", "webcast.api.room.TabConfigPre", "webcast.api.room.GroupConfigPre", "webcast.api.room.CreateInfoResponse.CreateInfo", "webcast.api.room.CreateInfoResponse.Activity", "webcast.api.room.CreateInfoResponse.BannerList", "webcast.api.room.CreateInfoResponse.Banner", "webcast.api.room.AnchorFansInfo", "webcast.api.room.PushStreamInfo", "webcast.api.room.PushStreamInfo.Resolution", "webcast.api.room.AnchorInfoBarData", "webcast.api.room.CreateInfoResponse.PublicAreaConfig", "webcast.api.room.CreateInfoResponse.AnchorInfo", "webcast.api.room.BlockDetail", "webcast.api.room.CreateInfoResponse.ConfigItem", "webcast.api.room.CreateInfoResponse.GroupConfig", "webcast.api.room.CreateInfoResponse.TabConfig", "webcast.api.room.CreateInfoResponse.CreatePageConfig", "webcast.api.room.CreateInfoResponse.AnchorMonitorInfo", "webcast.api.room.CreateInfoResponse.FansClubConfig", "webcast.api.room.CreateInfoResponse.SettingPrompt", "webcast.api.room.RoomCreateCircleInfo", "webcast.api.room.PreviewStreamInfo", "webcast.api.room.CreateInfoResponse.StarInfo", "webcast.data.ReplaySetting", "webcast.api.room.PaidLiveInfo", "webcast.api.room.DesireInfo", "webcast.api.room.SpeedTestInfo", "webcast.api.room.ActivityDeclaration", "webcast.api.room.AudienceLinkmicInfo", "webcast.api.room.DisableInfo", "webcast.api.room.CreateInfoResponse.ConfigInfo", "webcast.api.room.CreateInfoResponse.LinkmicSetting", "webcast.api.room.CreateInfoResponse.RoomIntroInfo", "webcast.api.gamelive.GameRoomStatsData", "webcast.api.gamelive.GameRoomStatsResponse.Data", "webcast.api.privilege.ScreenChatSettingGetResponse.Data", "webcast.api.privilege.ScreenChatSetting", "webcast.api.room.ShareListResponse.ResponseData", "webcast.api.room.ShareListResponse.ResponseUserData", "webcast.api.room.ShareListResponse.ResponseGroupData", "webcast.api.user.VisibleListData", "webcast.api.user.LiveUserInfo", "webcast.api.user.VisibleListData.GroupInfo", "webcast.api.user.UserFollowListResponseData", "webcast.api.distribution.GetGroupListResponse.ResponseData", "webcast.api.distribution.GetGroupListResponse.GroupInfo", "webcast.api.user.UserFriendListResponseData", "webcast.api.user.VisibleStatusFullUpdateData", "webcast.api.user.ExemptionListData", "webcast.api.user.UpdateExemptionListData", "webcast.api.room.ToolbarPermissionAlertResponse.Data", "webcast.api.room.ToolbarPermissionAlertResponse.Alert", "webcast.api.room.BaseComponent", "webcast.api.room.ComponentConfig", "webcast.api.room.ComponentConfig.ComponentDescription", "webcast.api.room.TopAreaComponent", "webcast.api.room.TopAreaComponent.TitleSubComponent", "webcast.api.room.TopAreaComponent.CoverSubComponent", "webcast.api.room.TopAreaComponent.LocationSubComponent", "webcast.api.room.TopAreaComponent.VisibilitySubComponent", "webcast.api.room.TopAreaComponent.AudienceLimitSubComponent", "webcast.api.room.CategoryComponent", "webcast.api.room.CreateButtonComponent", "webcast.api.room.LiveTopicComponent", "webcast.api.room.BottomToolBarComponent", "webcast.api.room.CreateModeComponent", "webcast.api.room.TabConfig", "webcast.api.room.CustomerServiceComponent", "webcast.api.room.RTCInfo"});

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
        BroadcastConfig__ProtoDecoder.Companion.getClass();
        BroadcastConfig_BroadcastGuideConfig__ProtoDecoder.Companion.getClass();
        ObsAuditStatusInfo__ProtoDecoder.Companion.getClass();
        CounteractInfo__ProtoDecoder.Companion.getClass();
        WelfarePermissionInfo__ProtoDecoder.Companion.getClass();
        CategoryNode__ProtoDecoder.Companion.getClass();
        LiveDurationMissionInfoMessage__ProtoDecoder.Companion.getClass();
        SensitiveWordsCheckResult__ProtoDecoder.Companion.getClass();
        AnchorPermissionResponse__ProtoDecoder.Companion.getClass();
        LatestBanRecord.Companion.getClass();
        PreBlockInfoResponse.Companion.getClass();
        RoomIntroInfo.Companion.getClass();
        RoomStatusData.Companion.getClass();
        RoomStatusResponse.Companion.getClass();
        ScreenChatSettingGetResponse.Companion.getClass();
        BaseComponentModel.Companion.getClass();
        ComponentConfig.Companion.getClass();
        ComponentDescription.Companion.getClass();
        TopAreaComponent.Companion.getClass();
        TitleSubComponent.Companion.getClass();
        CoverSubComponent.Companion.getClass();
        LocationSubComponent.Companion.getClass();
        VisibilitySubComponent.Companion.getClass();
        AudienceLimitSubComponent.Companion.getClass();
        CategoryComponent.Companion.getClass();
        CreateButtonComponent.Companion.getClass();
        LiveTopicComponent.Companion.getClass();
        BottomToolBarComponent.Companion.getClass();
        CustomerServiceComponent.Companion.getClass();
        RTCInfo.Companion.getClass();
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to(C1463680o5D.class, BroadcastConfig__ProtoDecoder.META), TuplesKt.to(C1463650o5A.class, BroadcastConfig_BroadcastGuideConfig__ProtoDecoder.META), TuplesKt.to(C1445510nbu.class, ObsAuditStatusInfo__ProtoDecoder.META), TuplesKt.to(CounteractInfo.class, CounteractInfo__ProtoDecoder.META), TuplesKt.to(WelfarePermissionInfo.class, WelfarePermissionInfo__ProtoDecoder.META), TuplesKt.to(CategoryNode.class, CategoryNode__ProtoDecoder.META), TuplesKt.to(LiveDurationMissionInfoMessage.class, LiveDurationMissionInfoMessage__ProtoDecoder.META), TuplesKt.to(C1463640o59.class, SensitiveWordsCheckResult__ProtoDecoder.META), TuplesKt.to(C1448410nga.class, AnchorPermissionResponse__ProtoDecoder.META), TuplesKt.to(AnchorApplyDetail.class, AnchorApplyDetail.c), TuplesKt.to(C261910A8c.class, C261910A8c.f), TuplesKt.to(C2501909kU.class, C2501909kU.b), TuplesKt.to(LatestBanRecord.class, LatestBanRecord.META), TuplesKt.to(PreBlockInfoResponse.class, PreBlockInfoResponse.META), TuplesKt.to(PreCreateInfoResponse.class, PreCreateInfoResponse.f5568t), TuplesKt.to(ConfigItemPre.class, ConfigItemPre.v), TuplesKt.to(CreatePageConfigPre.class, CreatePageConfigPre.c), TuplesKt.to(TabConfigPre.class, TabConfigPre.c), TuplesKt.to(GroupConfigPre.class, GroupConfigPre.d), TuplesKt.to(RoomCreateInfo.class, RoomCreateInfo.G2), TuplesKt.to(RoomCreateInfo.ActivityBanner.class, RoomCreateInfo.ActivityBanner.g), TuplesKt.to(RoomCreateInfo.BannerList.class, RoomCreateInfo.BannerList.c), TuplesKt.to(C1463550o50.class, C1463550o50.i), TuplesKt.to(RoomCreateInfo.AnchorFansInfo.class, RoomCreateInfo.AnchorFansInfo.g), TuplesKt.to(RoomCreateInfo.PushStreamInfo.class, RoomCreateInfo.PushStreamInfo.e), TuplesKt.to(C0ACJ.class, C0ACJ.d), TuplesKt.to(RoomCreateInfo.AnchorInfoBarData.class, RoomCreateInfo.AnchorInfoBarData.f), TuplesKt.to(C2538209qL.class, C2538209qL.c), TuplesKt.to(C2537709qG.class, C2537709qG.c), TuplesKt.to(RoomCreateInfo.BlockDetail.class, RoomCreateInfo.BlockDetail.o), TuplesKt.to(RoomCreateInfo.ConfigItem.class, RoomCreateInfo.ConfigItem.v), TuplesKt.to(RoomCreateInfo.GroupConfig.class, RoomCreateInfo.GroupConfig.d), TuplesKt.to(RoomCreateInfo.TabConfig.class, RoomCreateInfo.TabConfig.d), TuplesKt.to(RoomCreateInfo.CreatePageConfig.class, RoomCreateInfo.CreatePageConfig.e), TuplesKt.to(C2537909qI.class, C2537909qI.c), TuplesKt.to(C2585009xt.class, C2585009xt.f), TuplesKt.to(C2458809dX.class, C2458809dX.c), TuplesKt.to(C2436309Zu.class, C2436309Zu.d), TuplesKt.to(C1463560o51.class, C1463560o51.f3380m), TuplesKt.to(C0A9W.class, C0A9W.d), TuplesKt.to(C1463590o54.class, C1463590o54.h), TuplesKt.to(C1463540o4z.class, C1463540o4z.k), TuplesKt.to(C2491509io.class, C2491509io.c), TuplesKt.to(C2526109oO.class, C2526109oO.d), TuplesKt.to(C2473909fy.class, C2473909fy.d), TuplesKt.to(C0A70.class, C0A70.d), TuplesKt.to(C261070A4w.class, C261070A4w.f), TuplesKt.to(C1463580o53.class, C1463580o53.h), TuplesKt.to(C2491709iq.class, C2491709iq.d), TuplesKt.to(RoomIntroInfo.class, RoomIntroInfo.META), TuplesKt.to(RoomStatusData.class, RoomStatusData.META), TuplesKt.to(RoomStatusResponse.class, RoomStatusResponse.META), TuplesKt.to(ScreenChatSettingGetResponse.class, ScreenChatSettingGetResponse.META), TuplesKt.to(C260130A1g.class, C260130A1g.f), TuplesKt.to(ShareListResponse.class, ShareListResponse.d), TuplesKt.to(C263120ACt.class, C263120ACt.h), TuplesKt.to(C2533209pX.class, C2533209pX.e), TuplesKt.to(StartLiveVisibilityUserList.class, StartLiveVisibilityUserList.g), TuplesKt.to(VisibilityHistoryUser.class, VisibilityHistoryUser.j), TuplesKt.to(C2553909ss.class, C2553909ss.f), TuplesKt.to(UserFollowList.class, UserFollowList.f), TuplesKt.to(GetGroupListResponse.class, GetGroupListResponse.e), TuplesKt.to(C2552809sh.class, C2552809sh.f), TuplesKt.to(UserFriendsList.class, UserFriendsList.f), TuplesKt.to(C2524709oA.class, C2524709oA.f), TuplesKt.to(GetExemptionListResponse.class, GetExemptionListResponse.c), TuplesKt.to(C2524509o8.class, C2524509o8.d), TuplesKt.to(ToolbarPermissionAlertResponse.class, ToolbarPermissionAlertResponse.d), TuplesKt.to(C2570509vY.class, C2570509vY.e), TuplesKt.to(BaseComponentModel.class, BaseComponentModel.META), TuplesKt.to(ComponentConfig.class, ComponentConfig.META), TuplesKt.to(ComponentDescription.class, ComponentDescription.META), TuplesKt.to(TopAreaComponent.class, TopAreaComponent.META), TuplesKt.to(TitleSubComponent.class, TitleSubComponent.META), TuplesKt.to(CoverSubComponent.class, CoverSubComponent.META), TuplesKt.to(LocationSubComponent.class, LocationSubComponent.META), TuplesKt.to(VisibilitySubComponent.class, VisibilitySubComponent.META), TuplesKt.to(AudienceLimitSubComponent.class, AudienceLimitSubComponent.META), TuplesKt.to(CategoryComponent.class, CategoryComponent.META), TuplesKt.to(CreateButtonComponent.class, CreateButtonComponent.META), TuplesKt.to(LiveTopicComponent.class, LiveTopicComponent.META), TuplesKt.to(BottomToolBarComponent.class, BottomToolBarComponent.META), TuplesKt.to(CreateModeComponent.class, CreateModeComponent.e), TuplesKt.to(C2580609xB.class, C2580609xB.d), TuplesKt.to(CustomerServiceComponent.class, CustomerServiceComponent.META), TuplesKt.to(RTCInfo.class, RTCInfo.META));
    }
}
