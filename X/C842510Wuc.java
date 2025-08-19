package X;

import android.os.Handler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wuc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C842510Wuc {
    public final Handler LIZ;
    public final boolean LIZIZ;

    public final void LIZ(final Function0<Unit> runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (this.LIZIZ) {
            runnable.invoke();
        } else {
            this.LIZ.post(new Runnable(runnable) { // from class: X.0Wud
                public CallbackRunnable _d_p;
                public final /* synthetic */ Function0 a;

                {
                    Intrinsics.checkNotNullParameter(runnable, "function");
                    this.a = runnable;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.a.invoke();
                }
            });
        }
    }

    public C842510Wuc(Handler handler, boolean z) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.LIZ = handler;
        this.LIZIZ = z;
    }
}
