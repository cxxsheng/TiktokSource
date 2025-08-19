package com.bytedance.android.live.room.report;

import X.C04YG;
import X.C076L;
import X.C07RW;
import X.C0B36;
import X.C1186404dn;
import X.C1954907eS;
import X.C1955007eT;
import X.C1955107eU;
import X.C1955207eV;
import X.C1955307eW;
import X.C1956307eg;
import X.C1956707ek;
import X.C1956907em;
import X.C2359291HGy;
import X.C274780Aj3;
import X.InterfaceC1485280oe3;
import X.InterfaceC1702306eo;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.room.api.IReportService;
import com.bytedance.android.live.room.api.report.ReportObject;
import com.bytedance.android.live.room.api.userinfo.event.ReportConstant$BusinessSource;
import com.bytedance.android.live.room.report.ReportTracer;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveService;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class ReportService implements IReportService {
    public final String TAG = "ReportService";
    public final Lazy reportManager$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(44));

    private final LiveReportManager getReportManager() {
        return (LiveReportManager) this.reportManager$delegate.getValue();
    }

    @Override // com.bytedance.android.live.room.api.report.IMiddlewareReportService
    public ReportObject getReportType(C07RW params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C1955107eU c1955107eULIZ = C1955307eW.LIZ(params);
        if (c1955107eULIZ != null) {
            return C1955007eT.LIZ(c1955107eULIZ);
        }
        return null;
    }

    private final Uri.Builder appendExtraParam(Uri.Builder builder) {
        Map<String, ? extends String> value = C1186404dn.LIZ.getValue();
        if (value != null) {
            for (Map.Entry<String, ? extends String> entry : value.entrySet()) {
                builder.appendQueryParameter(entry.getKey(), entry.getValue());
            }
        }
        return builder;
    }

    @Override // com.bytedance.android.live.room.api.IReportService, com.bytedance.android.live.room.api.report.IMiddlewareReportService
    public void report(C07RW reportParamsWrapper) {
        C1955107eU c1955107eULIZ;
        Intrinsics.checkNotNullParameter(reportParamsWrapper, "reportParamsWrapper");
        ReportTracer.LJII(reportParamsWrapper.LIZ, reportParamsWrapper.LIZIZ, reportParamsWrapper.LIZJ);
        if (!C1955207eV.LIZJ(reportParamsWrapper.LIZ, reportParamsWrapper.LIZIZ, reportParamsWrapper.LIZJ) || (c1955107eULIZ = C1955307eW.LIZ(reportParamsWrapper)) == null) {
            return;
        }
        getReportManager().LIZJ(c1955107eULIZ);
    }

    @Override // com.bytedance.android.live.room.api.IReportService, com.bytedance.android.live.room.api.report.IMiddlewareReportService
    public String getRequestPage(String str, String str2) {
        return C1956707ek.LIZ(str, str2);
    }

    @Override // com.bytedance.android.live.room.api.IReportService, com.bytedance.android.live.room.api.report.IMiddlewareReportService
    public String getReportType(String str, String str2, boolean z) {
        return C1956707ek.LIZIZ(str, str2, z);
    }

    private final Uri.Builder appendQueryParameterIfNoNull(Uri.Builder builder, String str, String str2) {
        if (str2 != null && str2.length() != 0) {
            builder.appendQueryParameter(str, str2);
        }
        return builder;
    }

    @Override // com.bytedance.android.live.room.api.IReportService
    public void reportWithReportAnchorEvent(ReportConstant$BusinessSource businessSource, C1954907eS c1954907eS, Room room) {
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        String secUid;
        IBaseUser owner;
        String ownerUserIdString;
        Long lValueOf;
        String secUid2;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        IUser currentUser;
        String idString;
        InterfaceC1485280oe3 interfaceC1485280oe3User2;
        IUser currentUser2;
        Intrinsics.checkNotNullParameter(businessSource, "businessSource");
        Map<String, String> map = ReportTracer.LIZ;
        if (map != null) {
            ((LinkedHashMap) map).clear();
        }
        ReportTracer.LIZ = null;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ReportTracer.LIZ = linkedHashMap;
        String businessType = businessSource.getBusinessType();
        Intrinsics.checkNotNullExpressionValue(businessType, "getBusinessType(...)");
        linkedHashMap.put("business_source", businessType);
        Map<String, String> map2 = ReportTracer.LIZ;
        if (map2 != null) {
            IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
            if (iUserService != null && (interfaceC1485280oe3User2 = iUserService.user()) != null && (currentUser2 = interfaceC1485280oe3User2.getCurrentUser()) != null) {
                idString = currentUser2.getIdString();
            } else {
                idString = null;
            }
            map2.put("current_user_id", String.valueOf(idString));
        }
        Map<String, String> map3 = ReportTracer.LIZ;
        if (map3 != null) {
            IUserService iUserService2 = (IUserService) ServiceManager.getService(IUserService.class);
            if (iUserService2 != null && (interfaceC1485280oe3User = iUserService2.user()) != null && (currentUser = interfaceC1485280oe3User.getCurrentUser()) != null) {
                secUid2 = currentUser.getSecUid();
            } else {
                secUid2 = null;
            }
            map3.put("sec_current_user_id", String.valueOf(secUid2));
        }
        Map<String, String> map4 = ReportTracer.LIZ;
        if (map4 != null) {
            if (room != null) {
                lValueOf = Long.valueOf(room.getId());
            } else {
                lValueOf = null;
            }
            map4.put("room_id", String.valueOf(lValueOf));
        }
        Map<String, String> map5 = ReportTracer.LIZ;
        if (map5 != null) {
            if (room != null) {
                ownerUserIdString = room.getOwnerUserIdString();
            } else {
                ownerUserIdString = null;
            }
            map5.put("anchor_id", String.valueOf(ownerUserIdString));
        }
        Map<String, String> map6 = ReportTracer.LIZ;
        if (map6 != null) {
            if (room != null && (owner = room.getOwner()) != null) {
                secUid = owner.getSecUid();
            } else {
                secUid = null;
            }
            map6.put("sec_anchor_id", String.valueOf(secUid));
        }
        if (c1954907eS != null) {
            Map<String, String> map7 = ReportTracer.LIZ;
            if (map7 != null) {
                String str = c1954907eS.LIZ;
                if (str == null) {
                    str = "";
                }
                map7.put("sec_anchor_id", str);
            }
            Map<String, String> map8 = ReportTracer.LIZ;
            if (map8 != null) {
                map8.put("room_id", String.valueOf(c1954907eS.LIZIZ));
            }
            Map<String, String> map9 = ReportTracer.LIZ;
            if (map9 != null) {
                String str2 = c1954907eS.LIZJ;
                if (str2 == null) {
                    str2 = "";
                }
                map9.put("sec_user_id", str2);
            }
        }
        Map<String, String> map10 = ReportTracer.LIZ;
        if (map10 != null) {
            ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
            ILiveLogFilter filter2 = C2359291HGy.LIZLLL().getFilter(Room.class);
            if (filter != null) {
                filter.filter(map10);
            }
            if (filter2 != null) {
                filter2.filter(map10);
            }
        }
        ReportTracer.LIZIZ(ReportTracer.EventName.call_start);
        ReportTracer.LIZJ(ReportTracer.EventName.call_function, ReportTracer.CallFunction.reportWithReportAnchorEvent);
        ReportTracer.LIZIZ(ReportTracer.EventName.params_check);
        if (C1955207eV.LJFF() && C1955207eV.LJ()) {
            if (c1954907eS == null) {
                C1956307eg.LIZ("reportAnchorEvent is null");
                ReportTracer.LJFF("reportAnchorEvent is null");
                return;
            }
            if (!C1955207eV.LIZLLL(c1954907eS.LIZ) && c1954907eS.LIZIZ != 0 && !C1955207eV.LIZLLL(c1954907eS.LIZJ)) {
                if (!C1955207eV.LIZIZ(room) || room == null || c1954907eS == null) {
                    return;
                }
                LiveReportManager reportManager = getReportManager();
                reportManager.getClass();
                ReportTracer.LIZIZ(ReportTracer.EventName.direct_report_anchor);
                RxBus.LIZJ().LIZ(new C1954907eS("", 0L, ""));
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, room.getRoomId(), 1);
                if (roomContextLIZLLL != null && (interfaceC1702306eoIsAnchor = roomContextLIZLLL.isAnchor()) != null && interfaceC1702306eoIsAnchor.getValue().booleanValue()) {
                    LiveReportManager.LIZLLL(room, c1954907eS, null);
                    return;
                } else {
                    reportManager.LJ(room, c1954907eS, null);
                    return;
                }
            }
            C1956307eg.LIZ("reportAnchorEvent's secAnchorId or secUserId is empty, or roomId is 0L");
            ReportTracer.LJFF("reportAnchorEvent's secAnchorId or secUserId is empty, or roomId is 0L");
        }
    }

    @Override // com.bytedance.android.live.room.api.IReportService, com.bytedance.android.live.room.api.report.IMiddlewareReportService
    public void reportWithUserProfileEvent(ReportConstant$BusinessSource businessSource, IBaseUser iBaseUser, IRoom iRoom, UserProfileEvent userProfileEvent) {
        User user;
        Intrinsics.checkNotNullParameter(businessSource, "businessSource");
        if ((iBaseUser instanceof User) && (user = (User) iBaseUser) != null && (iRoom instanceof Room) && iRoom != null) {
            reportWithUserProfileEvent(businessSource, user, iRoom, userProfileEvent);
        }
    }

    @Override // com.bytedance.android.live.room.api.IReportService
    @Deprecated(message = "不要用这个方法！！！！，这是方法是为了兼容资料卡的旧逻辑")
    public void reportWithUserProfileEvent(ReportConstant$BusinessSource businessSource, User user, IRoom iRoom, UserProfileEvent userProfileEvent) {
        String str;
        String str2;
        C076L c076l;
        Intrinsics.checkNotNullParameter(businessSource, "businessSource");
        ReportTracer.LJII(businessSource, user, iRoom);
        ReportTracer.LIZJ(ReportTracer.EventName.call_function, ReportTracer.CallFunction.reportWithUserProfileEvent);
        ReportTracer.LIZIZ(ReportTracer.EventName.params_check);
        if (C1955207eV.LJFF() && C1955207eV.LJ() && C1955207eV.LIZ(user) && C1955207eV.LIZIZ(iRoom)) {
            if (userProfileEvent == null) {
                C1956307eg.LIZ("userProfileEvent is null");
                ReportTracer.LJFF("userProfileEvent is null");
                return;
            }
            ReportTracer.LIZIZ(ReportTracer.EventName.generate_report_params);
            String str3 = null;
            if (userProfileEvent != null) {
                str3 = userProfileEvent.mSource;
                str = userProfileEvent.mReportSource;
                str2 = userProfileEvent.mReportTypeForLog;
                c076l = userProfileEvent.mCommentReportModel;
            } else {
                str = null;
                str2 = null;
                c076l = null;
            }
            ReportTracer.LIZ(str3, str, str2, c076l);
            if (user != null && iRoom != null && userProfileEvent != null) {
                String str4 = userProfileEvent.mSource;
                String str5 = "";
                if (str4 == null) {
                    str4 = "";
                }
                String str6 = userProfileEvent.mReportSource;
                if (str6 == null) {
                    str6 = "";
                }
                String str7 = userProfileEvent.mReportTypeForLog;
                if (str7 != null) {
                    str5 = str7;
                }
                getReportManager().LIZJ(new C1955107eU(businessSource, user, iRoom, str4, str6, str5, userProfileEvent.mCommentReportModel, userProfileEvent.mChannelLinkReportModel, Intrinsics.areEqual(user.getIdString(), iRoom.getOwnerUserIdString())));
            }
        }
    }

    @Override // com.bytedance.android.live.room.api.IReportService
    public void screenShotReport(ReportConstant$BusinessSource businessSource, Context context, User user, Room room, DialogInterface.OnDismissListener onDismissListener) {
        String secUid;
        String str;
        String enterFromMerge;
        Map<String, String> map;
        C0B36 liveOntologyRecord;
        Map<String, String> map2;
        Intrinsics.checkNotNullParameter(businessSource, "businessSource");
        ReportTracer.LJII(businessSource, user, room);
        ReportTracer.LIZJ(ReportTracer.EventName.call_function, ReportTracer.CallFunction.screenShotReport);
        String str2 = null;
        if (user != null && (secUid = user.getSecUid()) != null && secUid.length() != 0) {
            ReportTracer.LIZIZ(ReportTracer.EventName.generate_screen_shot_report_url);
            String value = C1956907em.LIZ.getValue();
            if (value == null) {
                return;
            }
            Uri.Builder builderAppendQueryParameter = Uri.parse(value).buildUpon().appendQueryParameter("request_page", "live_screenshot").appendQueryParameter("sec_target_anchor_id", user.getSecUid()).appendQueryParameter("type", "popup").appendQueryParameter("gravity", "bottom");
            Intrinsics.checkNotNullExpressionValue(builderAppendQueryParameter, "appendQueryParameter(...)");
            ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
            if (filter != null && (map2 = filter.getMap()) != null) {
                str = map2.get("enter_from_merge");
            } else {
                str = null;
            }
            appendQueryParameterIfNoNull(builderAppendQueryParameter, "enter_from_merge", str);
            ILiveService liveService = TTLiveService.getLiveService();
            if (liveService != null && (liveOntologyRecord = liveService.getLiveOntologyRecord()) != null) {
                enterFromMerge = liveOntologyRecord.getEnterFromMerge();
            } else {
                enterFromMerge = null;
            }
            appendQueryParameterIfNoNull(builderAppendQueryParameter, "drawer_page", enterFromMerge);
            ILiveLogFilter filter2 = C2359291HGy.LIZLLL().getFilter(LiveAdLog.class);
            if (filter2 != null && (map = filter2.getMap()) != null) {
                str2 = map.get("is_other_channel");
            }
            appendQueryParameterIfNoNull(builderAppendQueryParameter, "is_other_channel", str2);
            Uri uriBuild = builderAppendQueryParameter.build();
            if (!Intrinsics.areEqual("webcast_webview", uriBuild.getHost())) {
                Uri.Builder builderAppendQueryParameter2 = Uri.parse("sslocal://webcast_webview").buildUpon().appendQueryParameter("url", uriBuild.toString()).appendQueryParameter("type", "popup").appendQueryParameter("gravity", "bottom");
                Intrinsics.checkNotNullExpressionValue(builderAppendQueryParameter2, "appendQueryParameter(...)");
                appendExtraParam(builderAppendQueryParameter2);
                uriBuild = builderAppendQueryParameter2.build();
            }
            ReportTracer.LIZIZ(ReportTracer.EventName.open_screen_shot_report_page);
            if (onDismissListener != null) {
                IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(ILiveActionHandler.class);
                if (iBaseLiveActionHandler != null) {
                    iBaseLiveActionHandler.handleWithCallback(context, uriBuild, onDismissListener);
                }
            } else {
                IBaseLiveActionHandler iBaseLiveActionHandler2 = (IBaseLiveActionHandler) ServiceManager.getService(ILiveActionHandler.class);
                if (iBaseLiveActionHandler2 != null) {
                    iBaseLiveActionHandler2.handle(context, uriBuild);
                }
            }
            ReportTracer.LJI();
            return;
        }
        C1956307eg.LIZ("anchor secUid is empty");
        ReportTracer.LJFF("anchor secUid is empty");
    }

    @Override // com.bytedance.android.live.room.api.IReportService
    public void report(ReportConstant$BusinessSource businessSource, User user, Room room, String str, String str2, String str3, C076L c076l) {
        String str4 = str2;
        String str5 = str;
        Intrinsics.checkNotNullParameter(businessSource, "businessSource");
        ReportTracer.LJII(businessSource, user, room);
        ReportTracer.LIZJ(ReportTracer.EventName.call_function, ReportTracer.CallFunction.report);
        if (!C1955207eV.LIZJ(businessSource, user, room)) {
            return;
        }
        ReportTracer.LIZIZ(ReportTracer.EventName.generate_report_params);
        ReportTracer.LIZ(str5, str4, str3, c076l);
        if (user != null && room != null) {
            String str6 = "";
            if (str5 == null) {
                str5 = "";
            }
            if (str4 == null) {
                str4 = "";
            }
            if (str3 != null) {
                str6 = str3;
            }
            getReportManager().LIZJ(new C1955107eU(businessSource, user, room, str5, str4, str6, c076l, null, Intrinsics.areEqual(user.getIdString(), room.getOwnerUserIdString())));
        }
    }
}
