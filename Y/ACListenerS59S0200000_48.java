package Y;

import X.AbstractC2264811De0;
import X.C0LKR;
import X.C0XNL;
import X.C1141200fh5;
import X.C1511300pK1;
import X.C1DQS;
import X.C1DXK;
import X.C20639215il;
import X.C20848816bT;
import X.C2241141Cgv;
import X.C2241431ChO;
import X.C2241611Chg;
import X.C2260571DTg;
import X.C2264761Ddv;
import X.C2264881De7;
import X.C2264901De9;
import X.C2264931DeC;
import X.C2266641Dgx;
import X.C2343081Ggx;
import X.C2343091Ggy;
import X.C2343101Ggz;
import X.C857530Xdk;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.locallife.live.model.CardAtmosphere;
import com.bytedance.locallife.live.tracker.LiveLocalLifeCardTracker;
import com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel;
import com.bytedance.ott.sourceui.api.CastSourceUIManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.ui.TagLayout;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.NotificationManager;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.ImPushNotificationWidget;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationContent;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.ShareCompleteEvent;
import com.ss.android.ugc.aweme.im.service.service.IExternalConversationService;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.live.LivePlayActivity;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.util.PostTabHolderHelper;
import com.ss.android.ugc.aweme.projectscreen_impl.control.CastControlHelper;
import com.ss.android.ugc.aweme.projectscreen_impl.data.CastDataHelper;
import com.ss.android.ugc.aweme.projectscreen_impl.exp.CastSettingHelper;
import com.ss.android.ugc.aweme.projectscreen_impl.service.CastService;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.socialnotice.event.NewNoticePopupEventManager;
import com.ss.android.ugc.aweme.socialnotice.quick.presenter.NoticeUnreadBubblePresenter;
import com.ss.android.ugc.aweme.socialnotice.view.diyview.UnreadMsgBubbleView;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public class ACListenerS59S0200000_48 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final void onClick$1(ACListenerS59S0200000_48 aCListenerS59S0200000_48, View view) {
        TagLayout.LIZ((TagLayout) aCListenerS59S0200000_48.l0, (RelationDynamicLabel) aCListenerS59S0200000_48.l1);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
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
            case 7:
                onClick$7(this, view);
                break;
            case 8:
                onClick$8(this, view);
                break;
            case 9:
                onClick$9(this, view);
                break;
            case 10:
                onClick$10(this, view);
                break;
            case 11:
                onClick$11(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS59S0200000_48 aCListenerS59S0200000_48, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS59S0200000_48, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS59S0200000_48.class.getName());
            LIZ$0(aCListenerS59S0200000_48, view);
        }
    }

    public static final void onClick$2(ACListenerS59S0200000_48 aCListenerS59S0200000_48, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS59S0200000_48, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS59S0200000_48.class.getName());
            LIZ$1(aCListenerS59S0200000_48, view);
        }
    }

    public static final void onClick$3(ACListenerS59S0200000_48 aCListenerS59S0200000_48, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS59S0200000_48, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS59S0200000_48.class.getName());
            LIZ$2(aCListenerS59S0200000_48, view);
        }
    }

    public static final void onClick$4(ACListenerS59S0200000_48 aCListenerS59S0200000_48, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS59S0200000_48, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS59S0200000_48.class.getName());
            LIZ$3(aCListenerS59S0200000_48, view);
        }
    }

    public static final void onClick$6(ACListenerS59S0200000_48 aCListenerS59S0200000_48, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS59S0200000_48, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS59S0200000_48.class.getName());
            LIZ$4(aCListenerS59S0200000_48, view);
        }
    }

    public static final void onClick$7(ACListenerS59S0200000_48 aCListenerS59S0200000_48, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS59S0200000_48, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS59S0200000_48.class.getName());
            LIZ$5(aCListenerS59S0200000_48, view);
        }
    }

    public static final void onClick$8(ACListenerS59S0200000_48 aCListenerS59S0200000_48, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS59S0200000_48, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS59S0200000_48.class.getName());
            LIZ$6(aCListenerS59S0200000_48, view);
        }
    }

    public static final void onClick$11(ACListenerS59S0200000_48 aCListenerS59S0200000_48, View view) {
        final C2260571DTg c2260571DTg = (C2260571DTg) aCListenerS59S0200000_48.l0;
        IAVPublishService iAVPublishService = (IAVPublishService) aCListenerS59S0200000_48.l1;
        c2260571DTg.getClass();
        C1DQS c1dqsLJIIJ = IMusicExternalServiceKt.LIZ().LJIIJ();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "music_panel_volume");
        c1dqsLJIIJ.onEventV3("click_mic_privacy", eventMapBuilderNewBuilder.builder());
        iAVPublishService.requestMusicPanelAudioPermission(c2260571DTg.LJJIIJ, new IAVPublishService.PermissionCallback() { // from class: X.1DTy
            @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService.PermissionCallback
            public final void onResult(Boolean bool, List list, List list2) {
                C2260571DTg c2260571DTg2 = c2260571DTg;
                c2260571DTg2.getClass();
                if (bool.booleanValue()) {
                    c2260571DTg2.LJIIJJI();
                }
            }
        });
    }

    public static final void onClick$9(ACListenerS59S0200000_48 aCListenerS59S0200000_48, View view) {
        C1DXK c1dxk = (C1DXK) aCListenerS59S0200000_48.l0;
        Aweme aweme = (Aweme) aCListenerS59S0200000_48.l1;
        c1dxk.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            PostTabHolderHelper.LIZIZ(aweme, new AObjectS160S0300000_48(view, aweme, c1dxk, 1), new AObjectS160S0300000_48(view, aweme, c1dxk, 2));
        }
    }

    public static void LIZ$0(ACListenerS59S0200000_48 aCListenerS59S0200000_48, View view) {
        String simpleName;
        LiveLocalLifeCardTracker liveLocalLifeCardTrackerGl1;
        aCListenerS59S0200000_48.getClass();
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(((C2343081Ggx) aCListenerS59S0200000_48.l0).a);
        if (liveLocalLifeViewModelLIZ != null && (liveLocalLifeCardTrackerGl1 = liveLocalLifeViewModelLIZ.gl1()) != null) {
            CardAtmosphere cardAtmosphere = (CardAtmosphere) aCListenerS59S0200000_48.l1;
            Intrinsics.checkNotNullParameter(cardAtmosphere, "cardAtmosphere");
            liveLocalLifeCardTrackerGl1.LIZIZ("live_life_promotion_bar_click", cardAtmosphere);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS59S0200000_48.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.lo.l.car.LiveLocalLifeCard$bindAtmosphereAnimView$1$4", "com_bytedance_locallife_live_card_LiveLocalLifeCard$bindAtmosphereAnimView$1$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS59S0200000_48 aCListenerS59S0200000_48, View view) {
        String simpleName;
        C2343101Ggz c2343101GgzGl1;
        aCListenerS59S0200000_48.getClass();
        com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(((C2343091Ggy) aCListenerS59S0200000_48.l0).a);
        if (liveLocalLifeViewModelLIZ != null && (c2343101GgzGl1 = liveLocalLifeViewModelLIZ.gl1()) != null) {
            com.ss.android.ugc.aweme.live.model.CardAtmosphere cardAtmosphere = (com.ss.android.ugc.aweme.live.model.CardAtmosphere) aCListenerS59S0200000_48.l1;
            Intrinsics.checkNotNullParameter(cardAtmosphere, "cardAtmosphere");
            c2343101GgzGl1.LIZIZ("live_life_promotion_bar_click", cardAtmosphere);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS59S0200000_48.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.car.LiveLocalLifeCard$bindAtmosphereAnimView$1$4", "com_ss_android_ugc_aweme_live_card_LiveLocalLifeCard$bindAtmosphereAnimView$1$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static final void onClick$10(ACListenerS59S0200000_48 aCListenerS59S0200000_48, View view) {
        String uid;
        String conversationId;
        C2266641Dgx c2266641Dgx = (C2266641Dgx) aCListenerS59S0200000_48.l0;
        ShareCompleteEvent shareCompleteEvent = (ShareCompleteEvent) aCListenerS59S0200000_48.l1;
        c2266641Dgx.getClass();
        if (shareCompleteEvent.getToastClickCallback() != null) {
            shareCompleteEvent.getToastClickCallback().onClick();
        }
        IIMService iIMService = IMProxy.get();
        if (iIMService != null) {
            IExternalConversationService conversationService = iIMService.getConversationService();
            Activity activity = c2266641Dgx.LIZIZ.LJIIJJI;
            IMContact iMContact = shareCompleteEvent.contact;
            EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra();
            businessExtra.setNoEvent(Boolean.TRUE);
            ChatRoomEnterType chatRoomEnterType = ChatRoomEnterType.TypeFriend;
            int intValue = chatRoomEnterType.getIntValue();
            if (iMContact instanceof IMUser) {
                intValue = chatRoomEnterType.getIntValue();
                uid = ((IMUser) iMContact).getUid();
                conversationId = null;
            } else if (iMContact instanceof IMConversation) {
                intValue = ChatRoomEnterType.TypeGroup.getIntValue();
                conversationId = ((IMConversation) iMContact).getConversationId();
                uid = null;
            } else {
                uid = null;
                conversationId = null;
            }
            C0LKR c0lkr = new C0LKR(intValue);
            c0lkr.LIZIZ = uid;
            c0lkr.LIZLLL = conversationId;
            c0lkr.LJIIIIZZ = businessExtra;
            conversationService.LJIILL(activity, c0lkr.LIZ(), null);
        }
    }

    public static final void onClick$5(ACListenerS59S0200000_48 aCListenerS59S0200000_48, View view) {
        String uid;
        String conversationId;
        LivePlayActivity livePlayActivity = (LivePlayActivity) aCListenerS59S0200000_48.l0;
        ShareCompleteEvent shareCompleteEvent = (ShareCompleteEvent) aCListenerS59S0200000_48.l1;
        int i = LivePlayActivity.R;
        livePlayActivity.getClass();
        if (shareCompleteEvent.getToastClickCallback() != null) {
            shareCompleteEvent.getToastClickCallback().onClick();
        }
        IIMService iIMService = IMProxy.get();
        if (iIMService != null) {
            IExternalConversationService conversationService = iIMService.getConversationService();
            IMContact iMContact = shareCompleteEvent.contact;
            EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra();
            businessExtra.setNoEvent(Boolean.TRUE);
            ChatRoomEnterType chatRoomEnterType = ChatRoomEnterType.TypeFriend;
            int intValue = chatRoomEnterType.getIntValue();
            if (iMContact instanceof IMUser) {
                intValue = chatRoomEnterType.getIntValue();
                uid = ((IMUser) iMContact).getUid();
                conversationId = null;
            } else if (iMContact instanceof IMConversation) {
                intValue = ChatRoomEnterType.TypeGroup.getIntValue();
                conversationId = ((IMConversation) iMContact).getConversationId();
                uid = null;
            } else {
                uid = null;
                conversationId = null;
            }
            C0LKR c0lkr = new C0LKR(intValue);
            c0lkr.LIZIZ = uid;
            c0lkr.LIZLLL = conversationId;
            c0lkr.LJIIIIZZ = businessExtra;
            conversationService.LJIILL(livePlayActivity, c0lkr.LIZ(), null);
        }
    }

    public static void LIZ$1(ACListenerS59S0200000_48 aCListenerS59S0200000_48, View view) throws JSONException {
        String simpleName;
        if (!com.im.infra.utils.NoDoubleClickUtils.isDoubleClick((View) aCListenerS59S0200000_48.l0)) {
            boolean zIsHideMsgDetail = ((ImPushNotificationWidget) aCListenerS59S0200000_48.l1).isHideMsgDetail();
            C20639215il.LIZ(!NotificationManager.LIZ().LJJJIL());
            if (zIsHideMsgDetail) {
                NotificationContent notificationContent = ((ImPushNotificationWidget) aCListenerS59S0200000_48.l1).mCurrNotificationContent;
                if (notificationContent != null && Intrinsics.areEqual(notificationContent.isSameUserPush(), Boolean.TRUE)) {
                    ((ImPushNotificationWidget) aCListenerS59S0200000_48.l1).doAction(8);
                } else {
                    ((ImPushNotificationWidget) aCListenerS59S0200000_48.l1).doAction(0);
                }
            } else {
                NotificationContent notificationContent2 = ((ImPushNotificationWidget) aCListenerS59S0200000_48.l1).mCurrNotificationContent;
                Intrinsics.checkNotNull(notificationContent2);
                if (notificationContent2.isImMsgPush()) {
                    NotificationContent notificationContent3 = ((ImPushNotificationWidget) aCListenerS59S0200000_48.l1).mCurrNotificationContent;
                    Intrinsics.checkNotNull(notificationContent3);
                    if (Intrinsics.areEqual(notificationContent3.isSameUserPush(), Boolean.TRUE)) {
                        ((ImPushNotificationWidget) aCListenerS59S0200000_48.l1).doAction(8);
                    } else {
                        ((ImPushNotificationWidget) aCListenerS59S0200000_48.l1).doAction(0);
                    }
                } else {
                    ((ImPushNotificationWidget) aCListenerS59S0200000_48.l1).doAction(0);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS59S0200000_48.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.ImPushNotificationWidget$special$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_im_sdk_notification_legacy_ImPushNotificationWidget$special$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS59S0200000_48 aCListenerS59S0200000_48, View view) {
        String simpleName;
        aCListenerS59S0200000_48.getClass();
        NewNoticePopupEventManager.LIZ(NewNoticePopupEventManager.ActionType.CLICK);
        int iLJ = C2241431ChO.LJ((C2241141Cgv) aCListenerS59S0200000_48.l0);
        int iGl1 = ((NoticeUnreadBubblePresenter) aCListenerS59S0200000_48.l1).T().gl1();
        C2241611Chg c2241611Chg = (C2241611Chg) ((NoticeUnreadBubblePresenter) aCListenerS59S0200000_48.l1).f.getValue();
        if (c2241611Chg != null) {
            c2241611Chg.fl1(C2241431ChO.LIZ((C2241141Cgv) aCListenerS59S0200000_48.l0), iLJ, iGl1, false);
        }
        UnreadMsgBubbleView unreadMsgBubbleView = ((NoticeUnreadBubblePresenter) aCListenerS59S0200000_48.l1).c;
        if (unreadMsgBubbleView != null) {
            unreadMsgBubbleView.D1(NewNoticePopupEventManager.ActionType.DISAPPEAR_REFRESH);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS59S0200000_48.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.q.pre.NoticeUnreadBubblePresenter$onBindSafe$1$1", "com_ss_android_ugc_aweme_socialnotice_quick_presenter_NoticeUnreadBubblePresenter$onBindSafe$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0111  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$3(Y.ACListenerS59S0200000_48 r10, android.view.View r11) {
        /*
            Method dump skipped, instructions count: 395
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS59S0200000_48.LIZ$3(Y.ACListenerS59S0200000_48, android.view.View):void");
    }

    public static void LIZ$5(ACListenerS59S0200000_48 aCListenerS59S0200000_48, View view) throws JSONException {
        C2264901De9 value;
        String value2;
        Context context;
        aCListenerS59S0200000_48.getClass();
        C20848816bT<Boolean> c20848816bT = C2264881De7.LJIILLIIL;
        if (c20848816bT != null && Intrinsics.areEqual(c20848816bT.getValue(), Boolean.TRUE) && c20848816bT != null) {
            c20848816bT.setValue(Boolean.FALSE);
        }
        C2264931DeC<C2264901De9> c2264931DeC = C2264881De7.LJIIIIZZ;
        String simpleName = null;
        if (c2264931DeC != null && (value = c2264931DeC.getValue()) != null) {
            CastService castService = (CastService) aCListenerS59S0200000_48.l0;
            Context context2 = (Context) aCListenerS59S0200000_48.l1;
            Aweme aweme = value.LIZ;
            castService.getClass();
            if (CastSettingHelper.LIZJ(aweme) && CastSettingHelper.LIZLLL(value.LIZ)) {
                CastDataHelper.LIZ();
                CastSourceUIManager castSourceUIManager = CastSourceUIManager.INSTANCE;
                if (castSourceUIManager.getCastingPlayInfo() == null) {
                    AbstractC2264811De0 abstractC2264811De0LIZ = CastControlHelper.a.LIZ(value);
                    WeakReference<Context> weakReference = value.LIZJ;
                    if (weakReference != null && (context = weakReference.get()) != null) {
                        if (castSourceUIManager.startCast(context, abstractC2264811De0LIZ, value.LJIIJ) == 2) {
                            C2264881De7.LIZLLL.setValue(Boolean.TRUE);
                        } else {
                            C2264881De7.LIZJ.setValue(Boolean.TRUE);
                        }
                    }
                } else {
                    C2264931DeC<String> c2264931DeC2 = C2264881De7.LJIIJ;
                    if (c2264931DeC2 != null) {
                        C2264931DeC<String> c2264931DeC3 = C2264881De7.LJIIJJI;
                        if (c2264931DeC3 != null) {
                            value2 = c2264931DeC3.getValue();
                        } else {
                            value2 = null;
                        }
                        c2264931DeC2.setValue(value2);
                    }
                    C2264931DeC<C2264901De9> c2264931DeC4 = C2264881De7.LJII;
                    if (c2264931DeC4 != null) {
                        c2264931DeC4.setValue(value);
                    }
                }
                C2264931DeC<Boolean> c2264931DeC5 = C2264881De7.LJIIIZ;
                if (c2264931DeC5 != null && Intrinsics.areEqual(c2264931DeC5.getValue(), Boolean.TRUE) && c2264931DeC5 != null) {
                    c2264931DeC5.setValue(Boolean.FALSE);
                }
            } else {
                DuxToast.showText(context2, "当前内容暂不支持投屏");
            }
            C2264761Ddv.LIZIZ(new JSONObject(), value);
            TimonTransmit.android_view_View_removeCallbacks(view, castService.LJFF);
            castService.LIZLLL = false;
            C1141200fh5 c1141200fh5 = castService.LIZJ;
            if (c1141200fh5 != null) {
                c1141200fh5.setHasClicked(true);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS59S0200000_48.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro20.se.CastService$showCastFlowItem$2", "com_ss_android_ugc_aweme_projectscreen_impl_service_CastService$showCastFlowItem$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x02df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$2(Y.ACListenerS59S0200000_48 r36, android.view.View r37) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1137
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS59S0200000_48.LIZ$2(Y.ACListenerS59S0200000_48, android.view.View):void");
    }

    public ACListenerS59S0200000_48(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
