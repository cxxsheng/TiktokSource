package X;

import Y.ACallableS409S0100000_22;
import bolts.Task;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aG8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C932290aG8 {
    public final C932260aG5 LIZ;
    public Function1<? super C932290aG8, Unit> LIZIZ;
    public final RunnableC932270aG6 LIZJ;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0aG6] */
    public C932290aG8(C932260aG5 mobParams) {
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        this.LIZ = mobParams;
        this.LIZJ = new Runnable() { // from class: X.0aG6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Task.callInBackground(new ACallableS409S0100000_22(this.a, 18));
            }
        };
    }
}
