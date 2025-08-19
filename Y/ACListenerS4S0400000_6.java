package Y;

import X.C0BJD;
import X.C0BJE;
import X.C0BJF;
import X.C0XNL;
import X.C1792680wdr;
import X.C2228541C4b;
import X.C288780BDl;
import X.C295730Bbk;
import X.C295740Bbl;
import X.C605970Niy;
import X.C605980Niz;
import X.InterfaceC649100PRh;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.ec.store.repository.vo.ClickAction;
import com.bytedance.android.ec.store.repository.vo.ECTagListDTO;
import com.bytedance.android.ec.store.view.ECTagListView;
import com.bytedance.android.ec.window.base.repository.vo.ECWindowTagListDTO;
import com.bytedance.android.ec.window.base.view.ECWindowTagListView;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.widget.bubble.LiveBubbleView;
import com.bytedance.android.live.liveinteract.linkpanel.list.BaseTalkApplyListPresenter;
import com.bytedance.android.live.liveinteract.linkpanel.view.PaidQueueTabView;
import com.bytedance.android.live.liveinteract.linkpanel.viewholder.TalkRoomNormalApplyTitleViewHolder;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUserInfo;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.dialog.selected.KtvRoomSelectedMusicViewHolder;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.business.net.cookie.MiniAppCookieJar;
import com.bytedance.bdp.app.miniapp.se.debug.NetworkToolboxActivity;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.settings.ProjectSettingsActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.collect.component.DitoLabel;
import com.ss.android.ugc.aweme.collect.component.DitoLabelGroup;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapphost.AppBrandLogger;
import defpackage.v2;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes52.dex */
public class ACListenerS4S0400000_6 implements View.OnClickListener {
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
            case 12:
                onClick$12(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS4S0400000_6 aCListenerS4S0400000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS4S0400000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0400000_6.class.getName());
            LIZ$0(aCListenerS4S0400000_6, view);
        }
    }

    public static final void onClick$1(ACListenerS4S0400000_6 aCListenerS4S0400000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS4S0400000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0400000_6.class.getName());
            LIZ$1(aCListenerS4S0400000_6, view);
        }
    }

    public static final void onClick$10(ACListenerS4S0400000_6 aCListenerS4S0400000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS4S0400000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0400000_6.class.getName());
            LIZ$10(aCListenerS4S0400000_6, view);
        }
    }

    public static final void onClick$11(ACListenerS4S0400000_6 aCListenerS4S0400000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS4S0400000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0400000_6.class.getName());
            LIZ$11(aCListenerS4S0400000_6, view);
        }
    }

    public static final void onClick$12(ACListenerS4S0400000_6 aCListenerS4S0400000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS4S0400000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0400000_6.class.getName());
            LIZ$12(aCListenerS4S0400000_6, view);
        }
    }

    public static final void onClick$2(ACListenerS4S0400000_6 aCListenerS4S0400000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS4S0400000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0400000_6.class.getName());
            LIZ$2(aCListenerS4S0400000_6, view);
        }
    }

    public static final void onClick$3(ACListenerS4S0400000_6 aCListenerS4S0400000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS4S0400000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0400000_6.class.getName());
            LIZ$3(aCListenerS4S0400000_6, view);
        }
    }

    public static final void onClick$4(ACListenerS4S0400000_6 aCListenerS4S0400000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS4S0400000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0400000_6.class.getName());
            LIZ$4(aCListenerS4S0400000_6, view);
        }
    }

    public static final void onClick$5(ACListenerS4S0400000_6 aCListenerS4S0400000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS4S0400000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0400000_6.class.getName());
            LIZ$5(aCListenerS4S0400000_6, view);
        }
    }

    public static final void onClick$6(ACListenerS4S0400000_6 aCListenerS4S0400000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS4S0400000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0400000_6.class.getName());
            LIZ$6(aCListenerS4S0400000_6, view);
        }
    }

    public static final void onClick$7(ACListenerS4S0400000_6 aCListenerS4S0400000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS4S0400000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0400000_6.class.getName());
            LIZ$7(aCListenerS4S0400000_6, view);
        }
    }

    public static final void onClick$8(ACListenerS4S0400000_6 aCListenerS4S0400000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS4S0400000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0400000_6.class.getName());
            LIZ$8(aCListenerS4S0400000_6, view);
        }
    }

    public static final void onClick$9(ACListenerS4S0400000_6 aCListenerS4S0400000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS4S0400000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0400000_6.class.getName());
            LIZ$9(aCListenerS4S0400000_6, view);
        }
    }

    public static void LIZ$11(ACListenerS4S0400000_6 aCListenerS4S0400000_6, View view) {
        String simpleName;
        ((Function1) aCListenerS4S0400000_6.l0).invoke((DitoLabel) aCListenerS4S0400000_6.l1);
        ((C288780BDl) aCListenerS4S0400000_6.l2).h2((DitoLabelGroup) aCListenerS4S0400000_6.l3, (DitoLabel) aCListenerS4S0400000_6.l1);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0400000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.col.com3.DitoLabelViewHolder$bind$1", "com_ss_android_ugc_aweme_collect_component_DitoLabelViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS4S0400000_6 aCListenerS4S0400000_6, View view) {
        String str;
        Iterator<C0BJD> it = ((ECTagListView) aCListenerS4S0400000_6.l0).c.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ();
        }
        ECTagListView eCTagListView = (ECTagListView) aCListenerS4S0400000_6.l0;
        ClickAction clickAction = (ClickAction) aCListenerS4S0400000_6.l1;
        Function0 function0 = (Function0) aCListenerS4S0400000_6.l2;
        if (function0 != null) {
            str = (String) function0.invoke();
        } else {
            str = null;
        }
        eCTagListView.getClass();
        ECRouterService.INSTANCE.openSchema(view.getContext(), C605970Niy.LIZIZ(clickAction.getJumpUrl(), str));
        Iterator<C0BJD> it2 = ((ECTagListView) aCListenerS4S0400000_6.l0).c.iterator();
        while (it2.hasNext()) {
            it2.next().LIZ();
        }
        ((ECTagListView) aCListenerS4S0400000_6.l0).LJI((ECTagListDTO) aCListenerS4S0400000_6.l3);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS4S0400000_6.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.sto.v.ECTagListView$dealClickAction$1$1", "com_bytedance_android_ec_store_view_ECTagListView$dealClickAction$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS4S0400000_6 aCListenerS4S0400000_6, View view) {
        String strLIZ;
        ECWindowTagListView eCWindowTagListView = (ECWindowTagListView) aCListenerS4S0400000_6.l0;
        com.bytedance.android.ec.window.base.repository.vo.ClickAction clickAction = (com.bytedance.android.ec.window.base.repository.vo.ClickAction) aCListenerS4S0400000_6.l1;
        Iterator<C0BJE> it = eCWindowTagListView.d.iterator();
        while (it.hasNext()) {
            it.next().LLJJ(clickAction);
        }
        ECWindowTagListView eCWindowTagListView2 = (ECWindowTagListView) aCListenerS4S0400000_6.l0;
        com.bytedance.android.ec.window.base.repository.vo.ClickAction clickAction2 = (com.bytedance.android.ec.window.base.repository.vo.ClickAction) aCListenerS4S0400000_6.l1;
        Function0 function0 = (Function0) aCListenerS4S0400000_6.l2;
        String str = null;
        if (function0 != null) {
            str = (String) function0.invoke();
        }
        C0BJF c0bjf = eCWindowTagListView2.c;
        if (c0bjf == null || (strLIZ = c0bjf.LIZ(clickAction2.getJumpUrl())) == null) {
            strLIZ = C605980Niz.LIZ(clickAction2.getJumpUrl(), str);
        }
        ECRouterService.INSTANCE.openSchema(view.getContext(), strLIZ);
        ECWindowTagListView eCWindowTagListView3 = (ECWindowTagListView) aCListenerS4S0400000_6.l0;
        com.bytedance.android.ec.window.base.repository.vo.ClickAction clickAction3 = (com.bytedance.android.ec.window.base.repository.vo.ClickAction) aCListenerS4S0400000_6.l1;
        Iterator<C0BJE> it2 = eCWindowTagListView3.d.iterator();
        while (it2.hasNext()) {
            it2.next().LLIIIZ(clickAction3);
        }
        ((ECWindowTagListView) aCListenerS4S0400000_6.l0).LJII((ECWindowTagListDTO) aCListenerS4S0400000_6.l3);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS4S0400000_6.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.wi.ba.v.ECWindowTagListView$dealClickAction$1$1", "com_bytedance_android_ec_window_base_view_ECWindowTagListView$dealClickAction$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$10(ACListenerS4S0400000_6 aCListenerS4S0400000_6, View view) {
        String strJoinToString$default;
        Set<C2228541C4b> cookiesSet;
        NetworkToolboxActivity networkToolboxActivity = (NetworkToolboxActivity) aCListenerS4S0400000_6.l0;
        boolean z = !networkToolboxActivity.g;
        networkToolboxActivity.g = z;
        String simpleName = null;
        if (z) {
            ((ImageView) aCListenerS4S0400000_6.l1).setRotation(0.0f);
            ((TextView) aCListenerS4S0400000_6.l2).setVisibility(8);
        } else {
            ((ImageView) aCListenerS4S0400000_6.l1).setRotation(90.0f);
            ((TextView) aCListenerS4S0400000_6.l2).setVisibility(0);
            TextView textView = (TextView) aCListenerS4S0400000_6.l2;
            MiniAppCookieJar miniAppCookieJarWith = MiniAppCookieJar.Companion.with((BdpAppContext) aCListenerS4S0400000_6.l3);
            if (miniAppCookieJarWith != null && (cookiesSet = miniAppCookieJarWith.getCookiesSet()) != null) {
                strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(cookiesSet, "\n", null, null, 0, null, null, 62, null);
            } else {
                strJoinToString$default = null;
            }
            textView.setText(strJoinToString$default);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0400000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.deb.NetworkToolboxActivity$showMiniAppCookies$1", "com_bytedance_bdp_app_miniapp_se_debug_NetworkToolboxActivity$showMiniAppCookies$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS4S0400000_6 aCListenerS4S0400000_6, View view) {
        String simpleName;
        aCListenerS4S0400000_6.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append("launchcache\n");
        ProjectSettingsActivity projectSettingsActivity = (ProjectSettingsActivity) aCListenerS4S0400000_6.l3;
        File file = (File) aCListenerS4S0400000_6.l0;
        projectSettingsActivity.getClass();
        ProjectSettingsActivity.W3("", file, sb);
        sb.append("plugincache\n");
        ProjectSettingsActivity projectSettingsActivity2 = (ProjectSettingsActivity) aCListenerS4S0400000_6.l3;
        File file2 = (File) aCListenerS4S0400000_6.l1;
        projectSettingsActivity2.getClass();
        ProjectSettingsActivity.W3("", file2, sb);
        sb.append("prefetch_cache\n");
        ProjectSettingsActivity projectSettingsActivity3 = (ProjectSettingsActivity) aCListenerS4S0400000_6.l3;
        File file3 = (File) aCListenerS4S0400000_6.l2;
        projectSettingsActivity3.getClass();
        ProjectSettingsActivity.W3("", file3, sb);
        try {
            C1792680wdr.LIZ(sb.toString(), (ProjectSettingsActivity) aCListenerS4S0400000_6.l3);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText((ProjectSettingsActivity) aCListenerS4S0400000_6.l3, "Copied to clipboard", 0));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.m.set1.ProjectSettingsActivity$6", "com_minigame_merge_miniapp_settings_ProjectSettingsActivity$6__onClick$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            AppBrandLogger.e("ProjectSettingsActivity", th);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS4S0400000_6.toString());
                sb2.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.set1.ProjectSettingsActivity$6", "com_minigame_merge_miniapp_settings_ProjectSettingsActivity$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS4S0400000_6 aCListenerS4S0400000_6, View view) {
        String str;
        String applyReason;
        String simpleName = null;
        if (((Ref.BooleanRef) aCListenerS4S0400000_6.l0).element) {
            ((C295730Bbk) aCListenerS4S0400000_6.l1).c.invoke((ILinkPlayerInfoBridge) aCListenerS4S0400000_6.l2);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("position", String.valueOf(((C295740Bbl) aCListenerS4S0400000_6.l3).getAdapterPosition()));
            ((ILinkPlayerInfoBridge) aCListenerS4S0400000_6.l2).getPaidAmount();
            linkedHashMap.put("paid_amount", String.valueOf(((ILinkPlayerInfoBridge) aCListenerS4S0400000_6.l2).getPaidAmount()));
            TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
            IBaseUser user = ((ILinkPlayerInfoBridge) aCListenerS4S0400000_6.l2).getUser();
            Intrinsics.checkNotNull(user);
            String idString = user.getIdString();
            if (((C295730Bbk) aCListenerS4S0400000_6.l1).b) {
                str = "anchor";
            } else {
                str = "administrator";
            }
            IWaitingListUserInfo waitingListUserInfo = ((ILinkPlayerInfoBridge) aCListenerS4S0400000_6.l2).getWaitingListUserInfo();
            if (waitingListUserInfo != null) {
                applyReason = waitingListUserInfo.getApplyReason();
            } else {
                applyReason = null;
            }
            boolean z = !TextUtils.isEmpty(applyReason);
            IBaseUser user2 = ((ILinkPlayerInfoBridge) aCListenerS4S0400000_6.l2).getUser();
            Intrinsics.checkNotNull(user2);
            TalkRoomLogUtils.LJJLL(talkRoomLogUtils, idString, str, null, "list", z, null, null, null, null, user2.isSubscriber(), null, linkedHashMap, 1504);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0400000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.ch.ch.int3.vie.LinkApplyUserViewBinder$onBindViewHolder$1$3$1", "com_bytedance_android_live_liveinteract_chatroom_chatroom_interact_viewholder_LinkApplyUserViewBinder$onBindViewHolder$1$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS4S0400000_6 aCListenerS4S0400000_6, View view) {
        String simpleName;
        ((PaidQueueTabView) aCListenerS4S0400000_6.l0).k = 42;
        PaidQueueTabView paidQueueTabView = (PaidQueueTabView) aCListenerS4S0400000_6.l0;
        Function1<? super Integer, Unit> function1 = paidQueueTabView.i;
        if (function1 != null) {
            Integer num = paidQueueTabView.k;
            Intrinsics.checkNotNullExpressionValue(num, "access$getCurrentSortMode$p(...)");
            function1.invoke(num);
        }
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aCListenerS4S0400000_6.l1;
        PaidQueueTabView paidQueueTabView2 = (PaidQueueTabView) aCListenerS4S0400000_6.l0;
        Ref.ObjectRef objectRef2 = (Ref.ObjectRef) aCListenerS4S0400000_6.l2;
        Ref.ObjectRef objectRef3 = (Ref.ObjectRef) aCListenerS4S0400000_6.l3;
        Integer num2 = paidQueueTabView2.k;
        Intrinsics.checkNotNullExpressionValue(num2, "access$getCurrentSortMode$p(...)");
        PaidQueueTabView.H1(objectRef, paidQueueTabView2, objectRef2, objectRef3, num2.intValue());
        LiveBubbleView liveBubbleView = ((PaidQueueTabView) aCListenerS4S0400000_6.l0).a;
        if (liveBubbleView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(liveBubbleView);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0400000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.lin16.v.PaidQueueTabView$showBubbleView$1$1$2", "com_bytedance_android_live_liveinteract_linkpanel_view_PaidQueueTabView$showBubbleView$1$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS4S0400000_6 aCListenerS4S0400000_6, View view) {
        String simpleName;
        ((PaidQueueTabView) aCListenerS4S0400000_6.l0).k = 41;
        PaidQueueTabView paidQueueTabView = (PaidQueueTabView) aCListenerS4S0400000_6.l0;
        Function1<? super Integer, Unit> function1 = paidQueueTabView.i;
        if (function1 != null) {
            Integer num = paidQueueTabView.k;
            Intrinsics.checkNotNullExpressionValue(num, "access$getCurrentSortMode$p(...)");
            function1.invoke(num);
        }
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aCListenerS4S0400000_6.l1;
        PaidQueueTabView paidQueueTabView2 = (PaidQueueTabView) aCListenerS4S0400000_6.l0;
        Ref.ObjectRef objectRef2 = (Ref.ObjectRef) aCListenerS4S0400000_6.l2;
        Ref.ObjectRef objectRef3 = (Ref.ObjectRef) aCListenerS4S0400000_6.l3;
        Integer num2 = paidQueueTabView2.k;
        Intrinsics.checkNotNullExpressionValue(num2, "access$getCurrentSortMode$p(...)");
        PaidQueueTabView.H1(objectRef, paidQueueTabView2, objectRef2, objectRef3, num2.intValue());
        LiveBubbleView liveBubbleView = ((PaidQueueTabView) aCListenerS4S0400000_6.l0).a;
        if (liveBubbleView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(liveBubbleView);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0400000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.lin16.v.PaidQueueTabView$showBubbleView$1$3$2", "com_bytedance_android_live_liveinteract_linkpanel_view_PaidQueueTabView$showBubbleView$1$3$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS4S0400000_6 aCListenerS4S0400000_6, View view) {
        String simpleName;
        ((PaidQueueTabView) aCListenerS4S0400000_6.l0).k = 40;
        PaidQueueTabView paidQueueTabView = (PaidQueueTabView) aCListenerS4S0400000_6.l0;
        Function1<? super Integer, Unit> function1 = paidQueueTabView.i;
        if (function1 != null) {
            Integer num = paidQueueTabView.k;
            Intrinsics.checkNotNullExpressionValue(num, "access$getCurrentSortMode$p(...)");
            function1.invoke(num);
        }
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aCListenerS4S0400000_6.l1;
        PaidQueueTabView paidQueueTabView2 = (PaidQueueTabView) aCListenerS4S0400000_6.l0;
        Ref.ObjectRef objectRef2 = (Ref.ObjectRef) aCListenerS4S0400000_6.l2;
        Ref.ObjectRef objectRef3 = (Ref.ObjectRef) aCListenerS4S0400000_6.l3;
        Integer num2 = paidQueueTabView2.k;
        Intrinsics.checkNotNullExpressionValue(num2, "access$getCurrentSortMode$p(...)");
        PaidQueueTabView.H1(objectRef, paidQueueTabView2, objectRef2, objectRef3, num2.intValue());
        LiveBubbleView liveBubbleView = ((PaidQueueTabView) aCListenerS4S0400000_6.l0).a;
        if (liveBubbleView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(liveBubbleView);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0400000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.lin16.v.PaidQueueTabView$showBubbleView$1$5$2", "com_bytedance_android_live_liveinteract_linkpanel_view_PaidQueueTabView$showBubbleView$1$5$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS4S0400000_6 aCListenerS4S0400000_6, View view) {
        String simpleName;
        TalkRoomNormalApplyTitleViewHolder.m2((Ref.ObjectRef) aCListenerS4S0400000_6.l1, (TalkRoomNormalApplyTitleViewHolder) aCListenerS4S0400000_6.l0, (Ref.ObjectRef) aCListenerS4S0400000_6.l2, (Ref.ObjectRef) aCListenerS4S0400000_6.l3, 42);
        TalkRoomNormalApplyTitleViewHolder talkRoomNormalApplyTitleViewHolder = (TalkRoomNormalApplyTitleViewHolder) aCListenerS4S0400000_6.l0;
        BaseTalkApplyListPresenter baseTalkApplyListPresenter = talkRoomNormalApplyTitleViewHolder.a;
        if (baseTalkApplyListPresenter != null) {
            baseTalkApplyListPresenter.LJIIJJI(42, new ALambdaS890S0100000_6(talkRoomNormalApplyTitleViewHolder, 238));
        }
        LiveBubbleView liveBubbleView = ((TalkRoomNormalApplyTitleViewHolder) aCListenerS4S0400000_6.l0).l;
        if (liveBubbleView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(liveBubbleView);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0400000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.lin16.vie.TalkRoomNormalApplyTitleViewHolder$showBubbleView$1$1$2", "com_bytedance_android_live_liveinteract_linkpanel_viewholder_TalkRoomNormalApplyTitleViewHolder$showBubbleView$1$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS4S0400000_6 aCListenerS4S0400000_6, View view) {
        String simpleName;
        TalkRoomNormalApplyTitleViewHolder.m2((Ref.ObjectRef) aCListenerS4S0400000_6.l1, (TalkRoomNormalApplyTitleViewHolder) aCListenerS4S0400000_6.l0, (Ref.ObjectRef) aCListenerS4S0400000_6.l2, (Ref.ObjectRef) aCListenerS4S0400000_6.l3, 41);
        TalkRoomNormalApplyTitleViewHolder talkRoomNormalApplyTitleViewHolder = (TalkRoomNormalApplyTitleViewHolder) aCListenerS4S0400000_6.l0;
        BaseTalkApplyListPresenter baseTalkApplyListPresenter = talkRoomNormalApplyTitleViewHolder.a;
        if (baseTalkApplyListPresenter != null) {
            baseTalkApplyListPresenter.LJIIJJI(41, new ALambdaS890S0100000_6(talkRoomNormalApplyTitleViewHolder, 238));
        }
        LiveBubbleView liveBubbleView = ((TalkRoomNormalApplyTitleViewHolder) aCListenerS4S0400000_6.l0).l;
        if (liveBubbleView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(liveBubbleView);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0400000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.lin16.vie.TalkRoomNormalApplyTitleViewHolder$showBubbleView$1$3$2", "com_bytedance_android_live_liveinteract_linkpanel_viewholder_TalkRoomNormalApplyTitleViewHolder$showBubbleView$1$3$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS4S0400000_6 aCListenerS4S0400000_6, View view) {
        String simpleName;
        TalkRoomNormalApplyTitleViewHolder.m2((Ref.ObjectRef) aCListenerS4S0400000_6.l1, (TalkRoomNormalApplyTitleViewHolder) aCListenerS4S0400000_6.l0, (Ref.ObjectRef) aCListenerS4S0400000_6.l2, (Ref.ObjectRef) aCListenerS4S0400000_6.l3, 40);
        TalkRoomNormalApplyTitleViewHolder talkRoomNormalApplyTitleViewHolder = (TalkRoomNormalApplyTitleViewHolder) aCListenerS4S0400000_6.l0;
        BaseTalkApplyListPresenter baseTalkApplyListPresenter = talkRoomNormalApplyTitleViewHolder.a;
        if (baseTalkApplyListPresenter != null) {
            baseTalkApplyListPresenter.LJIIJJI(40, new ALambdaS890S0100000_6(talkRoomNormalApplyTitleViewHolder, 238));
        }
        LiveBubbleView liveBubbleView = ((TalkRoomNormalApplyTitleViewHolder) aCListenerS4S0400000_6.l0).l;
        if (liveBubbleView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(liveBubbleView);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0400000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.lin16.vie.TalkRoomNormalApplyTitleViewHolder$showBubbleView$1$5$2", "com_bytedance_android_live_liveinteract_linkpanel_viewholder_TalkRoomNormalApplyTitleViewHolder$showBubbleView$1$5$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS4S0400000_6 aCListenerS4S0400000_6, View view) {
        int i;
        if (((Ref.BooleanRef) aCListenerS4S0400000_6.l0).element) {
            i = R.string.__res_0x7f119e79;
        } else {
            i = R.string.__res_0x7f119ebb;
        }
        LiveDialog.Builder builder = new LiveDialog.Builder(view.getContext(), 4);
        builder.LIZ.LJIIJ = false;
        builder.LIZIZ(0, R.string.__res_0x7f119414, new ACListenerS102S0300000_15((InterfaceC649100PRh) aCListenerS4S0400000_6.l1, (MusicPanel) aCListenerS4S0400000_6.l2, (KtvRoomSelectedMusicViewHolder) aCListenerS4S0400000_6.l3, 3));
        builder.LIZIZ(1, R.string.__res_0x7f11921e, new DialogInterface.OnClickListener() { // from class: X.0BN1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                dialogInterface.dismiss();
            }
        });
        if (((MusicPanel) aCListenerS4S0400000_6.l2).isSelfSeeing()) {
            builder.LJI(i);
            builder.LJFF(R.string.__res_0x7f119ebc);
        } else {
            builder.LJFF(i);
        }
        builder.LJII();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS4S0400000_6.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv1.v.di.selected.KtvRoomSelectedMusicViewHolder$bind$2", "com_bytedance_android_livesdk_ktvimpl_ktvroom_view_dialog_selected_KtvRoomSelectedMusicViewHolder$bind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACListenerS4S0400000_6(Object obj, ECTagListView eCTagListView, ClickAction clickAction, Function0<String> function0, ECTagListDTO eCTagListDTO) {
        this.$t = eCTagListDTO;
        this.l0 = obj;
        this.l1 = eCTagListView;
        this.l2 = clickAction;
        this.l3 = function0;
    }
}
