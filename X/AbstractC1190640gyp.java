package X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gyp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public abstract class AbstractC1190640gyp extends Fragment implements InterfaceC1178870gfq, SceneInterface {
    public final C781860Uez c = new C781860Uez();
    public AnonymousClass0305 d;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/fragment/AbilityFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "AbilityFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        InterfaceC1190650gyq interfaceC1190650gyq;
        super.onDestroy();
        for (InterfaceC1190660gyr interfaceC1190660gyr : this.c.LIZ()) {
            if ((interfaceC1190660gyr instanceof InterfaceC1190650gyq) && (interfaceC1190650gyq = (InterfaceC1190650gyq) interfaceC1190660gyr) != null) {
                interfaceC1190650gyq.onDestroy();
            }
        }
        Iterator<T> it = this.c.LIZ().iterator();
        while (it.hasNext()) {
            ((InterfaceC1190660gyr) it.next()).onDetach();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        InterfaceC1190650gyq interfaceC1190650gyq;
        super.onDestroyView();
        for (InterfaceC1190660gyr interfaceC1190660gyr : this.c.LIZ()) {
            if ((interfaceC1190660gyr instanceof InterfaceC1190650gyq) && (interfaceC1190650gyq = (InterfaceC1190650gyq) interfaceC1190660gyr) != null) {
                interfaceC1190650gyq.onDestroyView();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onLowMemory() {
        InterfaceC1190650gyq interfaceC1190650gyq;
        super.onLowMemory();
        for (InterfaceC1190660gyr interfaceC1190660gyr : this.c.LIZ()) {
            if ((interfaceC1190660gyr instanceof InterfaceC1190650gyq) && (interfaceC1190650gyq = (InterfaceC1190650gyq) interfaceC1190660gyr) != null) {
                interfaceC1190650gyq.onLowMemory();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        InterfaceC1190650gyq interfaceC1190650gyq;
        super.onPause();
        for (InterfaceC1190660gyr interfaceC1190660gyr : this.c.LIZ()) {
            if ((interfaceC1190660gyr instanceof InterfaceC1190650gyq) && (interfaceC1190650gyq = (InterfaceC1190650gyq) interfaceC1190660gyr) != null) {
                interfaceC1190650gyq.onPause();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        InterfaceC1190650gyq interfaceC1190650gyq;
        super.onResume();
        for (InterfaceC1190660gyr interfaceC1190660gyr : this.c.LIZ()) {
            if ((interfaceC1190660gyr instanceof InterfaceC1190650gyq) && (interfaceC1190650gyq = (InterfaceC1190650gyq) interfaceC1190660gyr) != null) {
                interfaceC1190650gyq.onResume();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        InterfaceC1190650gyq interfaceC1190650gyq;
        super.onStart();
        for (InterfaceC1190660gyr interfaceC1190660gyr : this.c.LIZ()) {
            if ((interfaceC1190660gyr instanceof InterfaceC1190650gyq) && (interfaceC1190650gyq = (InterfaceC1190650gyq) interfaceC1190660gyr) != null) {
                interfaceC1190650gyq.onStart();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        InterfaceC1190650gyq interfaceC1190650gyq;
        super.onStop();
        for (InterfaceC1190660gyr interfaceC1190660gyr : this.c.LIZ()) {
            if ((interfaceC1190660gyr instanceof InterfaceC1190650gyq) && (interfaceC1190650gyq = (InterfaceC1190650gyq) interfaceC1190660gyr) != null) {
                interfaceC1190650gyq.onStop();
            }
        }
    }

    @Override // X.InterfaceC1178870gfq
    public final InterfaceC1190660gyr df(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        C781860Uez c781860Uez = this.c;
        c781860Uez.getClass();
        return (InterfaceC1190660gyr) ((LinkedHashMap) c781860Uez.LIZ).get(id);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        InterfaceC1190650gyq interfaceC1190650gyq;
        super.onHiddenChanged(z);
        for (InterfaceC1190660gyr interfaceC1190660gyr : this.c.LIZ()) {
            if ((interfaceC1190660gyr instanceof InterfaceC1190650gyq) && (interfaceC1190650gyq = (InterfaceC1190650gyq) interfaceC1190660gyr) != null) {
                interfaceC1190650gyq.LJ(z);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        InterfaceC1190650gyq interfaceC1190650gyq;
        super.setUserVisibleHint(z);
        for (InterfaceC1190660gyr interfaceC1190660gyr : this.c.LIZ()) {
            if ((interfaceC1190660gyr instanceof InterfaceC1190650gyq) && (interfaceC1190650gyq = (InterfaceC1190650gyq) interfaceC1190660gyr) != null) {
                interfaceC1190650gyq.setUserVisibleHint(z);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        InterfaceC1190650gyq interfaceC1190650gyq;
        super.onCreate(bundle);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        C1190630gyo c1190630gyo = new C1190630gyo(contextRequireContext, this, fragmentActivityRequireActivity, this.c, this.d);
        for (InterfaceC1190660gyr interfaceC1190660gyr : this.c.LIZ()) {
            interfaceC1190660gyr.LIZ(c1190630gyo);
            if ((interfaceC1190660gyr instanceof InterfaceC1190650gyq) && (interfaceC1190650gyq = (InterfaceC1190650gyq) interfaceC1190660gyr) != null) {
                interfaceC1190650gyq.onCreate(bundle);
            }
        }
        Iterator<T> it = this.c.LIZ().iterator();
        while (it.hasNext()) {
            ((InterfaceC1190660gyr) it.next()).LJI(c1190630gyo);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        InterfaceC1190650gyq interfaceC1190650gyq;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        for (InterfaceC1190660gyr interfaceC1190660gyr : this.c.LIZ()) {
            if ((interfaceC1190660gyr instanceof InterfaceC1190650gyq) && (interfaceC1190650gyq = (InterfaceC1190650gyq) interfaceC1190660gyr) != null) {
                interfaceC1190650gyq.onViewCreated(view, bundle);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        InterfaceC1190650gyq interfaceC1190650gyq;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        for (InterfaceC1190660gyr interfaceC1190660gyr : this.c.LIZ()) {
            if ((interfaceC1190660gyr instanceof InterfaceC1190650gyq) && (interfaceC1190650gyq = (InterfaceC1190650gyq) interfaceC1190660gyr) != null) {
                interfaceC1190650gyq.onCreateView(inflater, viewGroup, bundle);
            }
        }
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        C1254780ieH.LIZIZ(this, viewOnCreateView);
        return viewOnCreateView;
    }
}
