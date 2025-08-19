package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Amb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2193701Amb implements InterfaceC2193721Amd {
    public final CopyOnWriteArrayList<InterfaceC2193721Amd> LIZ = new CopyOnWriteArrayList<>();

    @Override // X.InterfaceC2193721Amd
    public final void onDestroy() {
        Iterator<InterfaceC2193721Amd> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().onDestroy();
        }
        this.LIZ.clear();
    }

    @Override // X.InterfaceC2193721Amd
    public final void onDestroyView() {
        Iterator<InterfaceC2193721Amd> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().onDestroyView();
        }
    }

    @Override // X.InterfaceC2193721Amd
    public final void onPause() {
        Iterator<InterfaceC2193721Amd> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().onPause();
        }
    }

    @Override // X.InterfaceC2193721Amd
    public final void onResume() {
        Iterator<InterfaceC2193721Amd> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().onResume();
        }
    }

    @Override // X.InterfaceC2193721Amd
    public final void onStart() {
        Iterator<InterfaceC2193721Amd> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().onStart();
        }
    }

    @Override // X.InterfaceC2193721Amd
    public final void onStop() {
        Iterator<InterfaceC2193721Amd> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().onStop();
        }
    }

    @Override // X.InterfaceC2193721Amd
    public final void onActivityCreated(Bundle bundle) {
        Iterator<InterfaceC2193721Amd> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().onActivityCreated(bundle);
        }
    }

    @Override // X.InterfaceC2193721Amd
    public final void onCreate(Bundle bundle) {
        Iterator<InterfaceC2193721Amd> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().onCreate(bundle);
        }
    }

    @Override // X.InterfaceC2193721Amd
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        Iterator<InterfaceC2193721Amd> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().onSaveInstanceState(outState);
        }
    }

    @Override // X.InterfaceC2193721Amd
    public final void onViewStateRestored(Bundle bundle) {
        Iterator<InterfaceC2193721Amd> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().onViewStateRestored(bundle);
        }
    }

    @Override // X.InterfaceC2193721Amd
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        Iterator<InterfaceC2193721Amd> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().onViewCreated(view, bundle);
        }
    }

    @Override // X.InterfaceC2193721Amd
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Iterator<InterfaceC2193721Amd> it = this.LIZ.iterator();
        while (it.hasNext()) {
            View viewOnCreateView = it.next().onCreateView(inflater, viewGroup, bundle);
            if (viewOnCreateView != null) {
                return viewOnCreateView;
            }
        }
        return null;
    }
}
