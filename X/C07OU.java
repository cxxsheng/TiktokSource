package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.interactivity.api.anchorsetting.CommentSettingDialog;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.pay.ITicketData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07OU, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07OU extends C18495076c {
    public static final /* synthetic */ int o = 0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C07OU(final boolean z, final boolean z2, final DataCenter dataCenter, final InterfaceC1950507dk ability, final boolean z3, final long j, final String ticketName) {
        PaidLiveData paidLiveData;
        ITicketData ticketSession;
        String title;
        PaidLiveData paidLiveData2;
        ITicketData ticketSession2;
        String string;
        InterfaceC1162204Zt<Room> room;
        Object obj;
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(ticketName, "ticketName");
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a380);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        Room value = null;
        super(strLJJIII, null, false, 14);
        this.n = new View.OnClickListener() { // from class: X.05dv
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1442005dv.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1442005dv viewOnClickListenerC1442005dv, View view) {
                String liveTypeForLog;
                String functionTypeForLog;
                viewOnClickListenerC1442005dv.getClass();
                FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(view.getContext());
                if (fragmentActivityLIZIZ != null) {
                    boolean z4 = z;
                    boolean z5 = z2;
                    DataCenter dataCenter2 = dataCenter;
                    InterfaceC1950507dk interfaceC1950507dk = ability;
                    boolean z6 = z3;
                    long j2 = j;
                    String str = ticketName;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                    String str2 = "";
                    if (iInteractService == null || (liveTypeForLog = iInteractService.getLiveTypeForLog()) == null) {
                        liveTypeForLog = "";
                    }
                    linkedHashMap.put("live_type", liveTypeForLog);
                    IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
                    if (iInteractService2 != null && (functionTypeForLog = iInteractService2.getFunctionTypeForLog()) != null) {
                        str2 = functionTypeForLog;
                    }
                    linkedHashMap.put("function_type", str2);
                    CommentSettingDialog.Companion.getClass();
                    C1441405dp.LIZ(fragmentActivityLIZIZ, z4, z5, dataCenter2, interfaceC1950507dk, z6, j2, str, linkedHashMap);
                }
                ability.dismissDialog();
                this.LIZ();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + viewOnClickListenerC1442005dv.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.set.LiveRoomCommentControlSettingItem$1", "com_bytedance_android_livesdk_chatroom_ui_setting_LiveRoomCommentControlSettingItem$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
        String str = ProfileManager.VERSION;
        if (z) {
            if (C07OV.LIZ.getValue().booleanValue()) {
                ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                HashMap map = new HashMap();
                map.put("enter_from_merge", "direct_shoot");
                map.put("anchor_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
                if (!z3) {
                    obj = "0";
                } else {
                    obj = ProfileManager.VERSION;
                }
                map.put("is_paidlive", obj);
                map.put("ticket_id", String.valueOf(j));
                map.put("ticket_name", ticketName);
                iLiveLoggerLIZLLL.sendLog("livesdk_anchor_interact_right_show", map, new Object[0]);
            }
            Pair[] pairArr = new Pair[3];
            pairArr[0] = TuplesKt.to("is_paidlive", z3 ? str : "0");
            pairArr[1] = TuplesKt.to("ticket_id", String.valueOf(j));
            pairArr[2] = TuplesKt.to("ticket_name", ticketName);
            Map<? extends String, ? extends String> map2 = MapsKt__MapsKt.mapOf(pairArr);
            Intrinsics.checkNotNullParameter(map2, "map");
            this.f.putAll(map2);
            return;
        }
        if (!C07Y3.LIZ()) {
            return;
        }
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
            value = room.getValue();
        }
        ILiveLogger iLiveLoggerLIZLLL2 = C2359291HGy.LIZLLL();
        HashMap map3 = new HashMap();
        map3.put("enter_from_merge", "direct_shoot");
        map3.put("is_paidlive", (value == null || !value.isPaidRoom()) ? "0" : str);
        String str2 = "";
        map3.put("ticket_id", (value == null || (paidLiveData2 = value.paidLiveData) == null || (ticketSession2 = paidLiveData2.getTicketSession()) == null || (string = Long.valueOf(ticketSession2.getTicketId()).toString()) == null) ? "" : string);
        if (value != null && (paidLiveData = value.paidLiveData) != null && (ticketSession = paidLiveData.getTicketSession()) != null && (title = ticketSession.getTitle()) != null) {
            str2 = title;
        }
        map3.put("ticket_name", str2);
        iLiveLoggerLIZLLL2.sendLog("livesdk_anchor_interact_right_show", map3, Room.class, C274780Aj3.class);
    }
}
