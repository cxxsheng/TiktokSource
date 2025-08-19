package Y;

import X.C0XNL;
import X.C1373505Ja;
import X.C1448405ex;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1848800y6N;
import X.C1857230yJy;
import X.InterfaceC1188120gul;
import android.view.View;
import com.bytedance.android.live.room.IMiddlewareRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.ui.BannedTipsDialog;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public class ACListenerS19S2100000_2 implements View.OnClickListener {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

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

    public static final void onClick$0(ACListenerS19S2100000_2 aCListenerS19S2100000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS19S2100000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS19S2100000_2.class.getName());
            LIZ$0(aCListenerS19S2100000_2, view);
        }
    }

    public static final void onClick$1(ACListenerS19S2100000_2 aCListenerS19S2100000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS19S2100000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS19S2100000_2.class.getName());
            LIZ$1(aCListenerS19S2100000_2, view);
        }
    }

    public static final void onClick$2(ACListenerS19S2100000_2 aCListenerS19S2100000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS19S2100000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS19S2100000_2.class.getName());
            LIZ$2(aCListenerS19S2100000_2, view);
        }
    }

    public static final void onClick$3(ACListenerS19S2100000_2 aCListenerS19S2100000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS19S2100000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS19S2100000_2.class.getName());
            LIZ$3(aCListenerS19S2100000_2, view);
        }
    }

    public static void LIZ$2(ACListenerS19S2100000_2 aCListenerS19S2100000_2, View view) {
        String simpleName;
        aCListenerS19S2100000_2.getClass();
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            ((C1857230yJy) aCListenerS19S2100000_2.l2).k2();
            PlatformAbility.LIZIZ.getSocialNotice().LJJIJLIJ(aCListenerS19S2100000_2.s0, aCListenerS19S2100000_2.s1);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS19S2100000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sea.hi.ui.NoticeHistoryViewHolder$bindFallback$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_search_history_ui_NoticeHistoryViewHolder$bindFallback$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS19S2100000_2 aCListenerS19S2100000_2, View view) {
        String simpleName;
        InterfaceC1188120gul interfaceC1188120gul;
        if (!Intrinsics.areEqual(aCListenerS19S2100000_2.s0, aCListenerS19S2100000_2.s1) && (interfaceC1188120gul = (InterfaceC1188120gul) aCListenerS19S2100000_2.l2) != null) {
            interfaceC1188120gul.p9(aCListenerS19S2100000_2.s0, aCListenerS19S2100000_2.s1);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS19S2100000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.fi.goo3.GoodEcomTabItemView$bind$2", "com_ss_android_ugc_aweme_search_filter_good_GoodEcomTabItemView$bind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS19S2100000_2 aCListenerS19S2100000_2, View view) {
        String simpleName;
        String str = aCListenerS19S2100000_2.s0;
        if (str != null) {
            BannedTipsDialog bannedTipsDialog = (BannedTipsDialog) aCListenerS19S2100000_2.l2;
            IBaseLiveActionHandler iBaseLiveActionHandlerActionHandler = ((IMiddlewareRoomService) ServiceManager.LJIIJ(IMiddlewareRoomService.class)).actionHandler();
            if (iBaseLiveActionHandlerActionHandler != null) {
                iBaseLiveActionHandlerActionHandler.handle(bannedTipsDialog.getContext(), str);
            }
            bannedTipsDialog.dismiss();
        }
        HashMap map = new HashMap();
        map.put("ban_type", aCListenerS19S2100000_2.s1);
        map.put("click_position", "appeal");
        MiddlewareLiveLogger.inst().sendLog("audience_ban_feature_disable_popup_click", map, new Object[0]);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS19S2100000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.ut.LinkBannedUtil$handleBanned$bannedTipsDialog$1$3", "com_bytedance_android_live_liveinteract_utils_LinkBannedUtil$handleBanned$bannedTipsDialog$1$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS19S2100000_2 aCListenerS19S2100000_2, View view) {
        aCListenerS19S2100000_2.getClass();
        String simpleName = null;
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            String str = C1848800y6N.LIZ;
            C1848800y6N.LJJLIIIIJ(aCListenerS19S2100000_2.s0, aCListenerS19S2100000_2.s1, "click", "举报");
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(aCListenerS19S2100000_2.s1);
            if (conversationLJII != null) {
                ConversationExtKt.LLJL(conversationLJII, C1740710vI2.LJ(), null, null, null);
            }
            DuxAlertDialog duxAlertDialog = ((C1448405ex) aCListenerS19S2100000_2.l2).LIZ;
            if (duxAlertDialog != null) {
                duxAlertDialog.dismiss();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS19S2100000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.com.uti.GroupDialogUtils$showGroupAgreementDialog$body$1$attachToParent$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_group_impl_common_util_GroupDialogUtils$showGroupAgreementDialog$body$1$attachToParent$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS19S2100000_2(Object obj, String str, String str2, int i) {
        this.$t = i;
        this.l2 = obj;
        this.s0 = str;
        this.s1 = str2;
    }
}
