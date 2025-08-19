package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;

/* renamed from: X.0SOV, reason: invalid class name */
/* loaded from: classes10.dex */
public abstract class C0SOV extends Fragment implements SceneInterface {
    public View c;

    public String getSceneFullName() {
        return "com/ss/ugc/android/editor/base/fragment/BaseFragment";
    }

    public String getSceneSimpleName() {
        return "BaseFragment";
    }

    public abstract int uV();

    public void vV(LayoutInflater layoutInflater, View view) {
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        C1254780ieH.LIZIZ(this, super.onCreateView(layoutInflater, viewGroup, bundle));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, uV(), viewGroup, false);
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        vV(layoutInflater, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return this.c;
    }
}
