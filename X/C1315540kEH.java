package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.collection.RenamedArrayMap;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.common.ComplianceManager;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageEERefactorExp;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManager;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManagerNew;
import com.ss.android.ugc.aweme.compliance.protection.timelock.ui.fragment.TimeLockConfirmFragmentV2;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0kEH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1315540kEH extends AbstractC1315510kEE {
    @Override // X.AbstractC1315510kEE, X.AbstractC1314610kCm, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/compliance/protection/timelock/ui/fragment/TimeLockSetFragmentV2";
    }

    @Override // X.AbstractC1315510kEE, X.AbstractC1314610kCm, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TimeLockSetFragmentV2";
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
    }

    public final Map<String, String> EV() {
        String str;
        RenamedArrayMap renamedArrayMap = new RenamedArrayMap();
        if (this.d) {
            renamedArrayMap.put("enter_method", "edit");
        } else {
            renamedArrayMap.put("enter_method", "no_password");
        }
        if (BV() == 1) {
            renamedArrayMap.put("type", "teen_mode");
        } else if (BV() == 0) {
            renamedArrayMap.put("type", "time_lock");
        }
        if (TeenageEERefactorExp.LIZIZ()) {
            str = TeenageModeManagerNew.LJIIIZ;
        } else {
            TeenageModeManager.LIZ.getClass();
            str = TeenageModeManager.LJIIJJI;
        }
        if ("teen_mode_setting".equals(str)) {
            renamedArrayMap.put("teen_mode_method", "navigation_panel");
            return renamedArrayMap;
        }
        if ("teen_mode_alert".equals(str)) {
            renamedArrayMap.put("teen_mode_method", "alert");
            return renamedArrayMap;
        }
        if ("teen_mode_message_tab".equals(str)) {
            renamedArrayMap.put("teen_mode_method", str);
            return renamedArrayMap;
        }
        renamedArrayMap.put("teen_mode_method", "fast_entrance");
        return renamedArrayMap;
    }

    @Override // X.AbstractC1314610kCm
    public final void xV(boolean z) {
        String str;
        Map<String, String> mapEV = EV();
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        mapEV.put("is_success", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_password_create", mapEV, "com.ss.android.ugc.aweme.compliance.protection.timelock.ui.fragment.TimeLockSetFragmentV2", "com.ss.android.ugc.aweme.compliance.protection.timelock.ui.fragment.TimeLockSetFragmentV2", "mobSubmitPassword", "(Z)V", "0");
    }

    @Override // X.AbstractC1314610kCm
    public final void AV(String str) {
        boolean z = this.d;
        Bundle bundle = new Bundle();
        bundle.putString("password", str);
        bundle.putBoolean("from_change_pwd", z);
        TimeLockConfirmFragmentV2 timeLockConfirmFragmentV2 = new TimeLockConfirmFragmentV2();
        timeLockConfirmFragmentV2.setArguments(bundle);
        this.c.setText((CharSequence) null);
        FragmentActivity activity = getActivity();
        if (activity instanceof AbstractActivityC819310VyI) {
            ((AbstractActivityC819310VyI) activity).X3(timeLockConfirmFragmentV2, false);
        }
        xV(true);
    }

    @Override // X.AbstractC1315510kEE, X.AbstractC1314610kCm, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws JSONException {
        String str;
        super.onViewCreated(view, bundle);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0cv_res_0x7f0aabd6);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0cu_res_0x7f0aabd5);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_password_create_page_show", EV(), "com.ss.android.ugc.aweme.compliance.protection.timelock.ui.fragment.TimeLockSetFragmentV2", "com.ss.android.ugc.aweme.compliance.protection.timelock.ui.fragment.TimeLockSetFragmentV2", "mobPageShow", "()V", "0");
        boolean z = this.d;
        if (C817460VvJ.LIZLLL()) {
            JSONObject jSONObjectPut = new JSONObject().put("set_password", z ? 1 : 0);
            Intrinsics.checkNotNull(jSONObjectPut);
            C817460VvJ.LIZ(jSONObjectPut);
            ApmAgent.monitorEvent("teen_compliance_page_event", jSONObjectPut, null, C817460VvJ.LIZIZ(null));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create passowrd page show ");
        sb.append(this.d);
        CrashlyticsWrapper.log("TimeLockSetFragmentV2", StringBuilderCache.release(sb));
        if (this.d) {
            textView.setText(getString(R.string.__res_0x7f118b7b));
            textView2.setText(getString(R.string.__res_0x7f118b8e));
            return;
        }
        if (TeenageEERefactorExp.LIZIZ()) {
            str = TeenageModeManagerNew.LJIIIZ;
        } else {
            TeenageModeManager.LIZ.getClass();
            str = TeenageModeManager.LJIIJJI;
        }
        if (str.equals("teen_mode_alert")) {
            ComplianceManager complianceManager = ComplianceManager.LIZ;
            if (ComplianceManager.LJIIZILJ()) {
                C1315250kDo.LJFF(view);
            }
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d0a62, viewGroup, false);
    }
}
