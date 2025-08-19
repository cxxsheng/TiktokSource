package X;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.titlebar.ButtonTitleBar;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.teen.api.TeenServiceProxy;
import com.ss.android.ugc.aweme.teen.host.service.TeenServiceImpl;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kBA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1313610kBA extends AbstractC1313640kBD {
    public Map<Integer, View> g = new LinkedHashMap();
    public final HashMap<String, String> h = new HashMap<>();
    public String j;

    @Override // X.AbstractC1313640kBD, X.AbstractC1314610kCm, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/compliance/protection/timelock/ui/fragment/TimeLockGuardianUnlockFragment";
    }

    @Override // X.AbstractC1313640kBD, X.AbstractC1314610kCm, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TimeLockGuardianUnlockFragment";
    }

    @Override // X.AbstractC1313640kBD, X.InterfaceC1313670kBG
    public final void onFailed() {
        super.onFailed();
        xV(false);
    }

    @Override // X.AbstractC1313640kBD, X.InterfaceC1313670kBG
    public final void onSuccess() {
        super.onSuccess();
        xV(true);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.g.clear();
    }

    @Override // X.AbstractC1313640kBD
    public final void CV() {
        AbstractActivityC819310VyI abstractActivityC819310VyI;
        wV(this.c);
        C1313650kBE c1313650kBE = new C1313650kBE();
        Bundle bundle = new Bundle();
        bundle.putString("time_lock_password", this.j);
        bundle.putString("enter_from", this.f);
        c1313650kBE.setArguments(bundle);
        FragmentActivity activity = getActivity();
        if ((activity instanceof AbstractActivityC819310VyI) && (abstractActivityC819310VyI = (AbstractActivityC819310VyI) activity) != null) {
            abstractActivityC819310VyI.X3(c1313650kBE, true);
        }
    }

    @Override // X.AbstractC1314610kCm
    public final void AV(String str) {
        uV();
        this.j = str;
        BV(null, str, "change_time_lock_guardian_check");
    }

    @Override // X.AbstractC1314610kCm
    public final void xV(boolean z) {
        String str;
        boolean zIsEmpty = this.h.isEmpty();
        String str2 = ProfileManager.VERSION;
        if (zIsEmpty) {
            this.h.put("target", "enter_time_lock");
            this.h.put("is_teen_mode", ProfileManager.VERSION);
        }
        if (TeenServiceImpl.LIZLLL().LIZIZ() == 1) {
            str = "android_fallback";
        } else {
            str = "";
        }
        HashMap<String, String> map = this.h;
        if (!z) {
            str2 = "0";
        }
        map.put("is_success", str2);
        this.h.put("teen_special_version", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_input_password", this.h, "com.ss.android.ugc.aweme.compliance.protection.timelock.ui.fragment.TimeLockGuardianUnlockFragment", "com.ss.android.ugc.aweme.compliance.protection.timelock.ui.fragment.TimeLockGuardianUnlockFragment", "mobSubmitPassword", "(Z)V", "0");
    }

    @Override // X.AbstractC1313640kBD, X.AbstractC1314610kCm, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ButtonTitleBar buttonTitleBar = (ButtonTitleBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zub);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0cv_res_0x7f0aabd6);
        if (textView != null) {
            textView.setText("输入家长密码，管理时间");
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0cu_res_0x7f0aabd5);
        if (textView2 != null) {
            textView2.setText("调节孩子的使用时长限制");
        }
        C837180Wm1.LIZ(buttonTitleBar);
        buttonTitleBar.setOnTitleBarClickListener(new InterfaceC817150Vuo() { // from class: X.0jnA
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
        if (TeenServiceProxy.INSTANCE.getMultiAppAdapter().LIZ() && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gcp)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
        if (this.g == null) {
            this.g = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = (View) ((LinkedHashMap) this.g).get(Integer.valueOf(R.id.uje));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 == null) {
            View view2 = getView();
            if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.uje)) != null) {
                this.g.put(Integer.valueOf(R.id.uje), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
            }
        }
        ((DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2).setBuilder(DmtStatusView.Builder.createDefaultBuilder(getActivity()));
        C1315250kDo.LJ(view, "teen_mode", false, "enter_time_lock");
        if (this.h.isEmpty()) {
            this.h.put("target", "enter_time_lock");
            this.h.put("is_teen_mode", ProfileManager.VERSION);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_input_password_page_show", this.h, "com.ss.android.ugc.aweme.compliance.protection.timelock.ui.fragment.TimeLockGuardianUnlockFragment", "com.ss.android.ugc.aweme.compliance.protection.timelock.ui.fragment.TimeLockGuardianUnlockFragment", "mobPageShow", "()V", "0");
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0a5b, viewGroup, false);
    }
}
