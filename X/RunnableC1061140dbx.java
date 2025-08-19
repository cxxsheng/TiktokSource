package X;

import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0dbx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class RunnableC1061140dbx implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ViewOnClickListenerC2360921HNf a;

    public RunnableC1061140dbx(ViewOnClickListenerC2360921HNf viewOnClickListenerC2360921HNf) {
        this.a = viewOnClickListenerC2360921HNf;
    }

    @Override // java.lang.Runnable
    public final void run() {
        KeyboardUtils.openKeyboardImplicit(this.a.LJI());
        this.a.getClass();
    }
}
