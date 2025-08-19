package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SYz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C727540SYz {
    public final LifecycleOwner LIZ;
    public final HandlerC285110Azi LIZIZ;
    public final C0SZ0 LIZJ;
    public C0SZ2 LIZLLL;

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0SZ0] */
    public C727540SYz(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.LIZ = owner;
        HandlerC285110Azi handlerC285110Azi = new HandlerC285110Azi(owner);
        QmiHandler.setName2(handlerC285110Azi, "Timer_<init>_handler");
        this.LIZIZ = handlerC285110Azi;
        this.LIZJ = new Runnable() { // from class: X.0SZ0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZIZ.postDelayed(this, 16L);
                C0SZ2 c0sz2 = this.a.LIZLLL;
                if (c0sz2 != null) {
                    c0sz2.LIZ();
                }
            }
        };
    }
}
