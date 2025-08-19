package X;

import android.content.DialogInterface;
import java.lang.ref.WeakReference;

/* renamed from: X.0WGh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class DialogInterfaceOnShowListenerC824600WGh implements DialogInterface.OnShowListener {
    public final WeakReference<DialogInterface.OnShowListener> a;

    public DialogInterfaceOnShowListenerC824600WGh(DialogInterface.OnShowListener onShowListener) {
        if (onShowListener != null) {
            this.a = new WeakReference<>(onShowListener);
        }
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        WeakReference<DialogInterface.OnShowListener> weakReference;
        DialogInterface.OnShowListener onShowListener;
        if (dialogInterface != null && (weakReference = this.a) != null && (onShowListener = weakReference.get()) != null) {
            onShowListener.onShow(dialogInterface);
        }
    }
}
