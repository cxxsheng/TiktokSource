package X;

import android.os.Trace;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.14cZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class RunnableC20346014cZ implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ InterfaceC20345914cY<C> a;

    /* JADX INFO: Incorrect field signature: TC; */
    public final /* synthetic */ InterfaceC20346414cd b;
    public final /* synthetic */ C20345814cX<C> c;

    /* JADX WARN: Incorrect types in method signature: (LX/14cY<TC;>;TC;LX/14cX<TC;>;)V */
    public RunnableC20346014cZ(InterfaceC20345914cY interfaceC20345914cY, InterfaceC20346414cd interfaceC20346414cd, C20345814cX c20345814cX) {
        this.a = interfaceC20345914cY;
        this.b = interfaceC20346414cd;
        this.c = c20345814cX;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VHPreLoader:");
        sb.append(this.a.getClass().getSimpleName());
        Trace.beginSection(StringBuilderCache.release(sb));
        int i = C20346114ca.LIZ[this.b.LIZLLL(this.a.LIZLLL(), this.a.LIZIZ()).ordinal()];
        if (i != 1) {
            if (i != 2) {
                this.a.LIZ(this.c, this.b);
            } else {
                this.c.LIZ(this.b);
            }
            Trace.endSection();
        }
    }
}
