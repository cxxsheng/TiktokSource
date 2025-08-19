package X;

import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.ss.android.ugc.aweme.R;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D1L, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D1L extends AbsFragment {
    public static final /* synthetic */ int f = 0;
    public IECLiveHybridComponent c;
    public FrameLayout d;
    public String e;

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/shopping/anchorv3/kolbuyershow/KolFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "KolFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        FragmentActivity activity;
        String queryParameter;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.container);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.d = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        String str = this.e;
        if (str != null && str.length() != 0 && (activity = getActivity()) != null && (queryParameter = Uri.parse(this.e).getQueryParameter("url")) != null && C337620D5h.LIZJ(queryParameter)) {
            Uri.Builder builderBuildUpon = Uri.parse(queryParameter).buildUpon();
            Set<String> queryParameterNames = Uri.parse(this.e).getQueryParameterNames();
            Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
            for (String str2 : queryParameterNames) {
                if (!str2.equals("type") && !str2.equals("url")) {
                    builderBuildUpon.appendQueryParameter(str2, Uri.parse(this.e).getQueryParameter(str2));
                }
            }
            C02YQ.LIZ.getClass();
            if (C02YQ.LIZ()) {
                builderBuildUpon.appendQueryParameter("disable_host_jsb_method", ProfileManager.VERSION);
            }
            String string = builderBuildUpon.build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            IECLiveHybridComponent iECLiveHybridComponent = this.c;
            if (iECLiveHybridComponent != null) {
                iECLiveHybridComponent.renderTemplate(string, null);
                return;
            }
            FrameLayout frameLayout = this.d;
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("container");
                frameLayout = null;
            }
            ECLiveHybridUtil.HybridType hybridType = ECLiveHybridUtil.HybridType.LYNX;
            if (activity instanceof FragmentActivity) {
                lifecycle = activity.getLifecycle();
            } else {
                lifecycle = null;
            }
            this.c = ECLiveHybridUtil.createLiveHybridComponent(activity, string, null, frameLayout, null, hybridType, lifecycle, true, false, null, null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0cac, viewGroup, false);
    }
}
