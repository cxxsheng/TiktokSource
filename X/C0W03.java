package X;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.titlebar.ButtonTitleBar;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.newmedia.data.AppBaseUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W03, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W03 extends AmeBaseFragment implements View.OnClickListener, InterfaceC817150Vuo, C0W5X {
    public Map<Integer, View> c = new LinkedHashMap();
    public PrivacySettingViewModel d;

    @Override // X.C0W5X
    public final boolean S() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/setting/ui/PhoneProtectFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PhoneProtectFragment";
    }

    @Override // X.InterfaceC817150Vuo
    public final void onEndBtnClick(View view) {
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        InterfaceC820910W2c interfaceC820910W2c;
        CompositeDisposable compositeDisposable;
        super.onDestroy();
        PrivacySettingViewModel privacySettingViewModel = this.d;
        if (privacySettingViewModel != null && (compositeDisposable = privacySettingViewModel.a) != null) {
            compositeDisposable.clear();
        }
        PrivacySettingViewModel privacySettingViewModel2 = this.d;
        if (privacySettingViewModel2 != null && (interfaceC820910W2c = privacySettingViewModel2.c) != null) {
            interfaceC820910W2c.LIZJ();
        }
    }

    @Override // X.InterfaceC817150Vuo
    public final void onBackClick(View view) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            uV(this, view);
        } else {
            OperateMonitor.onClick(view, C0W03.class.getName());
            uV(this, view);
        }
    }

    @Override // X.C0W5X
    public final void onFailed(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        DmtToast.makeNeutralToast(getContext(), getString(R.string.__res_0x7f116bbd)).show();
    }

    @Override // X.C0W5X
    public final void onSuccess(PushSettings settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        if (this.d != null) {
            PrivacySettingViewModel.L.getValue().setValue(Integer.valueOf(settings.LLLLLZL()));
        }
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

    public final void vV(String str, String str2) {
        Intent intent = new Intent();
        intent.setData(Uri.parse(str));
        AppBaseUtils.LIZJ(getContext(), intent);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_TITLE, str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ecom_order_protect_phone_number_FAQ_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.PhoneProtectFragment", "com.ss.android.ugc.aweme.setting.ui.PhoneProtectFragment", "openTargetSchema", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void uV(C0W03 c0w03, View view) {
        CharSequence textLeft;
        Integer numValueOf;
        CommonItemView commonItemView;
        c0w03.getClass();
        String simpleName = null;
        if (!(view instanceof CommonItemView) || (commonItemView = (CommonItemView) view) == null || (textLeft = commonItemView.getTextLeft()) == null) {
            textLeft = "";
        }
        String string = textLeft.toString();
        if (view != null && (numValueOf = Integer.valueOf(view.getId())) != null) {
            if (numValueOf.intValue() == R.id.mf_) {
                c0w03.vV("https://lf-ecom-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/ecom/mix/offline/mix_page/index.html?__live_platform__=webcast&_pia_=1&allowMediaAutoPlay=1&disable_host_jsb_method=1&disable_thread_spread=1&enter_from=privacysettings&hide_nav_bar=1&hide_system_video_poster=1&id=7299370890725163290&origin_type=privacysettings&pia_mixrender=1&should_full_screen=1&trans_status_bar=1&ttwebview_extension_mixrender=1&web_bg_color=%23ffffffff", string);
            } else if (numValueOf.intValue() == R.id.mf__res_0x7f0a5425) {
                c0w03.vV("https://lf-ecom-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/ecom/mix/offline/mix_page/index.html?__live_platform__=webcast&_pia_=1&allowMediaAutoPlay=1&disable_host_jsb_method=1&disable_thread_spread=1&enter_from=privacysettings&hide_nav_bar=1&hide_system_video_poster=1&id=7299375733330149682&origin_type=privacysettings&pia_mixrender=1&should_full_screen=1&trans_status_bar=1&ttwebview_extension_mixrender=1&web_bg_color=%23F5F6F9", string);
            } else if (numValueOf.intValue() == R.id.l_x_res_0x7f0a52ff) {
                c0w03.vV("https://lf-ecom-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/ecom/mix/offline/mix_page/index.html?__live_platform__=webcast&_pia_=1&allowMediaAutoPlay=1&disable_host_jsb_method=1&disable_thread_spread=1&enter_from=privacysettings&hide_nav_bar=1&hide_system_video_poster=1&id=7299376436043841842&origin_type=privacysettings&pia_mixrender=1&should_full_screen=1&trans_status_bar=1&ttwebview_extension_mixrender=1&web_bg_color=%23F5F6F9", string);
            } else if (numValueOf.intValue() == R.id.l_o) {
                c0w03.vV("https://lf-ecom-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/ecom/mix/offline/mix_page/index.html?__live_platform__=webcast&_pia_=1&allowMediaAutoPlay=1&disable_host_jsb_method=1&disable_thread_spread=1&enter_from=privacysettings&hide_nav_bar=1&hide_system_video_poster=1&id=7299377041105748275&origin_type=privacysettings&pia_mixrender=1&should_full_screen=1&trans_status_bar=1&ttwebview_extension_mixrender=1&web_bg_color=%23F5F6F9", string);
            } else if (numValueOf.intValue() == R.id.l_y_res_0x7f0a5300) {
                c0w03.vV("https://lf-ecom-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/ecom/mix/offline/mix_page/index.html?__live_platform__=webcast&_pia_=1&allowMediaAutoPlay=1&disable_host_jsb_method=1&disable_thread_spread=1&enter_from=privacysettings&hide_nav_bar=1&hide_system_video_poster=1&id=7299377433923617061&origin_type=privacysettings&pia_mixrender=1&should_full_screen=1&trans_status_bar=1&ttwebview_extension_mixrender=1&web_bg_color=%23F5F6F9", string);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c0w03.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.PhoneProtectFragment", "com_ss_android_ugc_aweme_setting_ui_PhoneProtectFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        ButtonTitleBar buttonTitleBar;
        View view_$_findCachedViewById;
        AbstractC817160Vup abstractC817160Vup;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Lazy<MutableLiveData<Integer>> lazy = PrivacySettingViewModel.i;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        PrivacySettingViewModel privacySettingViewModelLIZ = C0W02.LIZ(fragmentActivityRequireActivity);
        this.d = privacySettingViewModelLIZ;
        if (privacySettingViewModelLIZ != null) {
            FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
            privacySettingViewModelLIZ.Yk1(fragmentActivityRequireActivity2);
        }
        C2397761Imx.LIZIZ.getPushSettingsManager().LIZLLL(this, false, false, "");
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.s_s_res_0x7f0a7f15);
        if ((view_$_findCachedViewById2 instanceof ButtonTitleBar) && (abstractC817160Vup = (AbstractC817160Vup) view_$_findCachedViewById2) != null) {
            abstractC817160Vup.setTitle(R.string.__res_0x7f117e5d);
        }
        C0W0S c0w0s = C0W0S.LIZ;
        CommonItemView commonItemView = (CommonItemView) _$_findCachedViewById(R.id.maz);
        FragmentActivity activity = getActivity();
        c0w0s.getClass();
        C0W06 c0w06LIZ = C0W0S.LIZ("key_phone_number_protect", commonItemView, activity);
        if (c0w06LIZ != null && (view_$_findCachedViewById = _$_findCachedViewById(R.id.maz)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, c0w06LIZ);
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.s_s_res_0x7f0a7f15);
        if ((view_$_findCachedViewById3 instanceof ButtonTitleBar) && (buttonTitleBar = (ButtonTitleBar) view_$_findCachedViewById3) != null) {
            buttonTitleBar.setOnTitleBarClickListener(this);
        }
        View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.mf_);
        if (view_$_findCachedViewById4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById4, this);
        }
        View view_$_findCachedViewById5 = _$_findCachedViewById(R.id.mf__res_0x7f0a5425);
        if (view_$_findCachedViewById5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById5, this);
        }
        View view_$_findCachedViewById6 = _$_findCachedViewById(R.id.l_x_res_0x7f0a52ff);
        if (view_$_findCachedViewById6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById6, this);
        }
        View view_$_findCachedViewById7 = _$_findCachedViewById(R.id.l_o);
        if (view_$_findCachedViewById7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById7, this);
        }
        View view_$_findCachedViewById8 = _$_findCachedViewById(R.id.l_y_res_0x7f0a5300);
        if (view_$_findCachedViewById8 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById8, this);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d32e2, viewGroup, false);
    }
}
