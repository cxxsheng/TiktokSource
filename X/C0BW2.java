package X;

import X.AbstractC293610BWa;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;

/* renamed from: X.0BW2, reason: invalid class name */
/* loaded from: classes52.dex */
public abstract class C0BW2<T extends AbstractC293610BWa> extends C04YA implements InterfaceC292790BSw {
    public C0BUS c;
    public final String d = getClass().getName();
    public T e;

    public void AV() {
    }

    public void BV() {
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/liveinteract/linkpanel/contract/InteractDialogFragmentBaseContract$View";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "InteractDialogFragmentBaseContract$View";
    }

    public abstract String getTitle();

    public abstract float vV();

    public View wV() {
        return null;
    }

    public View xV() {
        return null;
    }

    public ViewGroup zV() {
        return null;
    }

    public final <R> InterfaceC1631180sRN<R> uV() {
        C1634400sWZ c1634400sWZLIZJ = C1634400sWZ.LIZJ(this.c.getLifecycleOwner(), Lifecycle.Event.ON_DESTROY);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        return C1634230sWI.LIZ(c1634400sWZLIZJ, new C945080aal());
    }
}
