package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gZK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1174830gZK extends Fragment implements LazyFragmentPagerAdapter.Laziable, InterfaceC1175140gZp, SceneInterface {
    public final String c = "";
    public final String d = "";
    public int e;

    @Override // X.InterfaceC1175140gZp
    public final boolean GL() {
        return false;
    }

    @Override // X.InterfaceC1175140gZp
    public final InterfaceC1171210gTU Ml() {
        return null;
    }

    @Override // X.InterfaceC1175140gZp
    public final void d3() {
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/common/ECEmptyFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ECEmptyFragment";
    }

    @Override // X.InterfaceC1175140gZp
    public final int getPageIndex() {
        return this.e;
    }

    @Override // X.InterfaceC1175140gZp
    public final String getTabType() {
        return this.d;
    }

    @Override // X.InterfaceC1175140gZp
    public final String sN() {
        return this.c;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // X.InterfaceC1175140gZp
    public final void setPageIndex(int i) {
        this.e = i;
    }

    @Override // X.InterfaceC1175140gZp
    public final void kn(ECSearchParam ecSearchParam) {
        Intrinsics.checkNotNullParameter(ecSearchParam, "ecSearchParam");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1275, viewGroup, false);
    }
}
