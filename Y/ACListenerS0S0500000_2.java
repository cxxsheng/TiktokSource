package Y;

import X.AbstractC2228708hW;
import X.C0VSS;
import X.C0W5K;
import X.C0W6I;
import X.C0XNL;
import X.C714580Rtl;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modules.AddWatchLaterPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* loaded from: classes23.dex */
public class ACListenerS0S0500000_2 implements View.OnClickListener {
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
        }
    }

    public static final void onClick$0(ACListenerS0S0500000_2 aCListenerS0S0500000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS0S0500000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S0500000_2.class.getName());
            LIZ$0(aCListenerS0S0500000_2, view);
        }
    }

    public static final void onClick$1(ACListenerS0S0500000_2 aCListenerS0S0500000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS0S0500000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S0500000_2.class.getName());
            LIZ$1(aCListenerS0S0500000_2, view);
        }
    }

    public static void LIZ$0(ACListenerS0S0500000_2 aCListenerS0S0500000_2, View view) {
        String simpleName;
        aCListenerS0S0500000_2.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            if (!AccountProxyService.userService().isLogin()) {
                C0VSS c0vss = new C0VSS();
                c0vss.LIZ.putString("group_id", ((Aweme) aCListenerS0S0500000_2.l0).getAid());
                Bundle bundle = c0vss.LIZ;
                final Context context = (Context) aCListenerS0S0500000_2.l1;
                String str = ((LandscapeActivityVM) aCListenerS0S0500000_2.l2).g1;
                final AddWatchLaterPresenter addWatchLaterPresenter = (AddWatchLaterPresenter) aCListenerS0S0500000_2.l3;
                final Aweme aweme = (Aweme) aCListenerS0S0500000_2.l0;
                final AbstractC2228708hW abstractC2228708hW = (AbstractC2228708hW) aCListenerS0S0500000_2.l4;
                AccountProxyService.showLogin(context, str, "long_press", bundle, new AccountProxyService.OnLoginCallback() { // from class: X.05Ok
                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final /* synthetic */ void onResultCancelled(Bundle bundle2) {
                        AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle2);
                    }

                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultOK() {
                        addWatchLaterPresenter.T(aweme, context, abstractC2228708hW);
                    }
                });
            } else {
                ((AddWatchLaterPresenter) aCListenerS0S0500000_2.l3).T((Aweme) aCListenerS0S0500000_2.l0, (Context) aCListenerS0S0500000_2.l1, (AbstractC2228708hW) aCListenerS0S0500000_2.l4);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S0500000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon.lan.hom.new5.uim.pa.mor.mod1.AddWatchLaterPresenter$onBind$1", "com_ss_android_ugc_aweme_longervideo_landscape_home_newui_uimodule_panel_more_modules_AddWatchLaterPresenter$onBind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS0S0500000_2 aCListenerS0S0500000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS0S0500000_2.l0)) {
            ((CommonItemView) aCListenerS0S0500000_2.l1).setChecked(!r1.LJIIIZ());
            C0W6I c0w6i = (C0W6I) aCListenerS0S0500000_2.l2;
            if (c0w6i != null) {
                c0w6i.sendRequest(String.valueOf(((C714580Rtl) aCListenerS0S0500000_2.l3).LIZIZ()), Integer.valueOf(((CommonItemView) aCListenerS0S0500000_2.l1).LJIIIZ() ? 1 : 0));
            }
            C0W5K c0w5k = (C0W5K) aCListenerS0S0500000_2.l4;
            if (c0w5k != null) {
                c0w5k.sendRequest(new Object[0]);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S0500000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ser6.sub1.PushSettingHelper$processItemDynamic$lambda$11$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_setting_serverpush_subpage_PushSettingHelper$processItemDynamic$lambda$11$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS0S0500000_2(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
        this.l4 = obj5;
    }
}
