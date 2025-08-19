package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gyn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1190620gyn implements InterfaceC1190660gyr, InterfaceC1190650gyq {
    public C1190630gyo a;
    public C781860Uez b;

    @Override // X.InterfaceC1190650gyq
    public final void LJ(boolean z) {
    }

    @Override // X.InterfaceC1190650gyq
    public final void onCreate(Bundle bundle) {
    }

    public void onDestroy() {
    }

    @Override // X.InterfaceC1190650gyq
    public final void onDestroyView() {
    }

    @Override // X.InterfaceC1190660gyr
    public final void onDetach() {
    }

    @Override // X.InterfaceC1190650gyq
    public void onLowMemory() {
    }

    @Override // X.InterfaceC1190650gyq
    public final void onPause() {
    }

    @Override // X.InterfaceC1190650gyq
    public final void onResume() {
    }

    @Override // X.InterfaceC1190650gyq
    public final void onStart() {
    }

    @Override // X.InterfaceC1190650gyq
    public final void onStop() {
    }

    @Override // X.InterfaceC1190650gyq
    public void setUserVisibleHint(boolean z) {
    }

    @Override // X.InterfaceC1190660gyr
    public void LJI(C1190630gyo abilityContext) {
        Intrinsics.checkNotNullParameter(abilityContext, "abilityContext");
        this.a = abilityContext;
    }

    @Override // X.InterfaceC1190660gyr
    public void LIZ(C1190630gyo abilityContext) {
        Intrinsics.checkNotNullParameter(abilityContext, "abilityContext");
        this.a = abilityContext;
        this.b = abilityContext.LIZJ;
    }

    @Override // X.InterfaceC1190650gyq
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // X.InterfaceC1190650gyq
    public final void onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
    }
}
