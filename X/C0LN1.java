package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0LN1, reason: invalid class name */
/* loaded from: classes6.dex */
public class C0LN1 implements Runnable {
    public CallbackRunnable _d_p;

    public C0LN1() {
        throw null;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (!C833610WgG.LIZ().getBoolean("shouldShowUnreadVideoSwipeUpGuide", true)) {
            return;
        }
        C833610WgG.LIZ().edit().putBoolean("shouldShowUnreadVideoSwipeUpGuide", false).apply();
        throw null;
    }
}
