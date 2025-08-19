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
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.protection.timelock.config.TeenContentPreferenceLynxSettings;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kB9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1313600kB9 extends AbstractC1313640kBD {
    public Map<Integer, View> g = new LinkedHashMap();
    public final HashMap<String, String> h = new HashMap<>();

    @Override // X.AbstractC1313640kBD, X.AbstractC1314610kCm, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/compliance/protection/timelock/ui/fragment/ContentPreferGuardianUnlockFragment";
    }

    @Override // X.AbstractC1313640kBD, X.AbstractC1314610kCm, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ContentPreferGuardianUnlockFragment";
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
        wV(this.c);
        String str = (String) TeenContentPreferenceLynxSettings.LIZ.getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme://lynxview/?surl=");
        sb.append(str);
        sb.append("&dynamic=3&use_gecko_first=1&hide_nav_bar=1&should_full_screen=1&block_back_press=1");
        SmartRouter.buildRoute(getContext(), StringBuilderCache.release(sb)).open();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // X.AbstractC1314610kCm
    public final void AV(String str) {
        uV();
        BV(null, str, "change_time_lock_guardian_check");
    }

    public final View _$_findCachedViewById(int i) {
        if (this.g == null) {
            this.g = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.g.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.g.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.AbstractC1314610kCm
    public final void xV(boolean z) {
        String str;
        boolean zIsEmpty = this.h.isEmpty();
        String str2 = ProfileManager.VERSION;
        if (zIsEmpty) {
            this.h.put("is_teen_mode", ProfileManager.VERSION);
        }
        HashMap<String, String> map = this.h;
        if (!z) {
            str2 = "0";
        }
        map.put("is_success", str2);
        HashMap<String, String> map2 = this.h;
        if (Intrinsics.areEqual(this.f, "umbrella")) {
            str = "umbrella_content_adjust";
        } else {
            str = "homepage_content_adjust";
        }
        map2.put("target", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_input_password", this.h, "com.ss.android.ugc.aweme.compliance.protection.timelock.ui.fragment.ContentPreferGuardianUnlockFragment", "com.ss.android.ugc.aweme.compliance.protection.timelock.ui.fragment.ContentPreferGuardianUnlockFragment", "mobSubmitPassword", "(Z)V", "0");
    }

    @Override // X.AbstractC1313640kBD, X.AbstractC1314610kCm, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ButtonTitleBar buttonTitleBar = (ButtonTitleBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zub);
        C837180Wm1.LIZ(buttonTitleBar);
        if (buttonTitleBar != null) {
            buttonTitleBar.setOnTitleBarClickListener(new InterfaceC817150Vuo() { // from class: X.0jnB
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
        }
        ((TextView) _$_findCachedViewById(R.id._0cv_res_0x7f0aabd6)).setText("输入家长密码，管理内容");
        ((TextView) _$_findCachedViewById(R.id._0cu_res_0x7f0aabd5)).setText("调节孩子的适龄内容偏好");
        ((DmtStatusView) _$_findCachedViewById(R.id.uje)).setBuilder(DmtStatusView.Builder.createDefaultBuilder(getActivity()));
        C1315250kDo.LJ(view, "teen_mode", false, null);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0a5b, viewGroup, false);
    }
}
