package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.1Cp2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class RunnableC2246171Cp2 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Function0<Unit> a;
    public final /* synthetic */ C2246141Coz b;

    public RunnableC2246171Cp2(Function0<Unit> function0, C2246141Coz c2246141Coz) {
        this.a = function0;
        this.b = c2246141Coz;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Function0<Unit> function0 = this.a;
        if (function0 != null) {
            function0.invoke();
        }
        C2246141Coz c2246141Coz = this.b;
        if (c2246141Coz.LJIIJJI) {
            c2246141Coz.LJIIIZ.enterCurrentConversation(0);
        }
    }
}
