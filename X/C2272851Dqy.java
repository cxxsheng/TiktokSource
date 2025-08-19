package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dqy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2272851Dqy<R> extends AbstractRunnableC2272891Dr2<R> {
    public CallbackRunnable _d_p;
    public final int h;
    public final Function0<R> i;
    public final Object[] j;
    public final int[] k;

    @Override // X.AbstractRunnableC2272891Dr2
    public final R LJFF() {
        return this.i.invoke();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object[]] */
    @Override // X.AbstractRunnableC2272891Dr2
    public final R LJ() {
        ?? r1;
        ?? r0;
        this.f.incrementAndGet();
        int i = this.h;
        int i2 = 0;
        R r = null;
        for (int i3 = 0; i3 < i; i3++) {
            if (r == null) {
                int[] iArr = this.k;
                if (iArr[i3] == 1 && (r0 = (r1 = this.j)[i3]) != 0) {
                    iArr[i3] = 2;
                    r1[i3] = 0;
                    r = r0;
                }
            }
            i2 += this.k[i3];
        }
        if (i2 > ((this.h * 2) / 3) * 2) {
            C21694619ob.LIZ(this);
        }
        if (r != null) {
            this.e.incrementAndGet();
        }
        return r;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object[]] */
    @Override // X.AbstractRunnableC2272891Dr2
    public final R LIZLLL() {
        ?? r1;
        ?? r0;
        this.f.incrementAndGet();
        int i = this.h;
        int i2 = 0;
        R r = null;
        for (int i3 = 0; i3 < i; i3++) {
            if (r == null) {
                int[] iArr = this.k;
                if (iArr[i3] == 1 && (r0 = (r1 = this.j)[i3]) != 0) {
                    iArr[i3] = 2;
                    r1[i3] = 0;
                    r = r0;
                }
            }
            i2 += this.k[i3];
        }
        if (i2 > ((this.h * 2) / 3) * 2) {
            C21694619ob.LIZ(this);
        }
        if (r != null) {
            this.e.incrementAndGet();
            return r;
        }
        return this.i.invoke();
    }

    @Override // X.AbstractRunnableC2272891Dr2, java.lang.Runnable
    public final void run() {
        int i;
        int i2 = this.d;
        if (i2 == -1) {
            return;
        }
        if (i2 == 1) {
            i = 2;
        } else {
            i = 3;
        }
        this.d = i;
        try {
            int i3 = this.h;
            for (int i4 = 0; i4 < i3; i4++) {
                if (this.k[i4] != 1) {
                    this.j[i4] = LJFF();
                    this.k[i4] = 1;
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.su.poo2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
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
        for (Object obj : this.j) {
            if (obj != null) {
                try {
                    objCreateFailure = clazz.cast(obj);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.li.su.poo2", "chva", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                return Result.m1873isSuccessimpl(objCreateFailure);
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2272851Dqy(int i, Function0<? extends R> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.h = i;
        this.i = action;
        this.j = new Object[i];
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            iArr[i2] = 0;
        }
        this.k = iArr;
        String simpleName = this.i.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        this.g = simpleName;
    }
}
