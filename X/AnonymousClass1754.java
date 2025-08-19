package X;

import X.AnonymousClass1762;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;

/* renamed from: X.1754, reason: invalid class name */
/* loaded from: classes39.dex */
public abstract class AnonymousClass1754<T extends AnonymousClass1762> extends C04YA implements InterfaceC292790BSw {
    public InterfaceC210136174x c;
    public final String d = getClass().getName();
    public T e;

    public ViewGroup BV() {
        return null;
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/revlink/impl/control/dialog/RevInteractDialogFragmentBaseContract$View";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "RevInteractDialogFragmentBaseContract$View";
    }

    public abstract String getTitle();

    public abstract float wV();

    public View xV() {
        return null;
    }

    public View zV() {
        return null;
    }

    public Boolean CV() {
        return Boolean.TRUE;
    }

    public <S> InterfaceC1631180sRN<S> uV() {
        return C1634230sWI.LJFF(this.c.getLifecycleOwner());
    }

    public final <R> InterfaceC1631180sRN<R> vV() {
        C1634400sWZ c1634400sWZLIZJ = C1634400sWZ.LIZJ(this.c.getLifecycleOwner(), Lifecycle.Event.ON_DESTROY);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        return C1634230sWI.LIZ(c1634400sWZLIZJ, new C945080aal());
    }

    public int AV(View view) {
        return C1621630sBy.LIZJ(56.0f);
    }
}
