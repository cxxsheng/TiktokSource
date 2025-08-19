package X;

import android.view.View;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.15ii, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class RunnableC20638915ii implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C20638515ie a;
    public final /* synthetic */ View b;
    public final /* synthetic */ int c;
    public final /* synthetic */ float d;

    public RunnableC20638915ii(C20638515ie c20638515ie, View view, int i, float f) {
        this.a = c20638515ie;
        this.b = view;
        this.c = i;
        this.d = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.LIZ(this.b, this.d, this.c);
    }
}
