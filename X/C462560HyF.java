package X;

import android.content.Context;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0HyF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C462560HyF implements InterfaceC462630HyM {
    public final /* synthetic */ Context LIZ;
    public final /* synthetic */ C462490Hy8 LIZIZ;

    public final void LIZ() {
        this.LIZIZ.LIZ.post(new Runnable() { // from class: X.0HyG
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RunnableC462530HyC.b = false;
                this.a.LIZIZ.LJI(true);
            }
        });
    }

    public C462560HyF(C462490Hy8 c462490Hy8, Context context) {
        this.LIZIZ = c462490Hy8;
        this.LIZ = context;
    }
}
