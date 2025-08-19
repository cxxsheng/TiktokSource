package X;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.collection.RenamedArrayMap;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.presenter.TeenagerModePresenter;
import com.ss.android.ugc.aweme.compliance.protection.timelock.TimeLockRuler;
import com.ss.android.ugc.aweme.compliance.protection.timelock.ui.ModifyTimeLockActivity;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.teen.api.TeenServiceProxy;
import com.ss.android.ugc.aweme.teen.host.service.TeenServiceImpl;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kEF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1315520kEF extends AbstractC1315510kEE {
    public TeenagerModePresenter h;
    public int j;
    public boolean k;

    @Override // X.AbstractC1315510kEE, X.AbstractC1314610kCm, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/compliance/protection/timelock/ui/fragment/TimeLockEnterFragmentV2";
    }

    @Override // X.AbstractC1315510kEE, X.AbstractC1314610kCm, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TimeLockEnterFragmentV2";
    }

    @Override // X.AbstractC1315510kEE, X.InterfaceC1313670kBG
    public final void onFailed() {
        super.onFailed();
        xV(false);
    }

    @Override // X.AbstractC1315510kEE, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        TeenagerModePresenter teenagerModePresenter = this.h;
        if (teenagerModePresenter != null) {
            teenagerModePresenter.LIZJ = null;
        }
        if (this.k && this.j == 1) {
            C817460VvJ.LJ(3, 2);
        }
    }

    @Override // X.AbstractC1315510kEE, X.InterfaceC1313670kBG
    public final void onSuccess() {
        C1315320kDv c1315320kDv;
        super.onSuccess();
        xV(true);
        Boolean bool = Boolean.TRUE;
        wV(this.c);
        FragmentActivity activity = getActivity();
        if (activity != null && !(activity instanceof ModifyTimeLockActivity)) {
            activity.onBackPressed();
        }
        C1315290kDs c1315290kDsLIZ = C1315290kDs.LIZ();
        synchronized (c1315290kDsLIZ) {
            c1315320kDv = c1315290kDsLIZ.LIZ.get("TimeLockEnterFragmentV2");
        }
        if (c1315320kDv != null) {
            c1315320kDv.LIZJ(bool);
        }
        this.k = false;
    }

    public final Map<String, String> EV() {
        String stringExtra;
        String str;
        RenamedArrayMap renamedArrayMap = new RenamedArrayMap();
        if (BV() == 0) {
            int i = this.j;
            if (i == 1) {
                renamedArrayMap.put("target", "unlock_time_lock");
            } else if (i == 2) {
                renamedArrayMap.put("target", "change_password");
            }
        } else if (BV() == 1) {
            int i2 = this.j;
            if (i2 == 1) {
                renamedArrayMap.put("target", "exit_teen_mode");
                if (getActivity().getIntent().hasExtra("enter_from")) {
                    stringExtra = getActivity().getIntent().getStringExtra("enter_from");
                } else {
                    stringExtra = "";
                }
                renamedArrayMap.put("teen_mode_method", stringExtra);
            } else if (i2 == 2) {
                renamedArrayMap.put("target", "change_password");
            }
        }
        if (TimeLockRuler.isTeenModeON()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        renamedArrayMap.put("is_teen_mode", str);
        return renamedArrayMap;
    }

    @Override // X.AbstractC1314610kCm
    public final void AV(String str) {
        DmtStatusView dmtStatusView;
        uV();
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        C1315200kDj.LIZ = str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("check password ");
        sb.append(str);
        CrashlyticsWrapper.log("TimeLockEnterFragmentV2", StringBuilderCache.release(sb));
        if (!TextUtils.isEmpty(str) && this.h != null && getActivity() != null && (dmtStatusView = this.g) != null) {
            dmtStatusView.showLoading();
            int i = this.j;
            if (i == 2) {
                this.h.LIZ(null, str, "change_time_lock_password");
            } else {
                if (i != 1) {
                    return;
                }
                this.h.LIZIZ(str, BV(), 0, null);
            }
        }
    }

    @Override // X.AbstractC1314610kCm
    public final void xV(boolean z) {
        String str;
        String str2;
        Map<String, String> mapEV = EV();
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        mapEV.put("is_success", str);
        if (TeenServiceImpl.LIZLLL().LIZIZ() == 1) {
            str2 = "android_fallback";
        } else {
            str2 = "";
        }
        mapEV.put("teen_special_version", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_input_password", mapEV, "com.ss.android.ugc.aweme.compliance.protection.timelock.ui.fragment.TimeLockEnterFragmentV2", "com.ss.android.ugc.aweme.compliance.protection.timelock.ui.fragment.TimeLockEnterFragmentV2", "mobSubmitPassword", "(Z)V", "0");
        if (this.j == 1 && this.k) {
            C817460VvJ.LJ(3, !z ? 1 : 0);
        }
    }

    @Override // X.AbstractC1315510kEE, X.AbstractC1314610kCm, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String str;
        String str2;
        boolean z;
        String str3;
        int i;
        int i2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        super.onViewCreated(view, bundle);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0cv_res_0x7f0aabd6);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0cu_res_0x7f0aabd5);
        DmtStatusView dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje);
        this.g = dmtStatusView;
        dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(getActivity()));
        if (TeenServiceProxy.INSTANCE.getMultiAppAdapter().LIZ() && TimeLockRuler.isTeenModeON() && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gcp)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
        int i3 = getArguments().getInt("type_close", 0);
        this.j = i3;
        if (i3 == 1) {
            if (BV() == 0) {
                CrashlyticsWrapper.log("TimeLockEnterFragmentV2", "turn off time lock");
            } else if (BV() == 1) {
                CrashlyticsWrapper.log("TimeLockEnterFragmentV2", "turn off teen mode");
                this.k = true;
            }
            if (BV() == 0) {
                i = R.string.__res_0x7f118b70;
            } else {
                i = R.string.__res_0x7f118a70;
            }
            textView.setText(getString(i));
            if (BV() == 0 || (BV() == 1 && !TimeLockRuler.isTimeLockOn() && AccountProxyService.userService().isLogin())) {
                i2 = R.string.__res_0x7f118b6f;
            } else {
                i2 = R.string.__res_0x7f118945;
            }
            textView2.setText(getString(i2));
            str = "exit_teen_mode";
        } else if (i3 == 2) {
            CrashlyticsWrapper.log("TimeLockEnterFragmentV2", "change pwd");
            textView.setText(getString(R.string.__res_0x7f118b7b));
            textView2.setText(getString(R.string.__res_0x7f118b77));
            str = "change_password";
        } else {
            str = null;
        }
        if (BV() == 0) {
            str2 = "time_lock";
        } else {
            str2 = "teen_mode";
        }
        if (this.j == 1) {
            z = true;
        } else {
            z = false;
        }
        C1315250kDo.LIZLLL(view, str2, false, z, str);
        TeenagerModePresenter teenagerModePresenter = new TeenagerModePresenter();
        this.h = teenagerModePresenter;
        teenagerModePresenter.LIZJ = this;
        Map<String, String> mapEV = EV();
        if (TeenServiceImpl.LIZLLL().LIZIZ() == 1) {
            str3 = "android_fallback";
        } else {
            str3 = "";
        }
        mapEV.put("teen_special_version", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_input_password_page_show", mapEV, "com.ss.android.ugc.aweme.compliance.protection.timelock.ui.fragment.TimeLockEnterFragmentV2", "com.ss.android.ugc.aweme.compliance.protection.timelock.ui.fragment.TimeLockEnterFragmentV2", "mobPageShow", "()V", "0");
        if (this.j == 1 && this.k) {
            C817460VvJ.LJFF(3);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d0a61, viewGroup, false);
    }
}
