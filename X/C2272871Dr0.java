package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dr0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2272871Dr0<R> extends AbstractRunnableC2272891Dr2<R> {
    public CallbackRunnable _d_p;
    public final int h;
    public final Function0<R> i;
    public final Function1<R, Unit> j;
    public final Object[] k;
    public final int[] l;

    @Override // X.AbstractRunnableC2272891Dr2
    public final R LJFF() {
        return this.i.invoke();
    }

    @Override // X.AbstractRunnableC2272891Dr2
    public final R LIZLLL() {
        this.f.incrementAndGet();
        int i = this.h;
        R r = null;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            if (r == null) {
                int[] iArr = this.l;
                if (iArr[i3] == 1) {
                    r = (R) this.k[i3];
                    iArr[i3] = 2;
                }
            }
            i2 += this.l[i3];
        }
        if (i2 == this.h * 2) {
            this.d = 5;
        }
        if (r != null) {
            this.e.incrementAndGet();
            return r;
        }
        return this.i.invoke();
    }

    @Override // X.AbstractRunnableC2272891Dr2
    public final R LJ() {
        this.f.incrementAndGet();
        int i = this.h;
        R r = null;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            if (r == null) {
                int[] iArr = this.l;
                if (iArr[i3] == 1) {
                    r = (R) this.k[i3];
                    iArr[i3] = 2;
                }
            }
            i2 += this.l[i3];
        }
        if (i2 == this.h * 2) {
            this.d = 5;
        }
        if (r != null) {
            this.e.incrementAndGet();
        }
        return r;
    }

    @Override // X.AbstractRunnableC2272891Dr2, java.lang.Runnable
    public final void run() {
        if (this.d != 1) {
            return;
        }
        this.d = 2;
        try {
            int i = this.h;
            for (int i2 = 0; i2 < i; i2++) {
                this.k[i2] = LJFF();
                this.l[i2] = 1;
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.su.mul34", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        this.d = 4;
    }

    @Override // X.AbstractRunnableC2272891Dr2
    public final <T> boolean LIZIZ(Class<T> clazz) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (this.h <= 0) {
            return false;
        }
        for (Object obj : this.k) {
            if (obj != null) {
                try {
                    objCreateFailure = clazz.cast(obj);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.li.su.mul34", "chva", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                return Result.m1873isSuccessimpl(objCreateFailure);
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2272871Dr0(int i, Function0<? extends R> action, Function1<? super R, Unit> recovery) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(recovery, "recovery");
        this.h = i;
        this.i = action;
        this.j = recovery;
        this.k = new Object[i];
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            iArr[i2] = 0;
        }
        this.l = iArr;
        String simpleName = this.i.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        this.g = simpleName;
    }
}
