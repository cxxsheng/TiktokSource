package X;

import android.app.Dialog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0Iyh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC488320Iyh implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Dialog a;

    @Override // java.lang.Runnable
    public final void run() {
        this.a.dismiss();
    }

    public RunnableC488320Iyh(Dialog dialog) {
        this.a = dialog;
    }
}
