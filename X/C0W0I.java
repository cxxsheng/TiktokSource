package X;

import Y.ACListenerS32S0200000_19;
import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.titlebar.ButtonTitleBar;
import com.bytedance.ies.ugc.aha.util.ui.ClickUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.ISettingControlItemDialog;
import com.ss.android.ugc.aweme.setting.ItemData;
import com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W0I, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W0I extends AmeBaseFragment implements View.OnClickListener, InterfaceC817150Vuo {
    public Map<Integer, View> c = new LinkedHashMap();
    public int d = 1;
    public boolean e;
    public PrivacySettingViewModel f;
    public boolean g;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/setting/ui/PrivacyManagerEntertainmentFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PrivacyManagerEntertainmentFragment";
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
        CompositeDisposable compositeDisposable;
        InterfaceC820910W2c interfaceC820910W2c;
        PrivacySettingViewModel privacySettingViewModel = this.f;
        if (privacySettingViewModel != null && (interfaceC820910W2c = privacySettingViewModel.c) != null) {
            interfaceC820910W2c.LIZJ();
        }
        PrivacySettingViewModel privacySettingViewModel2 = this.f;
        if (privacySettingViewModel2 != null && (compositeDisposable = privacySettingViewModel2.a) != null) {
            compositeDisposable.clear();
        }
        super.onDestroy();
    }

    public final void vV() {
        int i = this.d;
        if (i != 1 && i != 2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("entertainment tab status invalid, cur tab statis is ");
            sb.append(this.d);
            CrashlyticsWrapper.log(3, "PrivacyActivity", StringBuilderCache.release(sb));
            return;
        }
        if (i == 1) {
            CommonItemView commonItemView = (CommonItemView) _$_findCachedViewById(R.id.mf5);
            if (commonItemView != null) {
                commonItemView.setRightText(getString(R.string.__res_0x7f117e7a));
                return;
            }
            return;
        }
        CommonItemView commonItemView2 = (CommonItemView) _$_findCachedViewById(R.id.mf5);
        if (commonItemView2 == null) {
            return;
        }
        commonItemView2.setRightText(getString(R.string.__res_0x7f117e77));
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
            OperateMonitor.onClick(view, C0W0I.class.getName());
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

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        int iIntValue;
        ButtonTitleBar buttonTitleBar;
        AbstractC817160Vup abstractC817160Vup;
        MutableLiveData<Integer> value;
        Integer value2;
        MutableLiveData<Integer> value3;
        PrivacySettingViewModel privacySettingViewModel;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Lazy<MutableLiveData<Integer>> lazy = PrivacySettingViewModel.i;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.f = C0W02.LIZ(fragmentActivityRequireActivity);
        FragmentActivity activity = getActivity();
        if (activity != null && (privacySettingViewModel = this.f) != null) {
            privacySettingViewModel.Yk1(activity);
        }
        if (this.f != null && (value3 = PrivacySettingViewModel.S.getValue()) != null) {
            value3.observe(requireActivity(), new C511950Jvi(new ALambdaS903S0100000_19(this, 591)));
        }
        if (this.f != null && (value = PrivacySettingViewModel.S.getValue()) != null && (value2 = value.getValue()) != null) {
            iIntValue = value2.intValue();
        } else {
            iIntValue = 2;
        }
        this.d = iIntValue;
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.zub);
        Intent intent = null;
        if ((view_$_findCachedViewById instanceof ButtonTitleBar) && (abstractC817160Vup = (AbstractC817160Vup) view_$_findCachedViewById) != null) {
            abstractC817160Vup.setTitle(R.string.__res_0x7f117d41);
        }
        vV();
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.zub);
        if ((view_$_findCachedViewById2 instanceof ButtonTitleBar) && (buttonTitleBar = (ButtonTitleBar) view_$_findCachedViewById2) != null) {
            buttonTitleBar.setOnTitleBarClickListener(this);
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.mf5);
        if (view_$_findCachedViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById3, this);
        }
        if (!this.g) {
            this.g = true;
            C2397761Imx c2397761Imx = C2397761Imx.LIZIZ;
            FrameLayout frameLayout = (FrameLayout) _$_findCachedViewById(R.id.xy0);
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                intent = activity2.getIntent();
            }
            c2397761Imx.landingFromSearch(this, frameLayout, intent);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void uV(C0W0I c0w0i, View view) {
        Integer numValueOf;
        FragmentActivity activity;
        Dialog dialog;
        FragmentActivity activity2;
        c0w0i.getClass();
        String simpleName = null;
        if (!ClickUtils.LIZ.isDoubleClick(view, 500L) && view != null && (numValueOf = Integer.valueOf(view.getId())) != null && numValueOf.intValue() == R.id.mf5 && c0w0i.getActivity() != null && ((activity = c0w0i.getActivity()) == null || !activity.isFinishing())) {
            ArrayList arrayList = new ArrayList();
            FragmentActivity activity3 = c0w0i.getActivity();
            if (activity3 != null) {
                ISettingControlItemDialog iSettingControlItemDialogCreateSettingControlItemDialog = C2397761Imx.LIZIZ.createSettingControlItemDialog(activity3, c0w0i.d, arrayList, null, null, null);
                String string = c0w0i.getString(R.string.__res_0x7f117e49);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                iSettingControlItemDialogCreateSettingControlItemDialog.setHeader(string);
                if (c0w0i.getActivity() != null && ((activity2 = c0w0i.getActivity()) == null || !activity2.isFinishing())) {
                    ACListenerS32S0200000_19 aCListenerS32S0200000_19 = new ACListenerS32S0200000_19(iSettingControlItemDialogCreateSettingControlItemDialog, c0w0i, 53);
                    ItemData.Builder builder = new ItemData.Builder();
                    String string2 = c0w0i.getString(R.string.__res_0x7f117e7a);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    builder.withTitle(string2);
                    builder.withViewId(R.id.xxh);
                    builder.withItemOnClickListener(aCListenerS32S0200000_19);
                    builder.withItemValue(1);
                    arrayList.add(builder.build());
                    ItemData.Builder builder2 = new ItemData.Builder();
                    String string3 = c0w0i.getString(R.string.__res_0x7f117e77);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    builder2.withTitle(string3);
                    String string4 = c0w0i.getString(R.string.__res_0x7f117e79);
                    Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                    builder2.withDec(string4);
                    builder2.withViewId(R.id.xxt);
                    builder2.withItemValue(2);
                    builder2.withItemOnClickListener(aCListenerS32S0200000_19);
                    arrayList.add(builder2.build());
                }
                if ((iSettingControlItemDialogCreateSettingControlItemDialog instanceof Dialog) && (dialog = (Dialog) iSettingControlItemDialogCreateSettingControlItemDialog) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c0w0i.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.PrivacyManagerEntertainmentFragment", "com_ss_android_ugc_aweme_setting_ui_PrivacyManagerEntertainmentFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d32e1, viewGroup, false);
    }
}
