package X;

import Y.AObjectS159S0100000_21;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0XvU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class RunnableC868530XvU implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ InterfaceC868560XvX a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ C868340XvB c;

    @Override // java.lang.Runnable
    public final void run() {
        this.a.zp0().observe((LifecycleOwner) this.b, new AObjectS159S0100000_21(this, 388));
    }

    public RunnableC868530XvU(C868340XvB c868340XvB, InterfaceC868560XvX interfaceC868560XvX, Context context) {
        this.c = c868340XvB;
        this.a = interfaceC868560XvX;
        this.b = context;
    }
}
