package X;

import X.C1363370lTQ;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lTP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public abstract class AbstractC1363360lTP<T extends C1363370lTQ> implements InterfaceC2193721Amd {
    public final Class<T> LIZ;
    public final MDBaseFragment LIZIZ;
    public T LIZJ;

    public void LIZ() {
    }

    public abstract void LIZIZ(View view);

    public abstract void LIZJ();

    @Override // X.InterfaceC2193721Amd
    public final void onActivityCreated(Bundle bundle) {
    }

    @Override // X.InterfaceC2193721Amd
    public final void onDestroy() {
    }

    @Override // X.InterfaceC2193721Amd
    public final void onDestroyView() {
    }

    @Override // X.InterfaceC2193721Amd
    public void onPause() {
    }

    @Override // X.InterfaceC2193721Amd
    public void onResume() {
    }

    @Override // X.InterfaceC2193721Amd
    public final void onStart() {
    }

    @Override // X.InterfaceC2193721Amd
    public final void onStop() {
    }

    @Override // X.InterfaceC2193721Amd
    public final void onViewStateRestored(Bundle bundle) {
    }

    @Override // X.InterfaceC2193721Amd
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // X.InterfaceC2193721Amd
    public final void onCreate(Bundle bundle) {
        this.LIZJ = (T) ViewModelProviders.of(this.LIZIZ).get(this.LIZ);
    }

    @Override // X.InterfaceC2193721Amd
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        LIZIZ(view);
        LIZ();
        LIZJ();
    }

    public AbstractC1363360lTP(Class<T> mViewModelClass, MDBaseFragment mHostFragment) {
        Intrinsics.checkNotNullParameter(mViewModelClass, "mViewModelClass");
        Intrinsics.checkNotNullParameter(mHostFragment, "mHostFragment");
        this.LIZ = mViewModelClass;
        this.LIZIZ = mHostFragment;
    }

    @Override // X.InterfaceC2193721Amd
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return null;
    }
}
