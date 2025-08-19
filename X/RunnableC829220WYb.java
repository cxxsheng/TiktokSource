package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0WYb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class RunnableC829220WYb implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Function1<Boolean, Unit> a;

    /* JADX WARN: Multi-variable type inference failed */
    public RunnableC829220WYb(Function1<? super Boolean, Unit> function1) {
        this.a = function1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (!C0XJ6.LIZJ.isEmpty()) {
            this.a.invoke(Boolean.TRUE);
        }
    }
}
