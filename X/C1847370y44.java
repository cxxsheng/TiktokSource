package X;

import Y.ACallableS423S0100000_36;
import android.content.Context;
import bolts.Continuation;
import bolts.Task;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y44, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1847370y44 extends C1094630eTy {
    public final /* synthetic */ Continuation<Object, Void> LIZ;
    public final /* synthetic */ C1094720eU7 LIZIZ;

    @Override // X.C1094630eTy
    public final void LIZJ(String desc) {
        Intrinsics.checkNotNullParameter(desc, "desc");
        Task.call(new ACallableS423S0100000_36(this.LIZIZ, 1)).continueWith(this.LIZ, Task.UI_THREAD_EXECUTOR);
    }

    public C1847370y44(Continuation<Object, Void> continuation, C1094720eU7 c1094720eU7) {
        this.LIZ = continuation;
        this.LIZIZ = c1094720eU7;
    }

    @Override // X.C1094630eTy
    public final void LIZ(C1094720eU7 config, Context context) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(context, "context");
        Task.call(new ACallableS423S0100000_36(config, 0)).continueWith(this.LIZ, Task.UI_THREAD_EXECUTOR);
    }
}
