package X;

import android.content.DialogInterface;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.bytedance.timon.scenecontext.api.SceneInfoType;

/* renamed from: X.0WMt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class DialogInterfaceOnDismissListenerC826280WMt implements DialogInterface.OnDismissListener {
    public final DialogInterface.OnDismissListener a;

    public DialogInterfaceOnDismissListenerC826280WMt(DialogInterface.OnDismissListener onDismissListener) {
        this.a = onDismissListener;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        if (this.a == null) {
            return;
        }
        if (dialogInterface != null && C1254720ieB.LIZIZ) {
            boolean zPush = SceneContextTracker.push(dialogInterface, "onDismiss", SceneInfoType.dialog.name());
            this.a.onDismiss(dialogInterface);
            SceneContextTracker.pop(zPush);
            return;
        }
        this.a.onDismiss(dialogInterface);
    }
}
