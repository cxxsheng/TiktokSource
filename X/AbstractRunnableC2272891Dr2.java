package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dr2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public abstract class AbstractRunnableC2272891Dr2<R> implements Runnable {
    public CallbackRunnable _d_p;
    public R b;
    public C04MQ c;
    public int d;
    public int a = -1;
    public final AtomicInteger e = new AtomicInteger(0);
    public final AtomicInteger f = new AtomicInteger(0);
    public String g = "unknown";

    public abstract R LJFF();

    public void LJI() {
    }

    public int LIZJ() {
        if (this.a == -1) {
            this.a = C2272901Dr3.LIZ.getAndAdd(1);
        }
        return this.a;
    }

    public R LJ() {
        this.f.incrementAndGet();
        if (this.d == 4) {
            this.d = 5;
            if (this.b != null) {
                this.e.incrementAndGet();
            }
            return this.b;
        }
        return null;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.d != 1) {
            return;
        }
        this.d = 2;
        this.b = LJFF();
        this.d = 4;
    }

    public R LIZLLL() {
        this.f.incrementAndGet();
        if (this.d == 4) {
            this.d = 5;
            if (this.b != null) {
                this.e.incrementAndGet();
            }
            R r = this.b;
            if (r == null) {
                return LJFF();
            }
            return r;
        }
        return LJFF();
    }

    public void LIZ(C04MQ lifecycle) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.c = lifecycle;
        this.d = 1;
    }

    public <T> boolean LIZIZ(Class<T> clazz) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        R r = this.b;
        if (r == null) {
            return false;
        }
        try {
            objCreateFailure = clazz.cast(r);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.su.acc16", "chva", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        return Result.m1873isSuccessimpl(objCreateFailure);
    }
}
