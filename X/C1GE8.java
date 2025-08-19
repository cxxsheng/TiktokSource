package X;

import com.ss.android.ugc.aweme.cache.processor.LockFailException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GE8, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GE8<C> implements C1GE3<C, Unit> {
    public final C1GEA LIZ;
    public final boolean LIZIZ;

    public C1GE8(C1GEA lock, boolean z) {
        Intrinsics.checkNotNullParameter(lock, "lock");
        this.LIZ = lock;
        this.LIZIZ = z;
    }

    @Override // X.C1GE3
    public final Unit LIZ(C1GE2 pipeline, Object obj) {
        Function1<Throwable, Unit> function1;
        Intrinsics.checkNotNullParameter(pipeline, "pipeline");
        if (this.LIZIZ && this.LIZ.lock()) {
            pipeline.LIZ(obj);
        } else if (!this.LIZIZ) {
            this.LIZ.unlock();
            pipeline.LIZ(obj);
        }
        LockFailException lockFailException = new LockFailException();
        if (pipeline.LIZLLL.compareAndSet(1, -1) && (function1 = pipeline.LIZJ) != null) {
            function1.invoke(lockFailException);
        }
        return Unit.INSTANCE;
    }
}
