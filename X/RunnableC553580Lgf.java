package X;

import android.widget.Toast;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;

/* renamed from: X.0Lgf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC553580Lgf implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;

    public RunnableC553580Lgf(String str) {
        this.a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Toast toast;
        WeakReference<Toast> weakReference = DuxToast.lastShownToast;
        if (weakReference != null && (toast = weakReference.get()) != null) {
            toast.cancel();
        }
        DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), this.a);
    }
}
