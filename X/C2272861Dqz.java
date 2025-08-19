package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dqz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2272861Dqz<R> extends C2272831Dqw<R> {
    public CallbackRunnable _d_p;
    public final int o;
    public final Object[] p;
    public final int[] q;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object[]] */
    @Override // X.AbstractRunnableC2272891Dr2
    public final R LIZLLL() {
        ?? r1;
        ?? r0;
        this.f.incrementAndGet();
        int i = this.o;
        int i2 = 0;
        R r = null;
        for (int i3 = 0; i3 < i; i3++) {
            if (r == null) {
                int[] iArr = this.q;
                if (iArr[i3] == 1 && (r0 = (r1 = this.p)[i3]) != 0) {
                    iArr[i3] = 2;
                    r1[i3] = 0;
                    r = r0;
                }
            }
            i2 += this.q[i3];
        }
        if (i2 > ((this.o * 2) / 3) * 2) {
            C21694619ob.LIZ(this);
        }
        if (r != null) {
            this.e.incrementAndGet();
            return r;
        }
        return LJFF();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object[]] */
    @Override // X.AbstractRunnableC2272891Dr2
    public final R LJ() {
        ?? r1;
        ?? r0;
        this.f.incrementAndGet();
        int i = this.o;
        int i2 = 0;
        R r = null;
        for (int i3 = 0; i3 < i; i3++) {
            if (r == null) {
                int[] iArr = this.q;
                if (iArr[i3] == 1 && (r0 = (r1 = this.p)[i3]) != 0) {
                    iArr[i3] = 2;
                    r1[i3] = 0;
                    r = r0;
                }
            }
            i2 += this.q[i3];
        }
        if (i2 > ((this.o * 2) / 3) * 2) {
            C21694619ob.LIZ(this);
        }
        if (r != null) {
            this.e.incrementAndGet();
            return r;
        }
        return LJFF();
    }

    @Override // X.AbstractRunnableC2272891Dr2, java.lang.Runnable
    public final void run() {
        int i = this.d;
        int i2 = 2;
        if (i != 2 && i != 3 && i != -1) {
            if (i != 1) {
                i2 = 3;
            }
            this.d = i2;
            try {
                int i3 = this.o;
                for (int i4 = 0; i4 < i3; i4++) {
                    if (this.q[i4] != 1) {
                        this.p[i4] = LJFF();
                        this.q[i4] = 1;
                    }
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.su.sum2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            this.d = 4;
        }
    }

    @Override // X.AbstractRunnableC2272891Dr2
    public final <T> boolean LIZIZ(Class<T> clazz) {
        Object obj;
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (this.o <= 0 || (obj = this.p[0]) == null) {
            return false;
        }
        try {
            objCreateFailure = clazz.cast(obj);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.su.sum2", "chva", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        return Result.m1873isSuccessimpl(objCreateFailure);
    }

    public /* synthetic */ C2272861Dqz(int i, Function0 function0) {
        this(i, 1, 0, 3, function0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2272861Dqz(int i, int i2, int i3, int i4, Function0<? extends R> action) {
        super(i, i2, i3, action);
        Intrinsics.checkNotNullParameter(action, "action");
        this.o = i4;
        this.p = new Object[i4];
        int[] iArr = new int[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            iArr[i5] = 0;
        }
        this.q = iArr;
    }
}
