package X;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RUD, reason: invalid class name */
/* loaded from: classes9.dex */
public abstract class C0RUD<Param, Target> {
    public final Param LIZ;
    public final AtomicInteger LIZIZ;
    public final AtomicBoolean LIZJ;
    public C0RUK LIZLLL;

    public abstract void LIZIZ(C0RUE c0rue);

    public abstract boolean LIZJ();

    public final void LIZ(C0RUE callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!this.LIZJ.get()) {
            this.LIZJ.set(true);
            callback.getClass();
        }
        if (LIZJ()) {
            this.LIZIZ.set(3);
            callback.LIZ(this);
        } else {
            this.LIZIZ.set(2);
            LIZIZ(callback);
        }
    }

    public C0RUD(String mTaskId, Param param) {
        Intrinsics.checkNotNullParameter(mTaskId, "mTaskId");
        this.LIZ = param;
        AtomicInteger atomicInteger = new AtomicInteger(-1);
        this.LIZIZ = atomicInteger;
        this.LIZJ = new AtomicBoolean(false);
        atomicInteger.set(0);
    }
}
