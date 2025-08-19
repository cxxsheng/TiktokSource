package X;

import android.app.Dialog;
import com.bytedance.android.uicomponent.loading.UIProgressDialog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0nRT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class RunnableC1439040nRT implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Dialog a;

    public RunnableC1439040nRT(UIProgressDialog uIProgressDialog) {
        this.a = uIProgressDialog;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.dismiss();
    }
}
