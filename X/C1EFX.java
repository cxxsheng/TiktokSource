package X;

import Y.ATListenerS653S0100000_49;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.privacy.model.CommonPanelParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EFX, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EFX extends Fragment implements SceneInterface {
    public static final /* synthetic */ int e = 0;
    public CommonPanelParams c;
    public C430450GnY d;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/shortvideo/cocreate/search/CoCreateSelectFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "CoCreateSelectFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Fragment parentFragment;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        CommonPanelParams commonPanelParams = this.c;
        C430450GnY c430450GnY = null;
        if (commonPanelParams != null && (parentFragment = getParentFragment()) != null) {
            c430450GnY = (C430450GnY) ViewModelProviders.of(parentFragment, new C430970GoO(commonPanelParams)).get(C430450GnY.class);
        }
        this.d = c430450GnY;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new ATListenerS653S0100000_49(this, 15));
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d127a, viewGroup, false);
    }
}
