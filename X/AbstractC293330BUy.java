package X;

import X.C0BWX;
import android.view.ViewGroup;

/* renamed from: X.0BUy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public abstract class AbstractC293330BUy<T extends C0BWX> extends C04YA implements InterfaceC292790BSw {
    public C0BVC c;
    public final String d = getClass().getName();
    public T e;

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/livepkaudience/dialog/RevInteractDialogFragmentBaseContract$View";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "RevInteractDialogFragmentBaseContract$View";
    }

    public abstract String getTitle();

    public abstract float uV();

    public ViewGroup vV() {
        return null;
    }
}
