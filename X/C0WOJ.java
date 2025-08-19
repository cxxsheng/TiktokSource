package X;

import android.content.DialogInterface;
import android.os.Handler;
import android.os.Message;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.tt.miniapphost.AppBrandLogger;
import java.lang.ref.WeakReference;

/* renamed from: X.0WOJ, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WOJ implements Handler.Callback {
    public final WeakReference<DialogInterface> a;
    public WeakReference<DialogInterface.OnCancelListener> b;
    public WeakReference<DialogInterface.OnDismissListener> c;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return LIZ(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public C0WOJ(DialogInterface dialogInterface) {
        this.a = new WeakReference<>(dialogInterface);
    }

    public final boolean LIZ(Message message) {
        DialogInterface.OnDismissListener onDismissListener;
        DialogInterface.OnCancelListener onCancelListener;
        int i = message.what;
        if (i != 67) {
            if (i != 68) {
                return false;
            }
            WeakReference<DialogInterface.OnCancelListener> weakReference = this.b;
            if (weakReference != null && (onCancelListener = weakReference.get()) != null) {
                onCancelListener.onCancel(this.a.get());
                AppBrandLogger.d("NoLeakDialog", "NoLeak: onCancel");
            }
            return true;
        }
        WeakReference<DialogInterface.OnDismissListener> weakReference2 = this.c;
        if (weakReference2 != null && (onDismissListener = weakReference2.get()) != null) {
            onDismissListener.onDismiss(this.a.get());
            AppBrandLogger.d("NoLeakDialog", "NoLeak: onDismiss");
        }
        return true;
    }
}
