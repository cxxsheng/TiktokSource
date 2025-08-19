package Y;

import X.C0WYE;
import X.C0WYH;
import X.C0XAI;
import X.C0XNL;
import X.C1972707hK;
import X.C830640WbT;
import X.C832190Wdy;
import X.C848310X9m;
import X.C882420Ycn;
import X.InterfaceC830620WbR;
import X.InterfaceC832170Wdw;
import android.app.Activity;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuController;
import com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuStruct;
import com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuActionBubble;
import com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuListItemViewHolderLight;
import com.ss.android.ugc.aweme.feed.danmaku.utils.CommercializeTrack;
import com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public class ACListenerS13S0400000_20 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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
            case 4:
                onClick$4(this, view);
                break;
            case 5:
                onClick$5(this, view);
                break;
            case 6:
                onClick$6(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS13S0400000_20 aCListenerS13S0400000_20, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS13S0400000_20, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS13S0400000_20.class.getName());
            LIZ$0(aCListenerS13S0400000_20, view);
        }
    }

    public static final void onClick$1(ACListenerS13S0400000_20 aCListenerS13S0400000_20, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS13S0400000_20, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS13S0400000_20.class.getName());
            LIZ$1(aCListenerS13S0400000_20, view);
        }
    }

    public static final void onClick$2(ACListenerS13S0400000_20 aCListenerS13S0400000_20, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS13S0400000_20, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS13S0400000_20.class.getName());
            LIZ$2(aCListenerS13S0400000_20, view);
        }
    }

    public static final void onClick$3(ACListenerS13S0400000_20 aCListenerS13S0400000_20, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS13S0400000_20, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS13S0400000_20.class.getName());
            LIZ$3(aCListenerS13S0400000_20, view);
        }
    }

    public static final void onClick$4(ACListenerS13S0400000_20 aCListenerS13S0400000_20, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS13S0400000_20, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS13S0400000_20.class.getName());
            LIZ$4(aCListenerS13S0400000_20, view);
        }
    }

    public static final void onClick$5(ACListenerS13S0400000_20 aCListenerS13S0400000_20, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS13S0400000_20, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS13S0400000_20.class.getName());
            LIZ$5(aCListenerS13S0400000_20, view);
        }
    }

    public static final void onClick$6(ACListenerS13S0400000_20 aCListenerS13S0400000_20, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS13S0400000_20, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS13S0400000_20.class.getName());
            LIZ$6(aCListenerS13S0400000_20, view);
        }
    }

    public static void LIZ$1(ACListenerS13S0400000_20 aCListenerS13S0400000_20, View view) {
        DanmakuListItemViewHolderLight danmakuListItemViewHolderLight = (DanmakuListItemViewHolderLight) aCListenerS13S0400000_20.l0;
        FragmentActivity fragmentActivity = (FragmentActivity) aCListenerS13S0400000_20.l1;
        DanmakuStruct danmakuStruct = (DanmakuStruct) aCListenerS13S0400000_20.l2;
        DuxPopover duxPopover = (DuxPopover) aCListenerS13S0400000_20.l3;
        String simpleName = null;
        if (AccountProxyService.userService().isLogin()) {
            danmakuListItemViewHolderLight.m2().f.postValue(danmakuStruct);
            if (duxPopover.isShowing()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
            }
        } else {
            String str = danmakuListItemViewHolderLight.m2().j;
            if (str == null) {
                str = "";
            }
            AccountProxyService.showLogin(fragmentActivity, str, "click", null);
            danmakuListItemViewHolderLight.m2().h.postValue(Unit.INSTANCE);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS13S0400000_20.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.ui.DanmakuListItemViewHolderLight$onFullBind$1$2$1$1$1", "com_ss_android_ugc_aweme_feed_danmaku_ui_DanmakuListItemViewHolderLight$onFullBind$1$2$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS13S0400000_20 aCListenerS13S0400000_20, View view) {
        DanmakuListItemViewHolderLight danmakuListItemViewHolderLight = (DanmakuListItemViewHolderLight) aCListenerS13S0400000_20.l0;
        FragmentActivity fragmentActivity = (FragmentActivity) aCListenerS13S0400000_20.l1;
        DanmakuStruct danmakuStruct = (DanmakuStruct) aCListenerS13S0400000_20.l2;
        DuxPopover duxPopover = (DuxPopover) aCListenerS13S0400000_20.l3;
        String simpleName = null;
        if (AccountProxyService.userService().isLogin()) {
            danmakuListItemViewHolderLight.m2().g.postValue(danmakuStruct);
            if (duxPopover.isShowing()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
            }
        } else {
            String str = danmakuListItemViewHolderLight.m2().j;
            if (str == null) {
                str = "";
            }
            AccountProxyService.showLogin(fragmentActivity, str, "click", null);
            danmakuListItemViewHolderLight.m2().h.postValue(Unit.INSTANCE);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS13S0400000_20.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.ui.DanmakuListItemViewHolderLight$onFullBind$1$2$1$2$1", "com_ss_android_ugc_aweme_feed_danmaku_ui_DanmakuListItemViewHolderLight$onFullBind$1$2$1$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS13S0400000_20 aCListenerS13S0400000_20, View view) {
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS13S0400000_20.l0)) {
            C0WYH c0wyh = (C0WYH) aCListenerS13S0400000_20.l1;
            if (AccountProxyService.userService().isLogin()) {
                DuxPopover duxPopover = ((C0WYH) aCListenerS13S0400000_20.l1).j;
                if (duxPopover != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
                }
                ((C0WYH) aCListenerS13S0400000_20.l1).m2().f.postValue((DanmakuStruct) aCListenerS13S0400000_20.l3);
            } else {
                Activity activity = (Activity) aCListenerS13S0400000_20.l2;
                String str = c0wyh.m2().j;
                if (str == null) {
                    str = "";
                }
                AccountProxyService.showLogin(activity, str, "click", null);
                c0wyh.m2().h.postValue(Unit.INSTANCE);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS13S0400000_20.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.ui.DanmakuListItemViewHolderDark$buildActionLayout$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_feed_danmaku_ui_DanmakuListItemViewHolderDark$buildActionLayout$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS13S0400000_20 aCListenerS13S0400000_20, View view) {
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS13S0400000_20.l0)) {
            C0WYH c0wyh = (C0WYH) aCListenerS13S0400000_20.l1;
            if (AccountProxyService.userService().isLogin()) {
                DuxPopover duxPopover = ((C0WYH) aCListenerS13S0400000_20.l1).j;
                if (duxPopover != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
                }
                ((C0WYH) aCListenerS13S0400000_20.l1).m2().g.postValue((DanmakuStruct) aCListenerS13S0400000_20.l3);
            } else {
                Activity activity = (Activity) aCListenerS13S0400000_20.l2;
                String str = c0wyh.m2().j;
                if (str == null) {
                    str = "";
                }
                AccountProxyService.showLogin(activity, str, "click", null);
                c0wyh.m2().h.postValue(Unit.INSTANCE);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS13S0400000_20.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.ui.DanmakuListItemViewHolderDark$buildActionLayout$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_feed_danmaku_ui_DanmakuListItemViewHolderDark$buildActionLayout$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS13S0400000_20 aCListenerS13S0400000_20, View view) {
        String eventType;
        Aweme aweme;
        String aid;
        String authorUid;
        String requestId;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS13S0400000_20.l0)) {
            ((DanmakuActionBubble) aCListenerS13S0400000_20.l1).LIZJ();
            DanmakuActionBubble danmakuActionBubble = (DanmakuActionBubble) aCListenerS13S0400000_20.l1;
            C0XAI c0xaiLIZIZ = danmakuActionBubble.LIZ.LIZIZ();
            if (c0xaiLIZIZ != null) {
                eventType = c0xaiLIZIZ.getEventType();
                aweme = c0xaiLIZIZ.getAweme();
            } else {
                eventType = null;
                aweme = null;
            }
            String strLIZLLL = danmakuActionBubble.LIZIZ.LIZLLL();
            String strLJFF = danmakuActionBubble.LIZIZ.LJFF();
            boolean z = danmakuActionBubble.LJ;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (eventType == null) {
                eventType = "";
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            eventMapBuilderNewBuilder.appendParam("group_id", aid);
            if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
                authorUid = "";
            }
            eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
            C882420Ycn c882420Ycn = C1972707hK.LIZ;
            if (aweme != null) {
                requestId = aweme.getRequestId();
            } else {
                requestId = null;
            }
            eventMapBuilderNewBuilder.appendParam("log_pb", c882420Ycn.LIZIZ(requestId));
            if (strLIZLLL == null) {
                strLIZLLL = "";
            }
            eventMapBuilderNewBuilder.appendParam("danmaku_id", strLIZLLL);
            if (strLJFF == null) {
                strLJFF = "";
            }
            eventMapBuilderNewBuilder.appendParam("danmaku_user_id", strLJFF);
            C848310X9m.LIZIZ(eventMapBuilderNewBuilder, z);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_reply_danmaku", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils", "com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils", "reportDanmakuReplyClick", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;Z)V", "0");
            if (((DanmakuActionBubble) aCListenerS13S0400000_20.l1).LIZ()) {
                ((IDanmakuController) aCListenerS13S0400000_20.l2).LIZJ(IDanmakuController.Command.REPLY, (InterfaceC830620WbR) aCListenerS13S0400000_20.l3);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS13S0400000_20.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.ui.DanmakuActionBubble$initReplyAction$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_feed_danmaku_ui_DanmakuActionBubble$initReplyAction$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS13S0400000_20 aCListenerS13S0400000_20, View view) {
        String eventType;
        Aweme aweme;
        String eventType2;
        Aweme aweme2;
        int i;
        FragmentActivity activity;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS13S0400000_20.l0)) {
            ((DanmakuActionBubble) aCListenerS13S0400000_20.l1).LIZJ();
            DanmakuActionBubble danmakuActionBubble = (DanmakuActionBubble) aCListenerS13S0400000_20.l1;
            C0XAI c0xaiLIZIZ = danmakuActionBubble.LIZ.LIZIZ();
            if (c0xaiLIZIZ != null) {
                eventType = c0xaiLIZIZ.getEventType();
                aweme = c0xaiLIZIZ.getAweme();
            } else {
                eventType = null;
                aweme = null;
            }
            TrackUtils.LJIIL(aweme, eventType, danmakuActionBubble.LIZIZ.LIZLLL(), danmakuActionBubble.LIZIZ.LJFF(), danmakuActionBubble.LJ);
            final DanmakuActionBubble danmakuActionBubble2 = (DanmakuActionBubble) aCListenerS13S0400000_20.l1;
            IDanmakuController iDanmakuController = (IDanmakuController) aCListenerS13S0400000_20.l2;
            final InterfaceC830620WbR interfaceC830620WbR = (InterfaceC830620WbR) aCListenerS13S0400000_20.l3;
            if (danmakuActionBubble2.LIZ()) {
                C0XAI c0xaiLIZIZ2 = iDanmakuController.LIZIZ();
                C0WYE c0wye = new C0WYE();
                if (c0xaiLIZIZ2 != null) {
                    eventType2 = c0xaiLIZIZ2.getEventType();
                } else {
                    eventType2 = null;
                }
                c0wye.LIZIZ = eventType2;
                c0wye.LIZJ = "bubble";
                c0wye.LJFF = interfaceC830620WbR.LIZIZ();
                if (c0xaiLIZIZ2 != null) {
                    aweme2 = c0xaiLIZIZ2.getAweme();
                } else {
                    aweme2 = null;
                }
                c0wye.LIZ = aweme2;
                c0wye.LIZLLL = interfaceC830620WbR.LIZLLL();
                c0wye.LJ = interfaceC830620WbR.LJFF();
                c0wye.LJI = interfaceC830620WbR.getText();
                if (IPadCommonServiceDelegate.INSTANCE.isPad()) {
                    i = 3;
                } else if (danmakuActionBubble2.LJ) {
                    i = 2;
                } else {
                    i = 1;
                }
                c0wye.LJII = Integer.valueOf(i);
                c0wye.LJIIIIZZ = danmakuActionBubble2.LIZLLL;
                c0wye.LJIIIZ = interfaceC830620WbR.isAd();
                CommercializeTrack.DanmakuPosition danmakuPosition = CommercializeTrack.DanmakuPosition.VIDEO;
                Intrinsics.checkNotNullParameter(danmakuPosition, "<set-?>");
                c0wye.LJIIJ = danmakuPosition;
                danmakuActionBubble2.LIZ.LIZJ(IDanmakuController.Command.REPORT_DIALOG_SHOW, interfaceC830620WbR);
                C830640WbT.LIZ(danmakuActionBubble2.LIZ, interfaceC830620WbR).LIZIZ(C832190Wdy.LIZ);
                if (c0xaiLIZIZ2 != null) {
                    activity = c0xaiLIZIZ2.getActivity();
                } else {
                    activity = null;
                }
                C832190Wdy.LIZ(activity, c0wye, new InterfaceC832170Wdw() { // from class: X.0WYG
                    @Override // X.InterfaceC832170Wdw
                    public final void LIZJ() {
                    }

                    @Override // X.InterfaceC832170Wdw
                    public final void LIZIZ() {
                        C830640WbT.LIZ(danmakuActionBubble2.LIZ, interfaceC830620WbR).LIZ(C832190Wdy.LIZ);
                        danmakuActionBubble2.LIZ.LIZJ(IDanmakuController.Command.REPORT_DIALOG_CLOSE, interfaceC830620WbR);
                    }

                    @Override // X.InterfaceC832170Wdw
                    public final void LIZ(boolean z) {
                        if (z) {
                            danmakuActionBubble2.LIZ.LIZJ(IDanmakuController.Command.REPORT, interfaceC830620WbR);
                        }
                    }
                });
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS13S0400000_20.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.ui.DanmakuActionBubble$initReportAction$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_feed_danmaku_ui_DanmakuActionBubble$initReportAction$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$0(Y.ACListenerS13S0400000_20 r12, android.view.View r13) {
        /*
            Method dump skipped, instructions count: 571
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS13S0400000_20.LIZ$0(Y.ACListenerS13S0400000_20, android.view.View):void");
    }

    public ACListenerS13S0400000_20(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
    }
}
