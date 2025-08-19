package X;

import Y.ACListenerS56S0100000_19;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.openplatform.viewmodel.AuthLevelViewModel;
import kotlin.jvm.internal.ALambdaS70S1000000_19;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vpe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C813950Vpe extends Fragment implements SceneInterface {
    public static final /* synthetic */ int d = 0;
    public AuthLevelViewModel c;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/openplatform/ui/AwemeAuthRiskFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "AwemeAuthRiskFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        AuthLevelViewModel authLevelViewModel = this.c;
        if (authLevelViewModel != null) {
            authLevelViewModel.yl1("aweme_auth_risk_push_show", new ALambdaS70S1000000_19(null, 40), true);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a_6), new ACListenerS56S0100000_19(this, 66));
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d272f, viewGroup, false);
    }
}
