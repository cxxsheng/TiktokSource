package Y;

import X.C0MYS;
import X.C0XNL;
import X.C0XYJ;
import X.C1373505Ja;
import X.C19250310Cs;
import X.InterfaceC1407300mcH;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.livematrixInvite.LiveMatrixInviteCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.model.LiveMatrixInvitationContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.live.LiveMatrixInvitationViewHolder;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.live.ILive;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes6.dex */
public class ACListenerS2S0500000_13 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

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
        }
    }

    public static final void onClick$0(ACListenerS2S0500000_13 aCListenerS2S0500000_13, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS2S0500000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S0500000_13.class.getName());
            LIZ$0(aCListenerS2S0500000_13, view);
        }
    }

    public static final void onClick$1(ACListenerS2S0500000_13 aCListenerS2S0500000_13, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS2S0500000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S0500000_13.class.getName());
            LIZ$1(aCListenerS2S0500000_13, view);
        }
    }

    public static final void onClick$2(ACListenerS2S0500000_13 aCListenerS2S0500000_13, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS2S0500000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S0500000_13.class.getName());
            LIZ$2(aCListenerS2S0500000_13, view);
        }
    }

    public static final void onClick$3(ACListenerS2S0500000_13 aCListenerS2S0500000_13, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS2S0500000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S0500000_13.class.getName());
            LIZ$3(aCListenerS2S0500000_13, view);
        }
    }

    public static final void onClick$4(ACListenerS2S0500000_13 aCListenerS2S0500000_13, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS2S0500000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S0500000_13.class.getName());
            LIZ$4(aCListenerS2S0500000_13, view);
        }
    }

    public static void LIZ$0(ACListenerS2S0500000_13 aCListenerS2S0500000_13, View view) {
        String inviteToken;
        String conversationId;
        Long lValueOf;
        ILive live;
        aCListenerS2S0500000_13.getClass();
        String simpleName = null;
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            LiveMatrixInvitationContent liveMatrixInvitationContent = (LiveMatrixInvitationContent) aCListenerS2S0500000_13.l0;
            if (liveMatrixInvitationContent != null && (inviteToken = liveMatrixInvitationContent.getInviteToken()) != null) {
                ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
                if (iLiveOuterServiceLLLLLLIL != null && (live = iLiveOuterServiceLLLLLLIL.getLive()) != null) {
                    final DuxTextView duxTextView = (DuxTextView) aCListenerS2S0500000_13.l2;
                    final LiveMatrixInviteCellUI liveMatrixInviteCellUI = (LiveMatrixInviteCellUI) aCListenerS2S0500000_13.l3;
                    final C0MYS c0mys = (C0MYS) aCListenerS2S0500000_13.l4;
                    final Message message = (Message) aCListenerS2S0500000_13.l1;
                    live.joinLiveMatrix(inviteToken, new InterfaceC1407300mcH() { // from class: X.0LpN
                        @Override // X.InterfaceC1407300mcH
                        public final void LIZ(String str, boolean z) {
                            if (z) {
                                duxTextView.setAlpha(0.5f);
                                duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(liveMatrixInviteCellUI.getItemView().getContext(), c0mys.LIZLLL));
                                duxTextView.setText(R.string.__res_0x7f1143d9);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, null);
                                Message message2 = message;
                                if (message2 != null) {
                                    message2.addLocalExt("already_joined", ProfileManager.VERSION);
                                }
                                Message message3 = message;
                                UpdateMessageParam.LJIIIIZZ.getClass();
                                C1736770vBg.LJJIFFI(message3, UpdateMessageParam.LJIIJJI);
                                return;
                            }
                            if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                                DuxToast.showText(liveMatrixInviteCellUI.getItemView().getContext(), str);
                            } else {
                                DuxToast.showText(liveMatrixInviteCellUI.getItemView().getContext(), R.string.__res_0x7f1143dd);
                            }
                        }
                    });
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                Message message2 = (Message) aCListenerS2S0500000_13.l1;
                if (message2 != null) {
                    conversationId = message2.getConversationId();
                } else {
                    conversationId = null;
                }
                eventMapBuilderNewBuilder.appendParam("conversation_id", conversationId);
                Message message3 = (Message) aCListenerS2S0500000_13.l1;
                if (message3 != null) {
                    lValueOf = Long.valueOf(message3.getSender());
                } else {
                    lValueOf = null;
                }
                eventMapBuilderNewBuilder.appendParam("user_id", lValueOf);
                eventMapBuilderNewBuilder.appendParam("to_user_id", AccountProxyService.userService().getCurUserId());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("im_message_click_related_room", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.livematrixInvite.LiveMatrixInviteCellUI", "com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.livematrixInvite.LiveMatrixInviteCellUI$onBindState$lambda$1$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_sdk_chat_cell_content_onlymigration_livematrixInvite_LiveMatrixInviteCellUI$onBindState$lambda$1$$inlined$setNoDoubleClickListener$1__onClick$___twin___", "(Landroid/view/View;)V", "0");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S0500000_13.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.ce.con4.onlymigration.livematrixInvite.LiveMatrixInviteCellUI$onBindState$lambda$1$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_sdk_chat_cell_content_onlymigration_livematrixInvite_LiveMatrixInviteCellUI$onBindState$lambda$1$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS2S0500000_13 aCListenerS2S0500000_13, View view) {
        String simpleName;
        String inviteToken;
        ILive live;
        aCListenerS2S0500000_13.getClass();
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            LiveMatrixInvitationContent liveMatrixInvitationContent = (LiveMatrixInvitationContent) aCListenerS2S0500000_13.l0;
            if (liveMatrixInvitationContent != null && (inviteToken = liveMatrixInvitationContent.getInviteToken()) != null) {
                ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
                if (iLiveOuterServiceLLLLLLIL != null && (live = iLiveOuterServiceLLLLLLIL.getLive()) != null) {
                    final DuxTextView duxTextView = (DuxTextView) aCListenerS2S0500000_13.l2;
                    final LiveMatrixInvitationViewHolder liveMatrixInvitationViewHolder = (LiveMatrixInvitationViewHolder) aCListenerS2S0500000_13.l3;
                    final C0MYS c0mys = (C0MYS) aCListenerS2S0500000_13.l4;
                    final Message message = (Message) aCListenerS2S0500000_13.l1;
                    live.joinLiveMatrix(inviteToken, new InterfaceC1407300mcH() { // from class: X.0LpO
                        @Override // X.InterfaceC1407300mcH
                        public final void LIZ(String str, boolean z) {
                            if (z) {
                                duxTextView.setAlpha(0.5f);
                                duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(liveMatrixInvitationViewHolder.itemView.getContext(), c0mys.LIZLLL));
                                duxTextView.setText(R.string.__res_0x7f1143d9);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, null);
                                message.addLocalExt("already_joined", ProfileManager.VERSION);
                                Message message2 = message;
                                UpdateMessageParam.LJIIIIZZ.getClass();
                                C1736770vBg.LJJIFFI(message2, UpdateMessageParam.LJIIJJI);
                                return;
                            }
                            if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                                DuxToast.showText(liveMatrixInvitationViewHolder.itemView.getContext(), str);
                            } else {
                                DuxToast.showText(liveMatrixInvitationViewHolder.itemView.getContext(), R.string.__res_0x7f1143dd);
                            }
                        }
                    });
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("conversation_id", ((Message) aCListenerS2S0500000_13.l1).getConversationId());
                eventMapBuilderNewBuilder.appendParam("user_id", ((Message) aCListenerS2S0500000_13.l1).getSender());
                eventMapBuilderNewBuilder.appendParam("to_user_id", AccountProxyService.userService().getCurUserId());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("im_message_click_related_room", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.live.LiveMatrixInvitationViewHolder", "com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.live.LiveMatrixInvitationViewHolder$bindCommon$lambda$1$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_sdk_chat_refactor_vh_live_LiveMatrixInvitationViewHolder$bindCommon$lambda$1$$inlined$setNoDoubleClickListener$1__onClick$___twin___", "(Landroid/view/View;)V", "0");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S0500000_13.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.re.vh.l.LiveMatrixInvitationViewHolder$bindCommon$lambda$1$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_sdk_chat_refactor_vh_live_LiveMatrixInvitationViewHolder$bindCommon$lambda$1$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS2S0500000_13 aCListenerS2S0500000_13, View view) {
        String simpleName;
        aCListenerS2S0500000_13.getClass();
        C19250310Cs.LJIIZILJ = 1;
        int i = C0XYJ.LIZ;
        C0XYJ.LIZJ(C19250310Cs.LJIIZILJ, (DuxImageView) aCListenerS2S0500000_13.l0, (DuxImageView) aCListenerS2S0500000_13.l1, (DuxTextView) aCListenerS2S0500000_13.l2, (DuxTextView) aCListenerS2S0500000_13.l3);
        DuxButton duxButton = (DuxButton) aCListenerS2S0500000_13.l4;
        Intrinsics.checkNotNull(duxButton);
        C0XYJ.LIZIZ(duxButton, true);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S0500000_13.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.chi.sky.cus5.PadChildrenAgeGenChooseDialog$show$1$4$3", "com_ss_android_ugc_aweme_pad_impl_channel_child_skylight_custom_view_PadChildrenAgeGenChooseDialog$show$1$4$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS2S0500000_13 aCListenerS2S0500000_13, View view) {
        String simpleName;
        aCListenerS2S0500000_13.getClass();
        C19250310Cs.LJIIZILJ = 2;
        int i = C0XYJ.LIZ;
        C0XYJ.LIZJ(C19250310Cs.LJIIZILJ, (DuxImageView) aCListenerS2S0500000_13.l0, (DuxImageView) aCListenerS2S0500000_13.l1, (DuxTextView) aCListenerS2S0500000_13.l2, (DuxTextView) aCListenerS2S0500000_13.l3);
        DuxButton duxButton = (DuxButton) aCListenerS2S0500000_13.l4;
        Intrinsics.checkNotNull(duxButton);
        C0XYJ.LIZIZ(duxButton, true);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S0500000_13.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.chi.sky.cus5.PadChildrenAgeGenChooseDialog$show$1$4$4", "com_ss_android_ugc_aweme_pad_impl_channel_child_skylight_custom_view_PadChildrenAgeGenChooseDialog$show$1$4$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$2(Y.ACListenerS2S0500000_13 r11, android.view.View r12) {
        /*
            Method dump skipped, instructions count: 333
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS2S0500000_13.LIZ$2(Y.ACListenerS2S0500000_13, android.view.View):void");
    }

    public ACListenerS2S0500000_13(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
        this.l4 = obj5;
    }
}
