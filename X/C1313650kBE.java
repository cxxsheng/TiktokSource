package X;

import X.C0XNL;
import X.C1313710kBK;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.titlebar.ButtonTitleBar;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.interfaces.TeenCommonSettings;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.api.TeenTimeLockUpdateResp;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.api.TeenageModeApi;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.presenter.TeenagerModePresenter;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.utils.TeenModeSpHelper;
import com.ss.android.ugc.aweme.compliance.protection.timelock.ui.fragment.TimeLockSelectFragment;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS7S0111000_28;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kBE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1313650kBE extends AmeBaseFragment implements InterfaceC1313670kBG, InterfaceC1229004kf {
    public Map<Integer, View> c = new LinkedHashMap();
    public String d;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/compliance/protection/timelock/ui/fragment/TimeLockGuardianSetTimeFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TimeLockGuardianSetTimeFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
    }

    @Override // X.InterfaceC1313670kBG
    public final void onFailed() {
        ((DmtStatusView) _$_findCachedViewById(R.id.evk)).showError();
    }

    @Override // X.InterfaceC1313670kBG
    public final void onSuccess() {
        ((DmtStatusView) _$_findCachedViewById(R.id.evk)).reset();
        vV();
    }

    public final void vV() {
        AbstractC10862046n abstractC10862046n = (AbstractC10862046n) _$_findCachedViewById(R.id.evt);
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        Context applicationContext = appContextManager.getApplicationContext();
        TeenCommonSettings teenCommonSettings = C1313710kBK.LIZ;
        abstractC10862046n.setRightTxt(applicationContext.getString(R.string.__res_0x7f118b85, Integer.valueOf(C1313710kBK.LIZ.getTimeForWeekday())));
        ((AbstractC10862046n) _$_findCachedViewById(R.id.evu)).setRightTxt(appContextManager.getApplicationContext().getString(R.string.__res_0x7f118b85, Integer.valueOf(C1313710kBK.LIZ.getTimeForWeekend())));
    }

    public final View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void uV(boolean z) {
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager != null) {
            TimeLockSelectFragment timeLockSelectFragment = new TimeLockSelectFragment();
            Bundle bundle = new Bundle();
            bundle.putBoolean("is_weekend", z);
            timeLockSelectFragment.setArguments(bundle);
            timeLockSelectFragment.setOnTimeChangeListener(this);
            timeLockSelectFragment.show(fragmentManager, "timeSelect");
        }
        HashMap map = new HashMap();
        if (z) {
            map.put("entrance", "weekend");
        } else {
            map.put("entrance", "weekday");
        }
        map.put("is_teen_mode", ProfileManager.VERSION);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_time_limit_adjust_entrance_click", map, "com.ss.android.ugc.aweme.compliance.protection.timelock.ui.fragment.TimeLockGuardianSetTimeFragment", "com.ss.android.ugc.aweme.compliance.protection.timelock.ui.fragment.TimeLockGuardianSetTimeFragment", "gotoSetTime", "(Z)V", "0");
    }

    @Override // X.InterfaceC1229004kf
    public final void jk(int i, boolean z) {
        final int timeForWeekday = C1313710kBK.LIZ.getTimeForWeekday();
        final int timeForWeekend = C1313710kBK.LIZ.getTimeForWeekend();
        if (z) {
            timeForWeekend = i;
        } else {
            timeForWeekday = i;
        }
        String str = this.d;
        if (str == null) {
            str = "";
        }
        final ALambdaS7S0111000_28 aLambdaS7S0111000_28 = new ALambdaS7S0111000_28(this, z, i, 0);
        TeenageModeApi.LIZ.getClass();
        C1314950kDK.LIZ().updateTeenTimeLockSettings(timeForWeekday, timeForWeekend, C1315200kDj.LIZ(str)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<TeenTimeLockUpdateResp>() { // from class: X.0kBJ
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable disposable) {
                Intrinsics.checkNotNullParameter(disposable, "disposable");
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("update teen mode common settings error: ");
                sb.append(t2.getMessage());
                ALog.i("TeenageSettingManager", StringBuilderCache.release(sb));
                Function1<Boolean, Unit> function1 = aLambdaS7S0111000_28;
                if (function1 != null) {
                    function1.invoke(Boolean.FALSE);
                }
            }

            @Override // io.reactivex.Observer
            public final void onNext(TeenTimeLockUpdateResp teenTimeLockUpdateResp) {
                TeenTimeLockUpdateResp resp = teenTimeLockUpdateResp;
                Intrinsics.checkNotNullParameter(resp, "resp");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("update teen mode common settings success: ");
                sb.append(resp);
                ALog.i("TeenageSettingManager", StringBuilderCache.release(sb));
                if (resp.status_code == 0) {
                    TeenCommonSettings teenCommonSettings = new TeenCommonSettings();
                    teenCommonSettings.setTimeForWeekday(timeForWeekday);
                    teenCommonSettings.setTimeForWeekend(timeForWeekend);
                    teenCommonSettings.setUseLocalTimeZone(TeenModeSpHelper.LIZ().getBoolean("teen_use_local_time_zone", false));
                    TeenCommonSettings teenCommonSettings2 = C1313710kBK.LIZ;
                    C1313710kBK.LIZ(teenCommonSettings);
                    Function1<Boolean, Unit> function1 = aLambdaS7S0111000_28;
                    if (function1 != null) {
                        function1.invoke(Boolean.TRUE);
                        return;
                    }
                    return;
                }
                Function1<Boolean, Unit> function12 = aLambdaS7S0111000_28;
                if (function12 == null) {
                    return;
                }
                function12.invoke(Boolean.FALSE);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        String string;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ((DmtStatusView) _$_findCachedViewById(R.id.evk)).showLoading();
        ButtonTitleBar buttonTitleBar = (ButtonTitleBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zub);
        C837180Wm1.LIZ(buttonTitleBar);
        buttonTitleBar.setOnTitleBarClickListener(new InterfaceC817150Vuo() { // from class: X.0kBB
            @Override // X.InterfaceC817150Vuo
            public final void onEndBtnClick(View view2) {
            }

            @Override // X.InterfaceC817150Vuo
            public final void onBackClick(View view2) {
                FragmentActivity activity = this.a.getActivity();
                if (activity != null) {
                    activity.onBackPressed();
                }
            }
        });
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getActivity());
        builder.title(R.string.__res_0x7f11b48d);
        builder.LIZLLL(R.drawable.__res_0x7f0840bf);
        builder.desc(R.string.__res_0x7f11b489);
        builder.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.compliance.protection.timelock.ui.fragment.TimeLockGuardianSetTimeFragment$initView$errorStatus$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, TimeLockGuardianSetTimeFragment$initView$errorStatus$1.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(TimeLockGuardianSetTimeFragment$initView$errorStatus$1 timeLockGuardianSetTimeFragment$initView$errorStatus$1, View view2) {
                timeLockGuardianSetTimeFragment$initView$errorStatus$1.getClass();
                TeenCommonSettings teenCommonSettings = C1313710kBK.LIZ;
                String simpleName = null;
                C1313710kBK.LIZIZ(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.compliance.protection.timelock.ui.fragment.TimeLockGuardianSetTimeFragment$initView$errorStatus$1.1
                    @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                    public final int triggerType() {
                        return 1;
                    }
                }, null, timeLockGuardianSetTimeFragment$initView$errorStatus$1.a, 2);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(timeLockGuardianSetTimeFragment$initView$errorStatus$1.toString());
                        sb.append(',');
                        if (view2 != null) {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.tim6.ui.fra.TimeLockGuardianSetTimeFragment$initView$errorStatus$1", "com_ss_android_ugc_aweme_compliance_protection_timelock_ui_fragment_TimeLockGuardianSetTimeFragment$initView$errorStatus$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(dmtDefaultStatusBuild, "build(...)");
        String string2 = null;
        DmtDefaultView dmtDefaultView = new DmtDefaultView(getContext(), null);
        dmtDefaultView.setStatus(dmtDefaultStatusBuild);
        DmtStatusView dmtStatusView = (DmtStatusView) _$_findCachedViewById(R.id.evk);
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getActivity());
        builderCreateDefaultBuilder.setErrorView(dmtDefaultView);
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.evt), new ACListenerS40S0100000_2(this, 1807));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.evu), new ACListenerS40S0100000_2(this, 1808));
        vV();
        new TeenagerModePresenter();
        TeenCommonSettings teenCommonSettings = C1313710kBK.LIZ;
        C1313710kBK.LIZIZ(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.compliance.protection.timelock.ui.fragment.TimeLockGuardianSetTimeFragment$initPresenter$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 1;
            }
        }, null, this, 2);
        Bundle arguments = getArguments();
        if (arguments != null) {
            string = arguments.getString("time_lock_password");
        } else {
            string = null;
        }
        this.d = string;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            string2 = arguments2.getString("enter_from");
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("is_teen_mode", ProfileManager.VERSION);
        eventMapBuilderNewBuilder.appendParam("enter_from", string2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_time_limit_setting_page_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.compliance.protection.timelock.ui.fragment.TimeLockGuardianSetTimeFragment", "com.ss.android.ugc.aweme.compliance.protection.timelock.ui.fragment.TimeLockGuardianSetTimeFragment", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "0");
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0a5a, viewGroup, false);
    }
}
