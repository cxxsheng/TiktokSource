package X;

import android.content.Context;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1E7t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class RunnableC2280461E7t implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ boolean c = true;
    public final /* synthetic */ InterfaceC2280441E7r d;
    public final /* synthetic */ C2280451E7s e;

    @Override // java.lang.Runnable
    public final void run() {
        C2280451E7s c2280451E7s = this.e;
        Context context = this.b;
        String str = this.a;
        c2280451E7s.getClass();
        final C2285481ERb c2285481ERbLIZIZ = C2280451E7s.LIZIZ(context, str);
        if (c2285481ERbLIZIZ == null) {
            return;
        }
        if (this.c) {
            put(this.a, c2285481ERbLIZIZ);
        }
        Worker.postMain(new Runnable() { // from class: X.1E7v
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.b.d.LIZ(c2285481ERbLIZIZ);
            }
        });
    }

    public RunnableC2280461E7t(C2280451E7s c2280451E7s, String str, Context context, InterfaceC2280441E7r interfaceC2280441E7r) {
        this.e = c2280451E7s;
        this.a = str;
        this.b = context;
        this.d = interfaceC2280441E7r;
    }
}
