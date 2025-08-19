package X;

import Y.ARunnableS177S0200000_46;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AFP, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AFP<Data> implements C1AFQ<Data> {
    public final C1AFQ<Data> LIZ;
    public final Executor LIZIZ;

    @Override // X.C1AFQ
    public final void update(Data data) {
        this.LIZIZ.execute(new ARunnableS177S0200000_46(this, data, 6));
    }

    public C1AFP(C1AFQ<Data> observer, Executor executor) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.LIZ = observer;
        this.LIZIZ = executor;
    }
}
