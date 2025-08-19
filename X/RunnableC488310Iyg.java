package X;

import android.app.Dialog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0Iyg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC488310Iyg implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Dialog a;

    @Override // java.lang.Runnable
    public final void run() {
        this.a.dismiss();
    }

    public RunnableC488310Iyg(Dialog dialog) {
        this.a = dialog;
    }
}
