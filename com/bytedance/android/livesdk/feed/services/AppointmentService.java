package com.bytedance.android.livesdk.feed.services;

import X.C04YA;
import X.C072Y;
import X.C0B3N;
import X.C1606010rmm;
import X.C1EMA;
import X.C1EMX;
import X.C1IE6;
import X.C940710aTi;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.live.base.model.Appointment;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.reserve.IAppointmentService;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.ArgumentsBuilder;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public class AppointmentService implements IAppointmentService {
    public static final C940710aTi Companion = new Object() { // from class: X.0aTi
    };

    @Override // com.bytedance.android.livesdk.chatroom.reserve.IAppointmentService
    public C04YA createAppointmentListFragment() {
        return new C1EMX();
    }

    @Override // com.bytedance.android.livesdk.chatroom.reserve.IAppointmentService
    public void logAppointmentPageShow(FeedItem feedItem, String str) {
        HashMap map = new HashMap();
        map.put("enter_method", str);
        if (feedItem != null) {
            map.put("log_pb", feedItem.logPb);
        }
        C0B3N.LIZLLL("livesdk_live_program_page_show", map);
    }

    private final void logClickLive(FeedItem feedItem, String str, Long l) {
        String string;
        HashMap map = new HashMap();
        map.put("enter_method", str);
        if (feedItem != null) {
            map.put("log_pb", feedItem.logPb);
        }
        if (l != null) {
            string = l.toString();
        } else {
            string = null;
        }
        map.put("program_id", string);
        C0B3N.LIZLLL("livesdk_live_program_play", map);
    }

    private final void logOpenVideo(FeedItem feedItem, String str, Long l) {
        String string;
        HashMap map = new HashMap();
        map.put("enter_method", str);
        if (l != null) {
            string = l.toString();
        } else {
            string = null;
        }
        map.put("program_id", string);
        if (feedItem != null) {
            map.put("log_pb", feedItem.logPb);
        }
        C0B3N.LIZLLL("livesdk_live_program_history_play", map);
    }

    @Override // com.bytedance.android.livesdk.chatroom.reserve.IAppointmentService
    public void logAppointmentShow(FeedItem feedItem, String str, String str2, Long l) {
        HashMap map = new HashMap();
        map.put("enter_method", str);
        map.put("program_type", str2);
        map.put("program_id", String.valueOf(l));
        if (feedItem != null) {
            map.put("log_pb", feedItem.logPb);
        }
        C0B3N.LIZLLL("livesdk_live_program_list_show", map);
    }

    @Override // com.bytedance.android.livesdk.chatroom.reserve.IAppointmentService
    public void logClickReserve(String str, FeedItem feedItem, String str2, Long l, String str3) {
        String string;
        HashMap map = new HashMap();
        map.put("enter_method", str2);
        map.put("click_type", str);
        if (l != null) {
            string = l.toString();
        } else {
            string = null;
        }
        map.put("program_id", string);
        if (feedItem != null) {
            map.put("log_pb", feedItem.logPb);
        }
        if (str3 != null) {
            map.put("jump_type", str3);
        }
        C0B3N.LIZLLL("livesdk_live_program_reserve", map);
    }

    @Override // com.bytedance.android.livesdk.chatroom.reserve.IAppointmentService
    public void openVideo(Map<Long, ? extends Appointment.LiveFragments> extracts, Context context, FeedItem feedItem, String str, Appointment appointment) {
        List<Long> list;
        String string;
        List<Long> list2;
        String string2;
        Intrinsics.checkNotNullParameter(extracts, "extracts");
        Appointment.LiveFragments liveFragments = extracts.get(1L);
        Long lValueOf = null;
        String str2 = "";
        if (liveFragments != null && (list2 = liveFragments.extractItemIds) != null) {
            Object[] objArr = new Object[3];
            objArr[0] = list2.get(0);
            objArr[1] = CollectionsKt___CollectionsKt.joinToString$default(list2, null, null, null, 0, null, AFLambdaS356S0000000_4.get$arr$(85), 31, null);
            if (appointment != null && (string2 = Long.valueOf(appointment.appointmentId).toString()) != null) {
                str2 = string2;
            }
            objArr[2] = str2;
            String str3 = String.format("snssdk1128://aweme/detail_list/%d?refer=program_list_page&gids=%s&label=program_list_page&program_id=%s&content_type=live_replay", Arrays.copyOf(objArr, 3));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(ILiveActionHandler.class);
            if (iBaseLiveActionHandler != null) {
                iBaseLiveActionHandler.handle(context, str3);
            }
            if (appointment != null) {
                lValueOf = Long.valueOf(appointment.appointmentId);
            }
            logOpenVideo(feedItem, str, lValueOf);
            return;
        }
        Appointment.LiveFragments liveFragments2 = extracts.get(3L);
        if (liveFragments2 != null && (list = liveFragments2.extractItemIds) != null) {
            Object[] objArr2 = new Object[3];
            objArr2[0] = list.get(0);
            objArr2[1] = CollectionsKt___CollectionsKt.joinToString$default(list, null, null, null, 0, null, AFLambdaS356S0000000_4.get$arr$(86), 31, null);
            if (appointment != null && (string = Long.valueOf(appointment.appointmentId).toString()) != null) {
                str2 = string;
            }
            objArr2[2] = str2;
            String str4 = String.format("snssdk1128://aweme/detail_list/%d?refer=program_list_page&gids=%s&label=program_list_page&program_id=%s&content_type=live_replay", Arrays.copyOf(objArr2, 3));
            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
            ((IBaseLiveActionHandler) ServiceManager.LJIIJ(ILiveActionHandler.class)).handle(context, str4);
            if (appointment != null) {
                lValueOf = Long.valueOf(appointment.appointmentId);
            }
            logOpenVideo(feedItem, str, lValueOf);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.reserve.IAppointmentService
    public void openLive(Long l, String str, Integer num, FeedItem feedItem, Appointment appointment, Context context, String str2) {
        Long lValueOf;
        String string;
        String strRequestId;
        String str3;
        String anchorIdStr;
        String str4;
        String str5;
        String string2;
        long jLongValue = 0;
        Long lValueOf2 = null;
        if (num != null && num.intValue() == 2) {
            Room room = new Room();
            if (l != null) {
                jLongValue = l.longValue();
            }
            room.setId(jLongValue);
            if (l == null || (string = l.toString()) == null) {
                string = "";
            }
            room.setIdStr(string);
            if (feedItem != null) {
                strRequestId = feedItem.requestId();
            } else {
                strRequestId = null;
            }
            room.setRequestId(strRequestId);
            if (feedItem != null) {
                str3 = feedItem.logPb;
            } else {
                str3 = null;
            }
            room.setLog_pb(str3);
            if (appointment == null || (anchorIdStr = appointment.getAnchorIdStr()) == null) {
                anchorIdStr = "0";
            }
            room.setOwnerUserIdString(anchorIdStr);
            Bundle bundle = new Bundle();
            if (feedItem != null) {
                str4 = feedItem.logPb;
            } else {
                str4 = null;
            }
            bundle.putString("log_pb", str4);
            if (feedItem != null) {
                str5 = feedItem.resId;
            } else {
                str5 = null;
            }
            bundle.putString("request_id", str5);
            bundle.putString("enter_from_merge", "drawer_chosen");
            bundle.putString("enter_method", "live_program_list");
            if (appointment != null) {
                string2 = Long.valueOf(appointment.appointmentId).toString();
            } else {
                string2 = null;
            }
            bundle.putString("program_id", string2);
            Bundle bundleLIZJ = C072Y.LIZJ(room, "", bundle);
            if (C1606010rmm.LIZIZ != null && C1606010rmm.LIZIZ.action() != null) {
                bundleLIZJ.putAll(ArgumentsBuilder.LIZJ(room));
                if (bundleLIZJ.get("live.intent.extra.USER_ID") == null) {
                    bundleLIZJ.putString("live.intent.extra.USER_ID", room.getOwnerUserIdString());
                }
                bundleLIZJ.putString("live.intent.extra.FEED_URL", str);
                bundleLIZJ.putBoolean("live.intent.extra.FROM_NEW_STYLE", true);
                bundleLIZJ.putString("enter_from_user_id", room.getOwnerUserIdString());
                bundleLIZJ.putString("extra_live_new_room_back_source", "jump_source_square_drawer");
                C0B3N.LIZIZ(context, bundle);
                C1606010rmm.LIZIZ.action().startLive(context, room.getId(), bundleLIZJ);
                if (appointment != null) {
                    lValueOf2 = Long.valueOf(appointment.appointmentId);
                }
                logClickLive(feedItem, str2, lValueOf2);
                RxBus.LIZJ().LIZ(new C1EMA(0));
                return;
            }
            return;
        }
        ILiveActionHandler iLiveActionHandlerActionHandler = ((IRoomService) ServiceManager.LJIIJ(IRoomService.class)).actionHandler();
        C1IE6 c1ie6 = new C1IE6();
        if (l != null) {
            jLongValue = l.longValue();
        }
        c1ie6.LIZ = jLongValue;
        if (appointment != null) {
            lValueOf = Long.valueOf(appointment.appointmentId);
        } else {
            lValueOf = null;
        }
        c1ie6.LLIIIZ = lValueOf;
        c1ie6.LJI = str2;
        c1ie6.LJIIIIZZ = "live_program_list";
        iLiveActionHandlerActionHandler.openRoom(context, c1ie6);
        if (num != null && num.intValue() == 1) {
            RxBus.LIZJ().LIZ(40);
        }
        if (appointment != null) {
            lValueOf2 = Long.valueOf(appointment.appointmentId);
        }
        logClickLive(feedItem, str2, lValueOf2);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x007b  */
    @Override // com.bytedance.android.livesdk.chatroom.reserve.IAppointmentService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void reserve(final java.lang.Boolean r21, final android.content.Context r22, final java.lang.Integer r23, final android.widget.TextView r24, final com.bytedance.android.live.base.model.feed.FeedItem r25, final com.bytedance.android.live.base.model.Appointment r26, final java.lang.String r27, final io.reactivex.disposables.CompositeDisposable r28) {
        /*
            Method dump skipped, instructions count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.feed.services.AppointmentService.reserve(java.lang.Boolean, android.content.Context, java.lang.Integer, android.widget.TextView, com.bytedance.android.live.base.model.feed.FeedItem, com.bytedance.android.live.base.model.Appointment, java.lang.String, io.reactivex.disposables.CompositeDisposable):void");
    }
}
