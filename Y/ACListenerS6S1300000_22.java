package Y;

import X.AbstractC922680a0d;
import X.C01B2;
import X.C0BDB;
import X.C0XNL;
import X.C274780Aj3;
import X.C620150ODy;
import X.C923160a1P;
import X.C926430a6g;
import X.C926440a6h;
import X.C937470aOU;
import X.C947320aeN;
import X.InterfaceC1477705jg;
import X.InterfaceC926470a6k;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.bytedance.android.livesdk.chatroom.end.LiveEndTitleWidget;
import com.bytedance.android.livesdk.chatroom.model.EndingPageAnchorInfo;
import com.bytedance.android.livesdk.chatroom.model.LiveEndInfo;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.announcement.IMiddlewareAnnouncementService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commerce_challenge_impl.delegate.CommerceFlyBoxDelegate;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.CommerceChallengeTask;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS90S1300000_22;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public class ACListenerS6S1300000_22 implements View.OnClickListener {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
            case 3:
                onClick$3(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS6S1300000_22 aCListenerS6S1300000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS6S1300000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS6S1300000_22.class.getName());
            LIZ$0(aCListenerS6S1300000_22, view);
        }
    }

    public static final void onClick$1(ACListenerS6S1300000_22 aCListenerS6S1300000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS6S1300000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS6S1300000_22.class.getName());
            LIZ$1(aCListenerS6S1300000_22, view);
        }
    }

    public static void LIZ$1(ACListenerS6S1300000_22 aCListenerS6S1300000_22, View view) {
        TimonTransmit.android_view_View_removeCallbacks(view, (Runnable) ((CommerceFlyBoxDelegate) aCListenerS6S1300000_22.l1).LJ.getValue());
        ((CommerceFlyBoxDelegate) aCListenerS6S1300000_22.l1).LIZLLL = false;
        SmartRouter.buildRoute(view.getContext(), aCListenerS6S1300000_22.s0).open();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("task_id", ((CommerceChallengeTask) aCListenerS6S1300000_22.l2).getId());
        eventMapBuilderNewBuilder.appendParam("tag_id", ((Challenge) aCListenerS6S1300000_22.l3).getCid());
        eventMapBuilderNewBuilder.appendParam("task_name", ((CommerceChallengeTask) aCListenerS6S1300000_22.l2).getName());
        eventMapBuilderNewBuilder.appendParam("page_type", "tag_detail");
        eventMapBuilderNewBuilder.appendParam("enter_from", ((CommerceFlyBoxDelegate) aCListenerS6S1300000_22.l1).LJII);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_xiaofeihe_button", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commerce_challenge_impl.delegate.CommerceFlyBoxDelegate", "com.ss.android.ugc.aweme.commerce_challenge_impl.delegate.CommerceFlyBoxDelegate$bindFlyBox$2", "com_ss_android_ugc_aweme_commerce_challenge_impl_delegate_CommerceFlyBoxDelegate$bindFlyBox$2__onClick$___twin___", "(Landroid/view/View;)V", "0");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS6S1300000_22.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com15.del.CommerceFlyBoxDelegate$bindFlyBox$2", "com_ss_android_ugc_aweme_commerce_challenge_impl_delegate_CommerceFlyBoxDelegate$bindFlyBox$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onClick$2(ACListenerS6S1300000_22 aCListenerS6S1300000_22, View view) {
        InterfaceC926470a6k interfaceC926470a6kLIZ;
        C926440a6h c926440a6h = (C926440a6h) aCListenerS6S1300000_22.l1;
        View view2 = (View) aCListenerS6S1300000_22.l2;
        InterfaceC1477705jg interfaceC1477705jg = (InterfaceC1477705jg) aCListenerS6S1300000_22.l3;
        String str = aCListenerS6S1300000_22.s0;
        c926440a6h.getClass();
        C0BDB c0bdb = C0BDB.LIZIZ;
        InterfaceC926470a6k interfaceC926470a6kLIZ2 = c0bdb.LIZ(view2);
        if (interfaceC926470a6kLIZ2 != null && !interfaceC926470a6kLIZ2.Tc().isInDialog() && C01B2.LIZ()) {
            interfaceC1477705jg.onClick(view, (Aweme) c926440a6h.a, str);
            return;
        }
        Context context = view.getContext();
        Room room = c926440a6h.h;
        if (room == null || (interfaceC926470a6kLIZ = c0bdb.LIZ(c926440a6h.itemView)) == null) {
            return;
        }
        if (interfaceC926470a6kLIZ.Tc().isInDialog()) {
            interfaceC926470a6kLIZ.YT(room);
            return;
        }
        LiveOuterService.LLLLLLIL().LJJLIL();
        C937470aOU c937470aOU = C620150ODy.LIZ;
        Bundle bundle = new Bundle();
        bundle.putString("challenge_page", "live");
        if (interfaceC926470a6kLIZ.PD() != null) {
            bundle.putString("tag_id", interfaceC926470a6kLIZ.PD().getCid());
        }
        C923160a1P c923160a1P = new C923160a1P(context, room);
        AbstractC922680a0d abstractC922680a0d = c923160a1P.LIZIZ;
        abstractC922680a0d.LJ = "live_challenge";
        abstractC922680a0d.LJFF = "live_cell";
        abstractC922680a0d.LJII = bundle;
        c937470aOU.LIZJ(c923160a1P);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onClick$3(ACListenerS6S1300000_22 aCListenerS6S1300000_22, View view) {
        InterfaceC926470a6k interfaceC926470a6kLIZ;
        C926430a6g c926430a6g = (C926430a6g) aCListenerS6S1300000_22.l1;
        View view2 = (View) aCListenerS6S1300000_22.l2;
        InterfaceC1477705jg interfaceC1477705jg = (InterfaceC1477705jg) aCListenerS6S1300000_22.l3;
        String str = aCListenerS6S1300000_22.s0;
        c926430a6g.getClass();
        C0BDB c0bdb = C0BDB.LIZIZ;
        InterfaceC926470a6k interfaceC926470a6kLIZ2 = c0bdb.LIZ(view2);
        c926430a6g.u = true;
        if (interfaceC926470a6kLIZ2 != null && !interfaceC926470a6kLIZ2.Tc().isInDialog() && C01B2.LIZ()) {
            interfaceC1477705jg.onClick(view, (Aweme) c926430a6g.a, str);
            return;
        }
        Context context = view.getContext();
        Room room = c926430a6g.i;
        if (room == null || (interfaceC926470a6kLIZ = c0bdb.LIZ(c926430a6g.itemView)) == null) {
            return;
        }
        if (interfaceC926470a6kLIZ.Tc().isInDialog()) {
            interfaceC926470a6kLIZ.YT(room);
            return;
        }
        LiveOuterService.LLLLLLIL().LJJLIL();
        C937470aOU c937470aOU = C620150ODy.LIZ;
        Bundle bundle = new Bundle();
        bundle.putString("challenge_page", "live");
        if (interfaceC926470a6kLIZ.PD() != null) {
            bundle.putString("tag_id", interfaceC926470a6kLIZ.PD().getCid());
        }
        C923160a1P c923160a1P = new C923160a1P(context, room);
        AbstractC922680a0d abstractC922680a0d = c923160a1P.LIZIZ;
        abstractC922680a0d.LJ = "live_challenge";
        abstractC922680a0d.LJFF = "live_cell";
        abstractC922680a0d.LJII = bundle;
        c937470aOU.LIZJ(c923160a1P);
    }

    public static void LIZ$0(ACListenerS6S1300000_22 aCListenerS6S1300000_22, View view) {
        String simpleName;
        EndingPageAnchorInfo anchorInfo;
        Room room;
        String second;
        String str;
        String nickName;
        Pair<Integer, String> livePushOpenType;
        LiveEndTitleWidget liveEndTitleWidget = (LiveEndTitleWidget) aCListenerS6S1300000_22.l1;
        Room room2 = (Room) aCListenerS6S1300000_22.l2;
        LiveEndInfo liveEndInfo = liveEndTitleWidget.V;
        if (liveEndInfo != null && (anchorInfo = liveEndInfo.getAnchorInfo()) != null && (room = anchorInfo.getRoom()) != null) {
            Map<String, String> mapUh = liveEndTitleWidget.uh(room);
            IMiddlewareHostBusiness iMiddlewareHostBusiness = (IMiddlewareHostBusiness) ServiceManager.getService(IMiddlewareHostBusiness.class);
            String str2 = "";
            if (iMiddlewareHostBusiness == null || (livePushOpenType = iMiddlewareHostBusiness.getLivePushOpenType()) == null || (second = livePushOpenType.getSecond()) == null) {
                second = "";
            }
            mapUh.put("push_open_type", second);
            if (liveEndTitleWidget.s) {
                str = "booking";
            } else {
                str = "cancel";
            }
            mapUh.put("booking_status", str);
            IUser iUserAuthor = room2.author();
            if (iUserAuthor != null && (nickName = iUserAuthor.getNickName()) != null) {
                str2 = nickName;
            }
            mapUh.put("event_author_name", str2);
            String anchorId = room2.getAnchorId();
            Intrinsics.checkNotNullExpressionValue(anchorId, "getAnchorId(...)");
            mapUh.put("event_author_id", anchorId);
            MiddlewareLiveLogger.inst().sendLog("livesdk_live_announce_card_click", mapUh, Room.class, C274780Aj3.class);
        }
        LiveEndTitleWidget liveEndTitleWidget2 = (LiveEndTitleWidget) aCListenerS6S1300000_22.l1;
        C947320aeN c947320aeN = (C947320aeN) aCListenerS6S1300000_22.l3;
        String str3 = aCListenerS6S1300000_22.s0;
        Room room3 = (Room) aCListenerS6S1300000_22.l2;
        liveEndTitleWidget2.getClass();
        if (c947320aeN != null) {
            ((IMiddlewareAnnouncementService) ServiceManager.LJIIJ(IMiddlewareAnnouncementService.class)).subscribeAnnouncementOpt(c947320aeN.LIZ(), str3, "live_end", !liveEndTitleWidget2.s, "10042", new ALambdaS90S1300000_22(liveEndTitleWidget2, room3, c947320aeN, str3, 0));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS6S1300000_22.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.end.LiveEndTitleWidget$showNewAnnouncementSubscribe$1$1", "com_bytedance_android_livesdk_chatroom_end_LiveEndTitleWidget$showNewAnnouncementSubscribe$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS6S1300000_22(Object obj, Object obj2, Object obj3, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.l2 = obj2;
        this.l3 = obj3;
        this.s0 = str;
    }
}
