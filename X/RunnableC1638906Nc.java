package X;

import android.view.View;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.06Nc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class RunnableC1638906Nc implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ View a;

    public RunnableC1638906Nc(View view) {
        this.a = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.sendAccessibilityEvent(128);
    }
}
