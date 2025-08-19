package X;

import Y.ACallableS431S0100000_44;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.functions.Function0;

/* renamed from: X.18WA, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18WA implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Function0 a;

    @Override // java.lang.Runnable
    public final void run() {
        C18WZ.LIZIZ.submit(new ACallableS431S0100000_44(this, 24));
    }

    public C18WA(Function0 function0) {
        this.a = function0;
    }
}
