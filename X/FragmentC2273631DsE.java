package X;

import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.os.Bundle;
import android.view.View;
import com.bytedance.timon.scenecontext.SceneContextTracker;

/* renamed from: X.1DsE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class FragmentC2273631DsE extends Fragment {
    public InterfaceC2273711DsM a;
    public InterfaceC2273721DsN b;

    @Override // android.app.Fragment
    public final void onDestroyView() {
        boolean zPush = SceneContextTracker.push(this, "onDestroyView", "fragment");
        super.onDestroyView();
        InterfaceC2273721DsN interfaceC2273721DsN = this.b;
        if (interfaceC2273721DsN != null) {
            ((C2273731DsO) interfaceC2273721DsN).LJFF.LIZIZ();
        }
        SceneContextTracker.pop(zPush);
    }

    @Override // android.app.Fragment
    public final void onPause() {
        boolean zPush = SceneContextTracker.push(this, "onPause", "fragment");
        super.onPause();
        InterfaceC2273721DsN interfaceC2273721DsN = this.b;
        if (interfaceC2273721DsN != null) {
            ((C2273731DsO) interfaceC2273721DsN).LJFF.LIZJ();
        }
        SceneContextTracker.pop(zPush);
    }

    @Override // android.app.Fragment
    public final void onResume() {
        boolean zPush = SceneContextTracker.push(this, "onResume", "fragment");
        super.onResume();
        InterfaceC2273721DsN interfaceC2273721DsN = this.b;
        if (interfaceC2273721DsN != null) {
            ((C2273731DsO) interfaceC2273721DsN).LJFF.LIZLLL();
        }
        SceneContextTracker.pop(zPush);
    }

    @Override // android.app.Fragment
    public final void onStart() {
        boolean zPush = SceneContextTracker.push(this, "onStart", "fragment");
        super.onStart();
        InterfaceC2273721DsN interfaceC2273721DsN = this.b;
        if (interfaceC2273721DsN != null) {
            ((C2273731DsO) interfaceC2273721DsN).LJFF.LJ();
        }
        SceneContextTracker.pop(zPush);
    }

    @Override // android.app.Fragment
    public final void onStop() {
        boolean zPush = SceneContextTracker.push(this, "onStop", "fragment");
        super.onStop();
        InterfaceC2273721DsN interfaceC2273721DsN = this.b;
        if (interfaceC2273721DsN != null) {
            ((C2273731DsO) interfaceC2273721DsN).LJFF.LJFF();
        }
        SceneContextTracker.pop(zPush);
    }

    @Override // android.app.Fragment
    public final void onDetach() {
        boolean zPush = SceneContextTracker.push(this, "onDetach", "fragment");
        super.onDetach();
        InterfaceC2273711DsM interfaceC2273711DsM = this.a;
        if (interfaceC2273711DsM != null) {
            C2273671DsI c2273671DsI = (C2273671DsI) interfaceC2273711DsM;
            C2273641DsF c2273641DsF = c2273671DsI.LIZIZ;
            Activity activity = c2273641DsF.LIZ;
            C13KM.LIZ.get(activity).remove(c2273641DsF.LIZJ.getTag());
            View view = c2273671DsI.LIZ;
            if (view != null) {
                C2273811DsW.LJFF(view);
            }
        }
        SceneContextTracker.pop(zPush);
    }

    @Override // android.app.Fragment
    public final void onCreate(Bundle bundle) {
        boolean zPush = SceneContextTracker.push(this, "onCreate", "fragment");
        super.onCreate(bundle);
        setRetainInstance(false);
        SceneContextTracker.pop(zPush);
    }

    @Override // android.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        boolean zPush = SceneContextTracker.push(this, "onSaveInstanceState", "fragment");
        super.onSaveInstanceState(bundle);
        InterfaceC2273721DsN interfaceC2273721DsN = this.b;
        if (interfaceC2273721DsN != null) {
            ((C2273731DsO) interfaceC2273721DsN).LIZIZ(bundle);
        }
        SceneContextTracker.pop(zPush);
    }

    @Override // android.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        boolean zPush = SceneContextTracker.push(this, "onActivityCreated", "fragment");
        super.onActivityCreated(bundle);
        InterfaceC2273721DsN interfaceC2273721DsN = this.b;
        if (interfaceC2273721DsN != null) {
            ((C2273731DsO) interfaceC2273721DsN).LIZ(getActivity(), bundle);
        } else {
            FragmentManager fragmentManager = getActivity().getFragmentManager();
            C2273811DsW.LIZ(fragmentManager, fragmentManager.beginTransaction().remove(this), false);
        }
        SceneContextTracker.pop(zPush);
    }
}
