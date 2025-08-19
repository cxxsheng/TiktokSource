package com.bytedance.android.live.room.report;

import X.AbstractC1816306xC;
import X.AbstractC212611182c;
import X.C04LX;
import X.C04YG;
import X.C074H;
import X.C076L;
import X.C0B36;
import X.C0C3F;
import X.C1134904Pg;
import X.C1139804Rd;
import X.C1186404dn;
import X.C13472058x;
import X.C1621630sBy;
import X.C1873907Fm;
import X.C1954907eS;
import X.C1955007eT;
import X.C1955107eU;
import X.C1955407eX;
import X.C1955507eY;
import X.C1955707ea;
import X.C1955807eb;
import X.C1956307eg;
import X.C1956707ek;
import X.C1956907em;
import X.C20675715oe;
import X.C2359291HGy;
import X.C274770Aj2;
import X.C274780Aj3;
import X.C312290C5w;
import X.C921690Zz2;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1702306eo;
import X.InterfaceC1702406ep;
import X.InterfaceC312270C5u;
import Y.AConsumerS91S0100000_3;
import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.annie.api.AnnieHelper;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.browser.webview.fragment.BaseWebDialogFragment;
import com.bytedance.android.live.commonui.LiveSettingKeys;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.room.IMiddlewareRoomService;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.room.api.ILiveShareService;
import com.bytedance.android.live.room.api.share.model.LiveShareType;
import com.bytedance.android.live.room.report.ReportTracer;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.model.LinkCrossRoomLog;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.live.LiveRoomState;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.util.url.UrlBuilder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes34.dex */
public final class LiveReportManager {
    public static final /* synthetic */ int LIZIZ = 0;
    public Pair<Long, String> LIZ;

    public LiveReportManager() {
        RxBus.LIZJ().LIZIZ(C1134904Pg.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new LiveReportManager$d$1(this), 65));
    }

    public static void LJFF(String str) {
        FragmentActivity fragmentActivity;
        ReportTracer.LIZIZ(ReportTracer.EventName.generate_report_anchor_dialog);
        int iLJIIJJI = (int) UtilityKotlinExtentionsKt.LJIIJJI(C1621630sBy.LJJI());
        int iLJIIJJI2 = (int) UtilityKotlinExtentionsKt.LJIIJJI(C1621630sBy.LJIL());
        if (iLJIIJJI2 < iLJIIJJI) {
            iLJIIJJI2 = iLJIIJJI;
            iLJIIJJI = iLJIIJJI2;
        }
        if (!new SSettingKey<Boolean>() { // from class: X.07ee
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            BaseWebDialogFragment baseWebDialogFragmentBuild = ((IBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).buildWebDialog(str).setWidth(iLJIIJJI).setHeight((int) (iLJIIJJI2 * 0.7f)).setGravity(80).setLandScapeCustomGravity(true).setLandScapeCustomHeight(true).setBackground(0).setShowDim(false).build();
            ActivityUtil.LIZ.getClass();
            Activity activityLIZLLL = ActivityUtil.LIZLLL();
            if ((activityLIZLLL instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLIZLLL) != null) {
                ReportTracer.LIZIZ(ReportTracer.EventName.report_anchor_dialog_show);
                LiveDialogFragment.Companion.getClass();
                C13472058x.LIZ(fragmentActivity, baseWebDialogFragmentBuild);
                ReportTracer.LJI();
                return;
            }
            return;
        }
        ActivityUtil.LIZ.getClass();
        Activity activityLIZLLL2 = ActivityUtil.LIZLLL();
        if (activityLIZLLL2 == null) {
            return;
        }
        Uri.Builder builderAppendQueryParameter = AnnieHelper.createH5SchemeBuilderByUrl(str).appendQueryParameter("width", String.valueOf(iLJIIJJI)).appendQueryParameter("height", String.valueOf((int) (iLJIIJJI2 * 0.7f))).appendQueryParameter("gravity", "bottom").appendQueryParameter("landscape_custom_gravity", ProfileManager.VERSION).appendQueryParameter("landscape_custom_height", ProfileManager.VERSION).appendQueryParameter("show_dim", ProfileManager.VERSION).appendQueryParameter("type", "popup");
        Map<String, ? extends String> value = C1186404dn.LIZ.getValue();
        if (value != null) {
            for (Map.Entry<String, ? extends String> entry : value.entrySet()) {
                builderAppendQueryParameter.appendQueryParameter(entry.getKey(), entry.getValue());
            }
        }
        IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class);
        Uri uriBuild = builderAppendQueryParameter.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        if (iBaseBrowserService.showHybridDialog(activityLIZLLL2, uriBuild, null) == null) {
            return;
        }
        ReportTracer.LIZIZ(ReportTracer.EventName.report_anchor_dialog_show);
        ReportTracer.LJI();
    }

    public final void LIZJ(C1955107eU reportParams) {
        String strValueOf;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epIn1;
        InterfaceC312270C5u value;
        C312290C5w c312290C5wLJJIII;
        String str;
        String secUid;
        boolean z;
        String str2;
        String str3;
        String str4;
        String str5;
        Intrinsics.checkNotNullParameter(reportParams, "reportParams");
        ReportTracer.LIZIZ(ReportTracer.EventName.report_full_link);
        String secUid2 = null;
        String str6 = "live";
        String str7 = "user";
        switch (C1955407eX.LIZIZ[C1955007eT.LIZ(reportParams).ordinal()]) {
            case 1:
                IBaseUser owner = reportParams.LIZJ.getOwner();
                if (owner != null) {
                    secUid2 = owner.getSecUid();
                }
                long id = reportParams.LIZJ.getId();
                String secUid3 = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().getSecUid();
                String idString = "";
                if (!Intrinsics.areEqual("pk", reportParams.LJ) && !Intrinsics.areEqual("anchor_linkmic", reportParams.LJ)) {
                    if (!Intrinsics.areEqual("audience_audio", reportParams.LJ) && !Intrinsics.areEqual("audience_linkmic", reportParams.LJ)) {
                        str = "";
                    } else {
                        ReportTracer.LIZIZ(ReportTracer.EventName.report_DHXT_link);
                        secUid = reportParams.LIZIZ.getSecUid();
                        Intrinsics.checkNotNullExpressionValue(secUid, "<get-secUid>(...)");
                        if (TextUtils.isEmpty(secUid)) {
                            idString = reportParams.LIZIZ.getIdString();
                            Intrinsics.checkNotNullExpressionValue(idString, "<get-idString>(...)");
                        }
                        str = reportParams.LJ;
                        LIZ(reportParams, new C1954907eS(secUid2, secUid3, str, secUid, id, reportParams.LIZIZ.isVcdContentAuthorized(), idString, reportParams.LJFF));
                        return;
                    }
                } else {
                    ReportTracer.LIZIZ(ReportTracer.EventName.report_DHXT_pk);
                    ReportTracer.LIZLLL(ReportTracer.EventName.report_pk_liveroomid, String.valueOf(reportParams.LIZIZ.getLiveRoomId()));
                    if (reportParams.LIZIZ.getLiveRoomId() == 0) {
                        C1956307eg.LIZ("report pk anchor' room id is 0");
                        ReportTracer.LJFF("report pk anchor' room id is 0");
                        return;
                    } else {
                        secUid2 = reportParams.LIZIZ.getSecUid();
                        secUid3 = reportParams.LIZIZ.getSecUid();
                        Intrinsics.checkNotNullExpressionValue(secUid3, "<get-secUid>(...)");
                        id = reportParams.LIZIZ.getLiveRoomId();
                        str = reportParams.LJ;
                    }
                }
                secUid = "";
                LIZ(reportParams, new C1954907eS(secUid2, secUid3, str, secUid, id, reportParams.LIZIZ.isVcdContentAuthorized(), idString, reportParams.LJFF));
                return;
            case 2:
                C1956307eg.LIZ("不再支持西头");
                ReportTracer.LJFF("don't support XT");
                return;
            case 3:
                IBaseUser owner2 = reportParams.LIZJ.getOwner();
                if (owner2 != null) {
                    secUid2 = owner2.getSecUid();
                }
                C1954907eS c1954907eS = new C1954907eS(secUid2, reportParams.LIZJ.getId(), ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().getSecUid());
                c1954907eS.LJIIJ = reportParams.LJIIJ;
                LIZ(reportParams, c1954907eS);
                return;
            case 4:
                C076L c076l = reportParams.LJI;
                if (c076l != null) {
                    User user = reportParams.LIZIZ;
                    IRoom iRoom = reportParams.LIZJ;
                    ReportTracer.LIZIZ(ReportTracer.EventName.generate_report_comment_url);
                    String str8 = reportParams.LIZLLL;
                    String str9 = reportParams.LJFF;
                    String value2 = C074H.LIZ.getValue();
                    UrlBuilder urlBuilder = new UrlBuilder(value2);
                    urlBuilder.addParam(UGCMonitor.EVENT_COMMENT, Uri.encode(c076l.LIZIZ()));
                    if (!TextUtils.isEmpty(c076l.LIZJ())) {
                        urlBuilder.addParam("sec_reported_user_id", c076l.LIZJ());
                    } else {
                        urlBuilder.addParam("reported_user_id", c076l.LIZJ());
                    }
                    if (!TextUtils.isEmpty(c076l.LJ())) {
                        urlBuilder.addParam("sec_reported_webcast_user_id", c076l.LJ());
                    }
                    urlBuilder.addParam("msg_id", c076l.LIZ());
                    urlBuilder.addParam("chat_type", c076l.LJI());
                    urlBuilder.addParam("room_id", iRoom.getId());
                    urlBuilder.addParam("show_type", str9);
                    if (!TextUtils.equals("personal_profile", str8) && !TextUtils.equals("live_barrage", str8)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    urlBuilder.addParam("report_type", C1956707ek.LIZIZ(str8, str9, z));
                    urlBuilder.addParam("request_page", C1956707ek.LIZ(str8, str9));
                    ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
                    if (filter instanceof C274770Aj2) {
                        AbstractC1816306xC abstractC1816306xC = (AbstractC1816306xC) filter;
                        if (abstractC1816306xC.LIZ.containsKey("enter_from_merge")) {
                            urlBuilder.addParam("enter_from_merge", abstractC1816306xC.LIZ.get("enter_from_merge"));
                        }
                        if (abstractC1816306xC.LIZ.containsKey("enter_method")) {
                            urlBuilder.addParam("enter_method", abstractC1816306xC.LIZ.get("enter_method"));
                        }
                        if (abstractC1816306xC.LIZ.containsKey("action_type")) {
                            urlBuilder.addParam("action_type", abstractC1816306xC.LIZ.get("action_type"));
                        }
                    }
                    ILiveLogFilter filter2 = C2359291HGy.LIZLLL().getFilter(Room.class);
                    if (filter2 instanceof C921690Zz2) {
                        AbstractC1816306xC abstractC1816306xC2 = (AbstractC1816306xC) filter2;
                        if (abstractC1816306xC2.LIZ.containsKey("anchor_id")) {
                            urlBuilder.addParam("anchor_id", abstractC1816306xC2.LIZ.get("anchor_id"));
                        }
                        if (abstractC1816306xC2.LIZ.containsKey("log_pb")) {
                            urlBuilder.addParam("log_pb", abstractC1816306xC2.LIZ.get("log_pb"));
                        }
                        if (C1955807eb.LIZ.getValue().booleanValue()) {
                            String requestId = iRoom.getRequestId();
                            if (requestId != null) {
                                urlBuilder.addParam("request_id", requestId);
                            }
                        } else if (abstractC1816306xC2.LIZ.containsKey("request_id")) {
                            urlBuilder.addParam("request_id", abstractC1816306xC2.LIZ.get("request_id"));
                        }
                    }
                    boolean zIsVcdContentAuthorized = user.isVcdContentAuthorized();
                    String str10 = ProfileManager.VERSION;
                    if (!zIsVcdContentAuthorized) {
                        str2 = "0";
                    } else {
                        str2 = ProfileManager.VERSION;
                    }
                    urlBuilder.addParam("is_reported_user_authorized", str2);
                    if (iRoom.getRoomLayout() == 1) {
                        str3 = "media";
                    } else {
                        str3 = LiveAudienceAvatarConfig.DEFAULT;
                    }
                    urlBuilder.addParam("room_layout", str3);
                    int i = C1955407eX.LIZ[iRoom.getStreamType().ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            str4 = "video_live";
                        } else {
                            str4 = "third_party";
                        }
                    } else {
                        str4 = "voice_live";
                    }
                    urlBuilder.addParam("live_type", str4);
                    urlBuilder.addParam("report_type", "report_message");
                    if (!iRoom.hasCommerceGoods()) {
                        str5 = "0";
                    } else {
                        str5 = ProfileManager.VERSION;
                    }
                    urlBuilder.addParam("is_sale", str5);
                    urlBuilder.addParam("livesdk_profile_hide_confirm", "0");
                    if (!reportParams.LIZIZ.isAnonymous) {
                        str10 = "0";
                    }
                    urlBuilder.addParam("is_target_user_anonymous", str10);
                    ReportTracer.LIZIZ(ReportTracer.EventName.open_report_comment_page);
                    Intrinsics.checkNotNull(value2);
                    if (StringsKt__StringsJVMKt.startsWith$default(value2, "sslocal", false, 2, null)) {
                        IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(IBaseLiveActionHandler.class);
                        if (iBaseLiveActionHandler != null) {
                            ActivityUtil.LIZ.getClass();
                            iBaseLiveActionHandler.handle(ActivityUtil.LIZLLL(), urlBuilder.build());
                        }
                    } else {
                        IHostAction iHostAction = (IHostAction) ServiceManager.LJIIJ(IHostAction.class);
                        String strBuild = urlBuilder.build();
                        Bundle bundle = new Bundle();
                        ActivityUtil.LIZ.getClass();
                        iHostAction.openLiveBrowser(strBuild, bundle, ActivityUtil.LIZLLL());
                    }
                    ReportTracer.LJI();
                    return;
                }
                return;
            case 5:
                C1955507eY c1955507eY = reportParams.LJII;
                if (c1955507eY != null) {
                    User user2 = reportParams.LIZIZ;
                    IRoom iRoom2 = reportParams.LIZJ;
                    UrlBuilder urlBuilder2 = new UrlBuilder(C1955707ea.LIZ.getValue());
                    urlBuilder2.addParam("sec_reported_user_id", user2.getSecUid());
                    urlBuilder2.addParam("room_id", iRoom2.getId());
                    urlBuilder2.addParam("channel_id", c1955507eY.LIZ);
                    urlBuilder2.addParam("sec_channel_creator_user_id", c1955507eY.LIZJ);
                    ILiveLogFilter filter3 = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
                    if (filter3 instanceof C274770Aj2) {
                        AbstractC1816306xC abstractC1816306xC3 = (AbstractC1816306xC) filter3;
                        if (abstractC1816306xC3.LIZ.containsKey("enter_from_merge")) {
                            urlBuilder2.addParam("enter_from_merge", abstractC1816306xC3.LIZ.get("enter_from_merge"));
                        }
                        if (abstractC1816306xC3.LIZ.containsKey("enter_method")) {
                            urlBuilder2.addParam("enter_method", abstractC1816306xC3.LIZ.get("enter_method"));
                        }
                        if (abstractC1816306xC3.LIZ.containsKey("action_type")) {
                            urlBuilder2.addParam("action_type", abstractC1816306xC3.LIZ.get("action_type"));
                        }
                    }
                    ILiveLogFilter filter4 = C2359291HGy.LIZLLL().getFilter(Room.class);
                    if (filter4 instanceof C921690Zz2) {
                        AbstractC1816306xC abstractC1816306xC4 = (AbstractC1816306xC) filter4;
                        if (abstractC1816306xC4.LIZ.containsKey("anchor_id")) {
                            urlBuilder2.addParam("anchor_id", abstractC1816306xC4.LIZ.get("anchor_id"));
                        }
                        if (abstractC1816306xC4.LIZ.containsKey("log_pb")) {
                            urlBuilder2.addParam("log_pb", abstractC1816306xC4.LIZ.get("log_pb"));
                        }
                        if (C1955807eb.LIZ.getValue().booleanValue()) {
                            String requestId2 = iRoom2.getRequestId();
                            if (requestId2 != null) {
                                urlBuilder2.addParam("request_id", requestId2);
                            }
                        } else if (abstractC1816306xC4.LIZ.containsKey("request_id")) {
                            urlBuilder2.addParam("request_id", abstractC1816306xC4.LIZ.get("request_id"));
                        }
                    }
                    IHostAction iHostAction2 = (IHostAction) ServiceManager.LJIIJ(IHostAction.class);
                    String strBuild2 = urlBuilder2.build();
                    Bundle bundle2 = new Bundle();
                    ActivityUtil.LIZ.getClass();
                    iHostAction2.openLiveBrowser(strBuild2, bundle2, ActivityUtil.LIZLLL());
                    ReportTracer.LJI();
                    return;
                }
                return;
            case 6:
                C1956307eg.LIZ("不再支持Ppx");
                ReportTracer.LJFF("don't support ppx");
                return;
            case 7:
                C1956307eg.LIZ("不再支持西头");
                ReportTracer.LJFF("don't support XT");
                return;
            case 8:
                if (!reportParams.LJIIIIZZ) {
                    str6 = "user";
                }
                ReportTracer.LIZIZ(ReportTracer.EventName.open_report_hotsoon_page);
                ILiveShareService iLiveShareService = (ILiveShareService) ServiceManager.LJIIJ(ILiveShareService.class);
                C1873907Fm c1873907Fm = new C1873907Fm(null);
                C20675715oe c20675715oeBuildUponRoom = ShareParams.buildUponRoom(reportParams.LIZJ);
                c20675715oeBuildUponRoom.LIZJ(reportParams.LIZIZ.getIdStr());
                c1873907Fm.LIZLLL = c20675715oeBuildUponRoom.LIZ();
                ActivityUtil.LIZ.getClass();
                c1873907Fm.LIZIZ = ActivityUtil.LIZLLL();
                c1873907Fm.LJIIJ = str6;
                iLiveShareService.share(c1873907Fm.LIZ(), "LiveReportManager: HotsonOrVigo", LiveShareType.REPORT_DIALOG, null);
                ReportTracer.LJI();
                return;
            case 9:
                String idStr = reportParams.LIZIZ.getIdStr();
                Intrinsics.checkNotNullExpressionValue(idStr, "getIdStr(...)");
                if (!new SSettingKey<Boolean>() { // from class: X.07ed
                    {
                        Boolean bool = Boolean.TRUE;
                    }
                }.getValue().booleanValue()) {
                    if (reportParams.LJIIIIZZ) {
                        strValueOf = String.valueOf(reportParams.LIZJ.getId());
                    } else {
                        strValueOf = idStr;
                        str6 = "user";
                    }
                    if (TextUtils.equals("personal_profile", reportParams.LIZLLL)) {
                        str7 = "live_comment";
                    } else {
                        str7 = str6;
                    }
                } else {
                    strValueOf = idStr;
                }
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, reportParams.LIZJ.getRoomId(), 1);
                if (roomContextLIZLLL != null && (interfaceC1702406epIn1 = roomContextLIZLLL.in1()) != null && (value = interfaceC1702406epIn1.getValue()) != null && (c312290C5wLJJIII = value.LJJIII()) != null && c312290C5wLJJIII.LIZ == 10) {
                    ReportTracer.LIZIZ(ReportTracer.EventName.set_room_mute);
                    ((IMiddlewareRoomService) ServiceManager.LJIIJ(IRoomService.class)).setOnNeedMuteAudioFullPage(true);
                }
                C20675715oe c20675715oeBuildUponParams = ShareParams.buildUponParams(strValueOf, idStr);
                c20675715oeBuildUponParams.LIZIZ = reportParams.LIZJ.getId();
                ReportTracer.LIZIZ(ReportTracer.EventName.open_report_user_page);
                ILiveShareService iLiveShareService2 = (ILiveShareService) ServiceManager.LJIIJ(ILiveShareService.class);
                C1873907Fm c1873907Fm2 = new C1873907Fm(null);
                c1873907Fm2.LIZLLL = c20675715oeBuildUponParams.LIZ();
                ActivityUtil.LIZ.getClass();
                c1873907Fm2.LIZIZ = ActivityUtil.LIZLLL();
                c1873907Fm2.LJIIJ = str7;
                iLiveShareService2.share(c1873907Fm2.LIZ(), "LiveReportManager: User", LiveShareType.REPORT_DIALOG, null);
                ReportTracer.LJI();
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final void LIZ(C1955107eU c1955107eU, C1954907eS c1954907eS) {
        boolean z;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        if (!TextUtils.equals("personal_profile", c1955107eU.LIZLLL) && !TextUtils.equals("live_barrage", c1955107eU.LIZLLL)) {
            z = false;
        } else {
            z = true;
        }
        c1954907eS.setReportType(C1956707ek.LIZIZ(c1955107eU.LIZLLL, c1955107eU.LJFF, z));
        c1954907eS.setRequestPage(C1956707ek.LIZ(c1955107eU.LIZLLL, c1955107eU.LJFF));
        c1954907eS.LJIIIZ = c1955107eU.LIZJ.getId();
        ReportTracer.EventName eventName = ReportTracer.EventName.report_anchor_report_type;
        String str = c1954907eS.LJI;
        Intrinsics.checkNotNullExpressionValue(str, "getReportType(...)");
        ReportTracer.LIZLLL(eventName, str);
        ReportTracer.EventName eventName2 = ReportTracer.EventName.report_anchor_request_page;
        String str2 = c1954907eS.LJIIIIZZ;
        Intrinsics.checkNotNullExpressionValue(str2, "getRequestPage(...)");
        ReportTracer.LIZLLL(eventName2, str2);
        RxBus.LIZJ().LIZ(new C1954907eS("", 0L, ""));
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, c1955107eU.LIZJ.getRoomId(), 1);
        if (roomContextLIZLLL != null && (interfaceC1702306eoIsAnchor = roomContextLIZLLL.isAnchor()) != null && interfaceC1702306eoIsAnchor.getValue().booleanValue()) {
            LIZLLL(c1955107eU.LIZJ, c1954907eS, c1955107eU.LIZIZ);
        } else {
            LJ(c1955107eU.LIZJ, c1954907eS, c1955107eU.LIZIZ);
        }
    }

    public static UrlBuilder LIZIZ(IRoom iRoom, C1954907eS c1954907eS) {
        String str;
        String str2;
        Map<String, String> map;
        String str3;
        C0B36 liveOntologyRecord;
        String enterFromMerge;
        C0C3F videoTalkService;
        ReportTracer.LIZIZ(ReportTracer.EventName.generate_report_anchor_url_builder);
        UrlBuilder urlBuilder = new UrlBuilder(C1956907em.LIZ.getValue());
        urlBuilder.addParam("sec_target_anchor_id", c1954907eS.LIZ);
        urlBuilder.addParam("room_id", c1954907eS.LIZIZ);
        urlBuilder.addParam("user_id", c1954907eS.LIZJ);
        urlBuilder.addParam("is_full_page", 0);
        urlBuilder.addParam("target_audience_id", c1954907eS.LJFF);
        urlBuilder.addParam("sec_target_audience_id", c1954907eS.LJ);
        urlBuilder.addParam("show_type", c1954907eS.LJI);
        String str4 = c1954907eS.LJI;
        if (TextUtils.isEmpty(str4)) {
            if (TextUtils.equals(c1954907eS.LIZ, c1954907eS.LIZJ)) {
                str4 = "report_anchor";
            } else {
                str4 = "report_user";
            }
        }
        urlBuilder.addParam("report_type", str4);
        urlBuilder.addParam("request_page", c1954907eS.LJIIIIZZ);
        boolean z = c1954907eS.LJII;
        String str5 = ProfileManager.VERSION;
        if (!z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        urlBuilder.addParam("is_reported_user_authorized", str);
        Integer value = new SSettingKey<Integer>() { // from class: X.07eZ
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        urlBuilder.addParam("anchor_ab_type", value.intValue());
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        if (filter != null) {
            urlBuilder.addParam("enter_from_merge", filter.getMap().get("enter_from_merge"));
            urlBuilder.addParam("enter_method", filter.getMap().get("enter_method"));
            urlBuilder.addParam("action_type", filter.getMap().get("action_type"));
            if (filter.getMap().get("video_id") != null) {
                urlBuilder.addParam("video_id", filter.getMap().get("video_id"));
            }
        }
        ILiveLogFilter filter2 = C2359291HGy.LIZLLL().getFilter(Room.class);
        if (filter != null) {
            if (C1955807eb.LIZ.getValue().booleanValue()) {
                String requestId = iRoom.getRequestId();
                if (requestId != null) {
                    urlBuilder.addParam("request_id", requestId);
                }
            } else {
                urlBuilder.addParam("request_id", filter2.getMap().get("request_id"));
            }
            urlBuilder.addParam("log_pb", filter2.getMap().get("log_pb"));
            urlBuilder.addParam("anchor_id", filter2.getMap().get("anchor_id"));
        }
        if (iRoom.isMediaRoom()) {
            str2 = "media";
        } else {
            str2 = LiveAudienceAvatarConfig.DEFAULT;
        }
        urlBuilder.addParam("room_layout", str2);
        if (!iRoom.hasCommerceGoods()) {
            str5 = "0";
        }
        urlBuilder.addParam("is_sale", str5);
        urlBuilder.addParam("livesdk_profile_hide_confirm", "0");
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && iInteractService.getCurrentScene() == 12) {
            urlBuilder.addParam("function_type", "party");
        }
        IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService2 != null && (videoTalkService = iInteractService2.getVideoTalkService()) != null && videoTalkService.LJIILLIIL()) {
            urlBuilder.addParam("play_type", "video_friend");
        }
        LinkCrossRoomLog linkCrossRoomLogD0 = ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getMultiDataHolderExternal().d0();
        urlBuilder.addParam("pk_id", linkCrossRoomLogD0.LJ);
        urlBuilder.addParam("connection_type", linkCrossRoomLogD0.LIZLLL);
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null && (liveOntologyRecord = liveService.getLiveOntologyRecord()) != null && (enterFromMerge = liveOntologyRecord.getEnterFromMerge()) != null && enterFromMerge.length() != 0) {
            urlBuilder.addParam("drawer_page", enterFromMerge);
        }
        ILiveLogFilter filter3 = C2359291HGy.LIZLLL().getFilter(LiveAdLog.class);
        if (filter3 != null && (map = filter3.getMap()) != null && (str3 = map.get("is_other_channel")) != null && str3.length() != 0) {
            urlBuilder.addParam("is_other_channel", str3);
        }
        Map<String, String> map2 = c1954907eS.LJIIJ;
        if (map2 != null) {
            for (Map.Entry<String, String> entry : map2.entrySet()) {
                urlBuilder.addParam(entry.getKey(), entry.getValue());
            }
        }
        return urlBuilder;
    }

    public static void LIZLLL(IRoom iRoom, C1954907eS c1954907eS, User user) {
        String str;
        String str2;
        ReportTracer.LIZIZ(ReportTracer.EventName.report_anchor_for_anchor);
        if (!Intrinsics.areEqual("anchor_profile", c1954907eS.LIZLLL) && C1954907eS.LIZ(c1954907eS.LIZLLL)) {
            if (TextUtils.isEmpty(C1956907em.LIZ.getValue())) {
                C1956307eg.LIZ("live_anchor_report_url is null");
                ReportTracer.LJFF("live_anchor_report_url is null");
                return;
            }
            UrlBuilder urlBuilderLIZIZ = LIZIZ(iRoom, c1954907eS);
            urlBuilderLIZIZ.addParam("web_bg_color", "%2300000000");
            urlBuilderLIZIZ.addParam("report_scene", c1954907eS.LIZLLL);
            ReportTracer.EventName eventName = ReportTracer.EventName.report_anchor_report_scene;
            String str3 = c1954907eS.LIZLLL;
            Intrinsics.checkNotNullExpressionValue(str3, "getReportScene(...)");
            ReportTracer.LIZLLL(eventName, str3);
            int i = C1955407eX.LIZ[iRoom.getStreamType().ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        str = "video_live";
                    } else {
                        str = "game_live";
                    }
                } else {
                    str = "third_party";
                }
            } else {
                str = "voice_live";
            }
            urlBuilderLIZIZ.addParam("live_type", str);
            if (user != null && user.isAnonymous) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            urlBuilderLIZIZ.addParam("is_target_user_anonymous", str2);
            String strBuild = urlBuilderLIZIZ.build();
            Intrinsics.checkNotNull(strBuild);
            LJFF(strBuild);
            return;
        }
        C1956307eg.LIZ("reportScene is anchor_profile, or reportScene can't report anchor");
        ReportTracer.LJFF("reportScene is anchor_profile, or reportScene can't report anchor");
    }

    public final void LJ(IRoom iRoom, C1954907eS c1954907eS, User user) {
        LiveRoomState value;
        String str;
        String str2;
        int iIntValue;
        Long first;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtFm1;
        String str3;
        RoomContext roomContextLIZLLL;
        InterfaceC1162304Zu interfaceC1162304Zu;
        InterfaceC1162204Zt<LiveRoomState> interfaceC1162204ZtHl1;
        ReportTracer.LIZIZ(ReportTracer.EventName.report_anchor_for_audience);
        if (TextUtils.isEmpty(C1956907em.LIZ.getValue())) {
            C1956307eg.LIZ("live_anchor_report_url is null");
            ReportTracer.LJFF("live_anchor_report_url is null");
            return;
        }
        C04YG c04yg = RoomContext.R9;
        String second = null;
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, iRoom.getId(), 1);
        if (roomContextLIZLLL2 != null && (interfaceC1162204ZtHl1 = roomContextLIZLLL2.hl1()) != null) {
            value = interfaceC1162204ZtHl1.getValue();
        } else {
            value = null;
        }
        if (value != LiveRoomState.LIVE_STARTED) {
            C1956307eg.LIZ("room state isn't LIVE_STARTED");
            ReportTracer.LJFF("room state isn't LIVE_STARTED");
            return;
        }
        if (C04LX.LIZ.getValue().booleanValue() && (roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, iRoom.getId(), 1)) != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) roomContextLIZLLL.S7.LIZ(roomContextLIZLLL, MiddlewareRoomContext.z8[270])) != null) {
            interfaceC1162304Zu.setValue(Boolean.TRUE);
        }
        UrlBuilder urlBuilderLIZIZ = LIZIZ(iRoom, c1954907eS);
        urlBuilderLIZIZ.addParam("current_room_id", c1954907eS.LJIIIZ);
        if (TextUtils.isEmpty(c1954907eS.LIZLLL)) {
            if (iRoom.hasCommerceGoods()) {
                str3 = "ecommerce";
            } else if (((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getPkServiceExternal().LJFF() == 1) {
                str3 = "pk";
            } else {
                str3 = "";
            }
            c1954907eS.LIZLLL = str3;
        }
        urlBuilderLIZIZ.addParam("report_scene", c1954907eS.LIZLLL);
        ReportTracer.EventName eventName = ReportTracer.EventName.report_anchor_report_scene;
        String str4 = c1954907eS.LIZLLL;
        Intrinsics.checkNotNullExpressionValue(str4, "getReportScene(...)");
        ReportTracer.LIZLLL(eventName, str4);
        int i = C1955407eX.LIZ[iRoom.getStreamType().ordinal()];
        if (i != 1) {
            if (i != 2) {
                str = "video_live";
            } else {
                str = "third_party";
            }
        } else {
            str = "voice_live";
        }
        urlBuilderLIZIZ.addParam("live_type", str);
        if (user != null && user.isAnonymous) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        urlBuilderLIZIZ.addParam("is_target_user_anonymous", str2);
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        if (filter instanceof C274770Aj2) {
            C274770Aj2 c274770Aj2 = (C274770Aj2) filter;
            String commonParams = c274770Aj2.getCommonParams("is_auto_enter");
            if (commonParams != null) {
                urlBuilderLIZIZ.addParam("is_auto_enter", commonParams);
            }
            String commonParams2 = c274770Aj2.getCommonParams("guide_area_type");
            if (commonParams2 != null) {
                urlBuilderLIZIZ.addParam("guide_area_type", commonParams2);
            }
        }
        String strBuild = urlBuilderLIZIZ.build();
        if (roomContextLIZLLL2 != null && (interfaceC1162204ZtFm1 = roomContextLIZLLL2.Fm1()) != null) {
            iIntValue = interfaceC1162204ZtFm1.getValue().intValue();
        } else {
            iIntValue = 1;
        }
        if ((iRoom.isMergeVSRoom() && FoldScreenUtils.LJFF() && LiveSettingKeys.LIVE_VS_FOLD_FIX_CONFIG.getValue().getEnable()) || !OrientationUtils.LJ(iIntValue)) {
            Intrinsics.checkNotNull(strBuild);
            LJFF(strBuild);
            return;
        }
        long j = c1954907eS.LJIIIZ;
        Intrinsics.checkNotNull(strBuild);
        if (this.LIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("save roomId and reportUrl when switch to portrait: old roomID: ");
            Pair<Long, String> pair = this.LIZ;
            if (pair != null) {
                first = pair.getFirst();
            } else {
                first = null;
            }
            sb.append(first);
            sb.append(", old url: ");
            Pair<Long, String> pair2 = this.LIZ;
            if (pair2 != null) {
                second = pair2.getSecond();
            }
            sb.append(second);
            C1956307eg.LIZ(StringBuilderCache.release(sb));
        }
        this.LIZ = TuplesKt.to(Long.valueOf(j), strBuild);
        ReportTracer.LIZLLL(ReportTracer.EventName.report_anchor_url, strBuild);
        LiveTraceLogger liveTraceLoggerInst = LiveTraceLogger.inst();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ReportAnchorEvent cause to hide interaction; id");
        sb2.append(iRoom.getId());
        String strRelease = StringBuilderCache.release(sb2);
        liveTraceLoggerInst.getClass();
        AbstractC212611182c.LIZ("ttlive_room_exit", strRelease);
        ALogger.i("ReportServiceTrack", "switch to portrait");
        ReportTracer.LIZIZ(ReportTracer.EventName.switch_to_portrait);
        RxBus.LIZJ().LIZ(new C1139804Rd(1, "report"));
    }
}
