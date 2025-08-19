package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yvg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1880610yvg {
    public final ArrayList<C1880570yvc> LIZ;
    public AbstractC1880740yvt LIZIZ;
    public AbstractC1880740yvt LIZJ;
    public InterfaceC1880560yvb LIZLLL;

    public final void LIZIZ() {
        InterfaceC1880560yvb interfaceC1880560yvb = this.LIZLLL;
        if (interfaceC1880560yvb != null) {
            interfaceC1880560yvb.LIZ(new ArrayList<>(this.LIZ));
        }
    }

    public final void LIZ() {
        LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("back, thread ");
        sb.append(ThreadMethodProxy.currentThread().getName());
        C1879660yu9.LIZJ("ProcessContext", StringBuilderCache.release(sb));
    }

    public final void LIZJ(InterfaceC1880560yvb callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        synchronized (this) {
            this.LIZLLL = callback;
        }
    }

    public C1880610yvg(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        this.LIZ = new ArrayList<>();
        C1880680yvn c1880680yvn = C1880680yvn.LIZ;
        this.LIZIZ = c1880680yvn;
        this.LIZJ = c1880680yvn;
    }
}
