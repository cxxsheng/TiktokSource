package X;

import android.content.DialogInterface;
import android.view.KeyEvent;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05xj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class DialogInterfaceOnKeyListenerC1564805xj implements DialogInterface.OnKeyListener {
    public final WeakReference<DialogInterface.OnKeyListener> a;

    public DialogInterfaceOnKeyListenerC1564805xj(WeakReference<DialogInterface.OnKeyListener> weakReference) {
        Intrinsics.checkNotNullParameter(weakReference, "weakReference");
        this.a = weakReference;
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialog, int i, KeyEvent event) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.a.get() == null) {
            return false;
        }
        DialogInterface.OnKeyListener onKeyListener = this.a.get();
        Intrinsics.checkNotNull(onKeyListener);
        return onKeyListener.onKey(dialog, i, event);
    }
}
