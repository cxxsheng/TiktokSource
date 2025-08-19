package X;

import Y.AObjectS75S1200000_21;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.base.proto.INetworkModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.container.ModuleFragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZHf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C901280ZHf extends C901390ZHq implements C0ZHJ {
    public final INetworkModule<?> d;
    public boolean e;

    @Override // X.C0ZHJ
    public final void LJ(boolean z) {
    }

    @Override // X.C0ZHJ
    public final void onCreate(Bundle bundle) {
    }

    @Override // X.C0ZHJ
    public final void onDestroy() {
    }

    @Override // X.C0ZHJ
    public final void onDestroyView() {
    }

    @Override // X.C0ZHJ
    public final void onPause() {
    }

    @Override // X.C0ZHJ
    public final void onResume() {
    }

    @Override // X.C0ZHJ
    public final void onStart() {
    }

    @Override // X.C0ZHJ
    public final void onStop() {
    }

    @Override // X.C0ZHJ
    public final void setUserVisibleHint(boolean z) {
    }

    public C901280ZHf(C1194820h5Z networkModule) {
        Intrinsics.checkNotNullParameter(networkModule, "networkModule");
        this.d = networkModule;
        this.e = true;
    }

    @Override // X.C901390ZHq, X.C0ZHN
    public final void LJIIJJI(C901330ZHk moduleContext) {
        ModuleFragment moduleFragment;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LJIIJJI(moduleContext);
        Fragment fragment = moduleContext.LIZIZ;
        if ((fragment instanceof ModuleFragment) && (moduleFragment = (ModuleFragment) fragment) != null) {
            this.d.q6().LIZ(moduleFragment, new AObjectS75S1200000_21(moduleFragment.getIdentifier(), moduleContext, this, 0));
        }
    }

    @Override // X.C0ZHJ
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // X.C0ZHJ
    public final void onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
    }
}
