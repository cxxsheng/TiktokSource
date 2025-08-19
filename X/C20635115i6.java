package X;

import Y.ACListenerS39S0300000_42;
import Y.ACListenerS40S0100000_2;
import Y.ARunnableS378S0100000_42;
import android.animation.ObjectAnimator;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.divider.DuxDividerLine;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.NotificationManager;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMExternalMessageSplitService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.setting.ab.ImVoipPushInNoticeSettings;
import com.ss.android.ugc.aweme.setting.ab.PushSettingFriendOnlinePushConfig;
import com.ss.android.ugc.aweme.setting.ab.PushSettingFriendOnlinePushSettings;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import com.ss.android.ugc.aweme.setting.serverpush.pushsettings.UpdateLivePushOpenEvent;
import com.ss.android.ugc.aweme.setting.serverpush.ui.IMFriendsPushSettingType;
import com.ss.android.ugc.aweme.setting.serverpush.ui.PushSettingManagerFragment_ViewBinding;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* renamed from: X.15i6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public class C20635115i6 extends AmeBaseFragment implements C0W5M, C0W6B {
    public static final /* synthetic */ int S = 0;
    public LinearLayout A;
    public CommonItemView B;
    public CommonItemView C;
    public CommonItemView D;
    public CommonItemView E;
    public CommonItemView F;
    public CommonItemView G;
    public CommonItemView H;
    public DuxDividerLine I;

    /* renamed from: J, reason: collision with root package name */
    public CommonItemView f4211J;
    public ScrollView K;
    public C0W5K L;
    public List<String> N;

    /* renamed from: O, reason: collision with root package name */
    public String f4212O;
    public TextView c;
    public CommonItemView d;
    public CommonItemView e;
    public CommonItemView f;
    public CommonItemView g;
    public CommonItemView h;
    public CommonItemView j;
    public CommonItemView k;
    public CommonItemView l;

    /* renamed from: m, reason: collision with root package name */
    public CommonItemView f4213m;
    public CommonItemView n;
    public CommonItemView o;
    public CommonItemView p;
    public CommonItemView q;
    public CommonItemView r;
    public CommonItemView s;

    /* renamed from: t, reason: collision with root package name */
    public CommonItemView f4214t;
    public CommonItemView u;
    public DuxDividerLine v;
    public DuxDividerLine w;
    public DuxDividerLine x;
    public DuxDividerLine y;
    public CommonItemView z;
    public final List<CommonItemView> M = new ArrayList();
    public final RunnableC20635315i8 P = new Runnable() { // from class: X.15i8
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            CommonItemView commonItemView = this.a.f4211J;
            if (commonItemView != null) {
                ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(commonItemView, "backgroundAlpha", 255, 0);
                objectAnimatorOfInt.setDuration(250L);
                objectAnimatorOfInt.start();
            }
        }
    };
    public final RunnableC20635415i9 Q = new Runnable() { // from class: X.15i9
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            CommonItemView commonItemView = this.a.f4211J;
            if (commonItemView != null) {
                ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(commonItemView, "backgroundAlpha", 0, 255);
                objectAnimatorOfInt.setDuration(250L);
                objectAnimatorOfInt.start();
            }
        }
    };
    public Integer R = null;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/setting/serverpush/ui/PushSettingManagerFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PushSettingManagerFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.C0W6B
    public final void onChangeSuccess() {
    }

    @Override // X.C0W5M
    public final void onFailed(Exception exc) {
    }

    @Override // X.C0W6B
    public final void onChangeFailed() {
        DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f116154).show();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        TimonTransmit.android_view_View_removeCallbacks(this.K, this.P);
        TimonTransmit.android_view_View_removeCallbacks(this.K, this.Q);
        super.onDestroyView();
        this.L.unBindView();
    }

    public final void uV() {
        String str;
        try {
            C0HDD.LIZLLL(getContext());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ser6.ui.pus31", "opsysnotsetpag", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(getContext(), new Intent("android.settings.SETTINGS"));
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (C0HDD.LIZJ(getContext())) {
            str = "on";
        } else {
            str = "off";
        }
        eventMapBuilderNewBuilder.appendParam("status", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("notifications_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.serverpush.ui.PushSettingManagerFragment", "com.ss.android.ugc.aweme.setting.serverpush.ui.PushSettingManagerFragment", "openSystemNoticeSettingPage", "()V", "0");
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        float f;
        int i;
        super.onResume();
        zV(null);
        if (C0HDD.LIZJ(getContext())) {
            f = 1.0f;
        } else {
            f = 0.34f;
        }
        wV(this.e, f);
        wV(this.f, f);
        wV(this.g, f);
        wV(this.h, f);
        wV(this.j, f);
        wV(this.k, f);
        wV(this.f4213m, f);
        wV(this.n, f);
        wV(this.p, f);
        wV(this.q, f);
        wV(this.E, f);
        wV(this.s, f);
        wV(this.F, f);
        wV(this.G, f);
        wV(this.B, f);
        wV(this.H, f);
        CommonItemView commonItemView = this.f4214t;
        if (LiveOuterService.LLLLLLIL().LJJLJ().LIZ()) {
            i = 0;
        } else {
            i = 8;
        }
        commonItemView.setVisibility(i);
        String str = this.f4212O;
        if (str != null && str.equals("item_familiar_unread_dot_notice")) {
            TimonTransmit.android_view_View_post(this.K, new ARunnableS378S0100000_42(this, 6));
            TimonTransmit.android_view_View_postDelayed(this.K, this.P, 500L);
            TimonTransmit.android_view_View_postDelayed(this.K, this.Q, 4750L);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onReceiveUpdateLivePushOpenEvent(UpdateLivePushOpenEvent updateLivePushOpenEvent) {
        if (updateLivePushOpenEvent == null) {
            return;
        }
        xV(this.p, updateLivePushOpenEvent.isLivePushOpen() ? 1 : 0);
    }

    public final void zV(Integer num) {
        String str;
        boolean z;
        String string;
        boolean zLIZJ = C0HDD.LIZJ(getContext());
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (zLIZJ) {
            str = "on";
        } else {
            str = "off";
        }
        eventMapBuilderNewBuilder.appendParam("status", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("notifications_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.serverpush.ui.PushSettingManagerFragment", "com.ss.android.ugc.aweme.setting.serverpush.ui.PushSettingManagerFragment", "notificationShowEvent", "(Z)V", "0");
        if (num != null) {
            this.R = num;
        }
        if (((Number) IMFriendsPushSettingType.LIZ.getValue()).intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (zLIZJ) {
                Integer num2 = this.R;
                if (num2 != null && num2.intValue() != 0) {
                    string = "仅互关朋友";
                } else {
                    string = getString(R.string.__res_0x7f117277);
                }
            } else {
                string = getString(R.string.__res_0x7f117276);
            }
        } else if (zLIZJ) {
            string = getString(R.string.__res_0x7f117277);
        } else {
            string = getString(R.string.__res_0x7f117276);
        }
        this.d.setRightText(string);
    }

    @Override // X.C0W5M
    public final void onSuccess(PushSettings pushSettings) {
        boolean z = true;
        if (pushSettings.LLIIL() == 1 && !C112O.LIZJ.getDisableProfileVisitor() && C19512111Fk.LIZIZ.showProfileVisitorSwitch(AccountProxyService.userService().getCurUser(), true)) {
            this.k.setVisibility(0);
        }
        if (pushSettings.LJJLIIIJLLLLLLLZ() == 1 && !C112O.LIZJ.getDisableBrowserRecord() && C114G.LIZIZ.LJII()) {
            this.e.setVisibility(0);
        }
        zV(Integer.valueOf(pushSettings.W6));
        xV(this.e, pushSettings.p());
        xV(this.f, pushSettings.LJLLL());
        xV(this.u, pushSettings.W6);
        xV(this.g, pushSettings.LJLJLLL());
        xV(this.h, pushSettings.LLJILJILJ());
        xV(this.j, pushSettings.LLLLLL());
        xV(this.f4213m, pushSettings.LLJIJIL());
        xV(this.k, pushSettings.LLIIIILZ());
        xV(this.n, pushSettings.LLLZL());
        xV(this.o, pushSettings.LLJJ());
        xV(this.p, pushSettings.LLLLIL());
        xV(this.q, pushSettings.LLJL());
        xV(this.z, pushSettings.LLLLIILLL());
        xV(this.B, pushSettings.LLZZ());
        xV(this.C, pushSettings.LLZLLLL());
        xV(this.H, pushSettings.LLJILJIL());
        C2397141Ilx.LIZIZ.LJJIII().LJII(pushSettings.LLJILJIL());
        NotificationManager.LIZ().LJJJI(Integer.valueOf(pushSettings.LLZLLLL()));
        xV(this.s, pushSettings.LLLLZ());
        NotificationManager.LIZ().LJIL(Integer.valueOf(pushSettings.LLLLIILLL()));
        xV(this.r, pushSettings.LLJJL());
        NotificationManager.LIZ().LJJIJIIJI(Integer.valueOf(pushSettings.LLJJL()));
        if (IMProxy.get().getExperimentService().LJJJJZ()) {
            xV(this.l, pushSettings.LLLLLZ());
            NotificationManager.LIZ().LJIIJJI(Integer.valueOf(pushSettings.LLLLLZ()));
        }
        NotificationManager.LIZ().LJJJJIZL(Integer.valueOf(pushSettings.LLJJ()));
        if (pushSettings.LLZLLIL().intValue() == 1) {
            z = false;
        }
        String uid = AccountProxyService.userService().getCurUser().getUid();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("shake_settings, enter PushSettingManagerFragment, setShakeSettingStatus with remote value");
        sb.append(z);
        ALog.i("f2f_shake", StringBuilderCache.release(sb));
        C1465205hf.LIZLLL.LIZLLL(pushSettings.LLZLLIL(), uid);
        xV(this.f4211J, pushSettings.LLILZIL());
        if (pushSettings.LLII() == 0) {
            this.D.setVisibility(8);
        }
        xV(this.D, pushSettings.LLJJI());
        Lazy lazy = ImVoipPushInNoticeSettings.LIZ;
        if (!PlatformAbility.LIZIZ.getAccount().LJI() && ((Boolean) ImVoipPushInNoticeSettings.LIZ.getValue()).booleanValue()) {
            xV(this.E, pushSettings.LLJZIJLIL());
        }
        xV(this.F, pushSettings.m());
        xV(this.G, pushSettings.LLLZIIL());
        NotificationManager.LIZ().LJIILL(Integer.valueOf(pushSettings.LLJJI()));
    }

    public final void xV(CommonItemView commonItemView, int i) {
        boolean z = true;
        if (i != 1) {
            z = false;
        }
        commonItemView.setChecked(z);
    }

    public final void vV(CommonItemView commonItemView, String str) {
        commonItemView.setTag(str);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView, new ACListenerS39S0300000_42(this, commonItemView, 6));
        ((ArrayList) this.M).add(commonItemView);
    }

    public final void wV(CommonItemView commonItemView, float f) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commonItemView, R.id.right_switch);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setAlpha(f);
        }
        if (commonItemView != null) {
            commonItemView.setAlpha(f);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        CommonItemView commonItemView;
        this.mUnBinder = new PushSettingManagerFragment_ViewBinding(this, view);
        super.onViewCreated(view, bundle);
        this.c.setText(R.string.__res_0x7f117d8e);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.d, new ACListenerS40S0100000_2(this, 3761));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f4214t, new ACListenerS40S0100000_2(this, 3762));
        zV(null);
        if (((Number) IMFriendsPushSettingType.LIZ.getValue()).intValue() == 1 && (commonItemView = this.u) != null) {
            commonItemView.setVisibility(0);
            C13332053n c13332053nLJIIJJI = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getExperimentService().LJIIJJI();
            if (c13332053nLJIIJJI != null) {
                this.u.setLeftText(c13332053nLJIIJJI.LIZLLL());
            }
        }
        CommonItemView commonItemView2 = this.u;
        if (commonItemView2 != null) {
            vV(commonItemView2, "social_friend_only_push");
        }
        vV(this.e, "view_history_push");
        vV(this.f, "digg_push");
        vV(this.g, "comment_push");
        vV(this.h, "follow_push");
        vV(this.j, "mention_push");
        vV(this.f4213m, "follow_new_video_push");
        C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
        if (c19512111Fk.showProfileVisitorSwitch(AccountProxyService.userService().getCurUser(), true)) {
            vV(this.k, "profile_visitor_push");
        } else {
            this.k.setVisibility(8);
        }
        vV(this.n, "recommend_video_push");
        vV(this.o, "friend_new_video_inapp_push");
        vV(this.p, "live_push");
        vV(this.q, "im_push");
        vV(this.z, "live_inner_push");
        vV(this.B, "pigeon_kefu_outside_push");
        vV(this.C, "pigeon_kefu_inside_push");
        vV(this.H, "follow_tab_yellow_point");
        vV(this.s, "other_channel");
        if (IMProxy.get().getExperimentService().LJJJJZ()) {
            vV(this.l, "notice_inapp_push");
        } else {
            this.l.setVisibility(8);
        }
        CommonItemView commonItemView3 = this.q;
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        commonItemView3.setLeftText(appContextManager.getApplicationContext().getResources().getString(R.string.__res_0x7f1146f7));
        this.p.setLeftText(appContextManager.getApplicationContext().getResources().getString(R.string.__res_0x7f1112f2));
        vV(this.r, "im_inner_push");
        this.r.setVisibility(0);
        if (appContextManager.getClientType() == 5) {
            if (this.N == null) {
                this.N = C725902li.LIZIZ.LIZ();
            }
            List<String> list = this.N;
            if (list != null) {
                C20633915hu.LIZ(list, this.A);
                this.v.setVisibility(8);
                this.w.setVisibility(8);
                this.x.setVisibility(8);
            }
        }
        if (IMProxy.get().isImReduction()) {
            this.v.setVisibility(8);
            this.q.setVisibility(8);
            this.r.setVisibility(8);
        }
        AnonymousClass1164 anonymousClass1164 = AnonymousClass1164.LIZIZ;
        if (!anonymousClass1164.LJIILLIIL().LIZ() || C112O.LIZJ.getDisableBrowserRecord() || !C114G.LIZIZ.LJII()) {
            this.e.setVisibility(8);
        }
        if (!anonymousClass1164.LJJIFFI().LIZLLL() || C112O.LIZJ.getDisableProfileVisitor() || !c19512111Fk.showProfileVisitorSwitch(AccountProxyService.userService().getCurUser(), true)) {
            this.k.setVisibility(8);
        }
        vV(this.f4211J, "familiar_tab_yellow_point");
        if (IMExternalMessageSplitService.createIIMMessageSplitServicebyMonsterPlugin(false).isImPageSplitToFamiliar()) {
            this.f4211J.setLeftText(getText(R.string.__res_0x7f117c78));
        }
        if (this.f4211J.getVisibility() == 8 && this.H.getVisibility() == 8) {
            this.I.setVisibility(8);
        } else {
            this.I.setVisibility(0);
            TextView txtLeft = this.I.getTxtLeft();
            String strLIZ = C1078810e4S.LIZIZ.LIZ();
            if (strLIZ == null) {
                strLIZ = "未读数字和圆点";
            }
            txtLeft.setText(strLIZ);
        }
        if ((appContextManager.isDouyinLite() && ((PushSettingFriendOnlinePushConfig) PushSettingFriendOnlinePushSettings.LIZIZ.getValue()).getAwemeLiteEnable()) || (!appContextManager.isDouyinLite() && ((PushSettingFriendOnlinePushConfig) PushSettingFriendOnlinePushSettings.LIZIZ.getValue()).getAwemeEnable())) {
            this.D.setVisibility(0);
            vV(this.D, "friend_online_push");
        }
        Lazy lazy = ImVoipPushInNoticeSettings.LIZ;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (!platformAbility.getAccount().LJI() && ((Boolean) ImVoipPushInNoticeSettings.LIZ.getValue()).booleanValue()) {
            if (platformAbility.getAccount().LJI()) {
                this.v.getTxtLeft().setText(getString(R.string.__res_0x7f117ee3));
            } else {
                this.v.getTxtLeft().setText(getString(R.string.__res_0x7f1146f6));
            }
            this.E.setVisibility(0);
            vV(this.E, "im_voip_push");
        }
        this.F.setVisibility(0);
        this.G.setVisibility(0);
        vV(this.F, "user_rec_push");
        vV(this.G, "rec_push");
        C0W5K c0w5k = new C0W5K();
        this.L = c0w5k;
        c0w5k.LJJ(this);
        this.L.sendRequest(new Object[0]);
        if (!ABManager.getInstance().getBooleanValue(true, "enable_other_push_settings", 31744, false)) {
            this.y.setVisibility(8);
            this.s.setVisibility(8);
        } else {
            this.y.setVisibility(0);
            this.s.setVisibility(0);
        }
        this.o.setVisibility(0);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d32e4, viewGroup, false);
        this.f4212O = getArguments().getString("push_to_item");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
