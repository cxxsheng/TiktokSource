package X;

import com.ss.android.ugc.aweme.rips.DIProviderException;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.functions.Function0;

/* renamed from: X.1E60, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1E60 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C2279951E5u a;
    public final /* synthetic */ Function0 b;
    public final /* synthetic */ Class c;
    public final /* synthetic */ C550401yV d;

    public C1E60(C2279951E5u c2279951E5u, Function0 function0, Class cls, C550401yV c550401yV) {
        this.a = c2279951E5u;
        this.b = function0;
        this.c = cls;
        this.d = c550401yV;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final Object objInvoke = this.b.invoke();
        if ((objInvoke instanceof Object) && objInvoke != null) {
            this.a.LIZJ.post(new Runnable() { // from class: X.1E63
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1E60 c1e60 = this.a;
                    c1e60.a.LIZJ(c1e60.d, objInvoke, false);
                }
            });
            return;
        }
        throw new DIProviderException(this.c);
    }
}
