package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0lDP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class RunnableC1353440lDP implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Function0<Unit> a;

    public RunnableC1353440lDP(Function0<Unit> function0) {
        this.a = function0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.invoke();
    }
}
