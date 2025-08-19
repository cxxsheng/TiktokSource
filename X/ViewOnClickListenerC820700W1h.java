package X;

import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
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
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.ab.EnterPriseTitleConfig;
import com.ss.android.ugc.aweme.setting.ab.PrivacyEnterpriseTitleSetting;
import com.ss.android.ugc.aweme.setting.ab.TitleConfig;
import com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS123S0101000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W1h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class ViewOnClickListenerC820700W1h extends AmeBaseFragment implements View.OnClickListener, InterfaceC817150Vuo {
    public Map<Integer, View> c = new LinkedHashMap();
    public int d;
    public int e;
    public boolean f;
    public boolean g;
    public PrivacySettingViewModel h;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/setting/ui/PrivacyEnterpriseStatusFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PrivacyEnterpriseStatusFragment";
    }

    @Override // X.InterfaceC817150Vuo
    public final void onEndBtnClick(View view) {
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
    }

    public final void wV() {
        CommonItemView commonItemView;
        Boolean boolValueOf;
        if (this.e != 0) {
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.l_x_res_0x7f0a529f);
            if (view_$_findCachedViewById != null) {
                view_$_findCachedViewById.setVisibility(0);
            }
            int i = this.e;
            if (i == 1) {
                CommonItemView commonItemView2 = (CommonItemView) _$_findCachedViewById(R.id.l_x_res_0x7f0a529f);
                if (commonItemView2 != null) {
                    commonItemView2.setChecked(true);
                }
            } else if (i == 2 && (commonItemView = (CommonItemView) _$_findCachedViewById(R.id.l_x_res_0x7f0a529f)) != null) {
                commonItemView.setChecked(false);
            }
            View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.l_x_res_0x7f0a529f);
            CommonItemView commonItemView3 = (CommonItemView) _$_findCachedViewById(R.id.l_x_res_0x7f0a529f);
            CommonItemView commonItemView4 = (CommonItemView) _$_findCachedViewById(R.id.l_x_res_0x7f0a529f);
            if (commonItemView4 != null) {
                boolValueOf = Boolean.valueOf(commonItemView4.LJIIIZ());
            } else {
                boolValueOf = null;
            }
            String strVV = vV(commonItemView3, boolValueOf);
            if (view_$_findCachedViewById2 != null && !TextUtils.isEmpty(strVV)) {
                C0HHR.LJ(view_$_findCachedViewById2, new C0X4F(strVV));
            }
            TitleConfig recentConfig = ((EnterPriseTitleConfig) PrivacyEnterpriseTitleSetting.LIZIZ.getValue()).getRecentConfig();
            if (recentConfig != null) {
                CommonItemView commonItemView5 = (CommonItemView) _$_findCachedViewById(R.id.l_x_res_0x7f0a529f);
                if (commonItemView5 != null) {
                    commonItemView5.setLeftText(recentConfig.getTitle());
                }
                CommonItemView commonItemView6 = (CommonItemView) _$_findCachedViewById(R.id.l_x_res_0x7f0a529f);
                if (commonItemView6 != null) {
                    commonItemView6.setDesc(recentConfig.getSubTitle());
                    return;
                }
                return;
            }
            return;
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.l_x_res_0x7f0a529f);
        if (view_$_findCachedViewById3 == null) {
            return;
        }
        view_$_findCachedViewById3.setVisibility(8);
    }

    public final void xV() {
        CommonItemView commonItemView;
        Boolean boolValueOf;
        if (this.d != 0) {
            IMProxy.get().getExperimentService().LJJIIZI();
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.l_u);
            if (view_$_findCachedViewById != null) {
                view_$_findCachedViewById.setVisibility(0);
            }
            int i = this.d;
            if (i == 1) {
                CommonItemView commonItemView2 = (CommonItemView) _$_findCachedViewById(R.id.l_u);
                if (commonItemView2 != null) {
                    commonItemView2.setChecked(true);
                }
            } else if (i == 2 && (commonItemView = (CommonItemView) _$_findCachedViewById(R.id.l_u)) != null) {
                commonItemView.setChecked(false);
            }
            View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.l_u);
            CommonItemView commonItemView3 = (CommonItemView) _$_findCachedViewById(R.id.l_u);
            CommonItemView commonItemView4 = (CommonItemView) _$_findCachedViewById(R.id.l_u);
            if (commonItemView4 != null) {
                boolValueOf = Boolean.valueOf(commonItemView4.LJIIIZ());
            } else {
                boolValueOf = null;
            }
            String strVV = vV(commonItemView3, boolValueOf);
            if (view_$_findCachedViewById2 != null && !TextUtils.isEmpty(strVV)) {
                C0HHR.LJ(view_$_findCachedViewById2, new C0X4F(strVV));
            }
            TitleConfig activeConfig = ((EnterPriseTitleConfig) PrivacyEnterpriseTitleSetting.LIZIZ.getValue()).getActiveConfig();
            if (activeConfig != null) {
                CommonItemView commonItemView5 = (CommonItemView) _$_findCachedViewById(R.id.l_u);
                if (commonItemView5 != null) {
                    commonItemView5.setLeftText(activeConfig.getTitle());
                }
                CommonItemView commonItemView6 = (CommonItemView) _$_findCachedViewById(R.id.l_u);
                if (commonItemView6 != null) {
                    commonItemView6.setDesc(activeConfig.getSubTitle());
                    return;
                }
                return;
            }
            return;
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.l_u);
        if (view_$_findCachedViewById3 == null) {
            return;
        }
        view_$_findCachedViewById3.setVisibility(8);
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
            OperateMonitor.onClick(view, ViewOnClickListenerC820700W1h.class.getName());
            uV(this, view);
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

    public static String vV(CommonItemView commonItemView, Boolean bool) {
        String str;
        if (commonItemView != null && bool != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (!TextUtils.isEmpty(commonItemView.getTvwLeft().getText())) {
                spannableStringBuilder.append(commonItemView.getTvwLeft().getText());
            }
            if (bool.booleanValue()) {
                str = "已开启";
            } else {
                str = "已关闭";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(' ');
            sb.append(str);
            spannableStringBuilder.append((CharSequence) StringBuilderCache.release(sb));
            spannableStringBuilder.append((CharSequence) " 开关");
            String string = spannableStringBuilder.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        return "";
    }

    public static void uV(ViewOnClickListenerC820700W1h viewOnClickListenerC820700W1h, View view) {
        int i;
        viewOnClickListenerC820700W1h.getClass();
        String simpleName = null;
        if (view != null) {
            Integer numValueOf = Integer.valueOf(view.getId());
            int i2 = 2;
            if (numValueOf != null) {
                if (numValueOf.intValue() == R.id.l_u) {
                    int i3 = viewOnClickListenerC820700W1h.d;
                    if (i3 != 0 && !viewOnClickListenerC820700W1h.f) {
                        viewOnClickListenerC820700W1h.f = true;
                        if (i3 != 1) {
                            i2 = 1;
                        }
                        PrivacySettingViewModel privacySettingViewModel = viewOnClickListenerC820700W1h.h;
                        if (privacySettingViewModel != null) {
                            privacySettingViewModel.al1(i2, "enterprise_active", new ALambdaS123S0101000_19(viewOnClickListenerC820700W1h, i2, 7));
                        }
                    }
                } else if (numValueOf.intValue() == R.id.l_x_res_0x7f0a529f && (i = viewOnClickListenerC820700W1h.e) != 0 && !viewOnClickListenerC820700W1h.g) {
                    viewOnClickListenerC820700W1h.g = true;
                    if (i != 1) {
                        i2 = 1;
                    }
                    PrivacySettingViewModel privacySettingViewModel2 = viewOnClickListenerC820700W1h.h;
                    if (privacySettingViewModel2 != null) {
                        privacySettingViewModel2.al1(i2, "consultants_num", new ALambdaS123S0101000_19(viewOnClickListenerC820700W1h, i2, 6));
                    }
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnClickListenerC820700W1h.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.PrivacyEnterpriseStatusFragment", "com_ss_android_ugc_aweme_setting_ui_PrivacyEnterpriseStatusFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        int iIntValue;
        ButtonTitleBar buttonTitleBar;
        AbstractC817160Vup abstractC817160Vup;
        MutableLiveData mutableLiveDataDl1;
        Integer num;
        MutableLiveData mutableLiveDataEl1;
        Integer num2;
        MutableLiveData mutableLiveDataDl12;
        MutableLiveData mutableLiveDataEl12;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Lazy<MutableLiveData<Integer>> lazy = PrivacySettingViewModel.i;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        PrivacySettingViewModel privacySettingViewModelLIZ = C0W02.LIZ(fragmentActivityRequireActivity);
        this.h = privacySettingViewModelLIZ;
        if (privacySettingViewModelLIZ != null && (mutableLiveDataEl12 = PrivacySettingViewModel.el1()) != null) {
            mutableLiveDataEl12.observe(requireActivity(), new C511960Jvj(new ALambdaS903S0100000_19(this, 587)));
        }
        if (this.h != null && (mutableLiveDataDl12 = PrivacySettingViewModel.dl1()) != null) {
            mutableLiveDataDl12.observe(requireActivity(), new C511960Jvj(new ALambdaS903S0100000_19(this, 588)));
        }
        int iIntValue2 = 0;
        if (this.h != null && (mutableLiveDataEl1 = PrivacySettingViewModel.el1()) != null && (num2 = (Integer) mutableLiveDataEl1.getValue()) != null) {
            iIntValue = num2.intValue();
        } else {
            iIntValue = 0;
        }
        this.d = iIntValue;
        if (this.h != null && (mutableLiveDataDl1 = PrivacySettingViewModel.dl1()) != null && (num = (Integer) mutableLiveDataDl1.getValue()) != null) {
            iIntValue2 = num.intValue();
        }
        this.e = iIntValue2;
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.zub);
        if ((view_$_findCachedViewById instanceof ButtonTitleBar) && (abstractC817160Vup = (AbstractC817160Vup) view_$_findCachedViewById) != null) {
            abstractC817160Vup.setTitle(R.string.__res_0x7f117e0f);
        }
        xV();
        wV();
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.zub);
        if ((view_$_findCachedViewById2 instanceof ButtonTitleBar) && (buttonTitleBar = (ButtonTitleBar) view_$_findCachedViewById2) != null) {
            buttonTitleBar.setOnTitleBarClickListener(this);
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.l_u);
        if (view_$_findCachedViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById3, this);
        }
        View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.l_x_res_0x7f0a529f);
        if (view_$_findCachedViewById4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById4, this);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d32c1, viewGroup, false);
    }
}
