package X;

import android.os.AsyncTask;
import com.ss.android.ugc.bytex.async.stack.delegate.hook.AsyncTaskHook;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0roY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1607110roY {
    public int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final InterfaceC1607100roX LIZLLL;
    public final Executor LJ;

    public C1607110roY() {
        this(0, 0, null, 31);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1607110roY) {
            return CheckNpe.checkEqual(((C1607110roY) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AbsBarrage$Config:%s,%s,%s,%s,%s", LIZ());
    }

    public C1607110roY(int i, int i2, C1607030roQ c1607030roQ, int i3) {
        Executor executorDelegateExecutor;
        i = (i3 & 1) != 0 ? 255 : i;
        i2 = (i3 & 2) != 0 ? 0 : i2;
        InterfaceC1607100roX interfaceC1607100roX = (i3 & 8) != 0 ? C1607050roS.LIZIZ : c1607030roQ;
        if ((i3 & 16) != 0) {
            executorDelegateExecutor = AsyncTaskHook.delegateExecutor(AsyncTask.THREAD_POOL_EXECUTOR);
            Intrinsics.checkExpressionValueIsNotNull(executorDelegateExecutor, "AsyncTask.THREAD_POOL_EXECUTOR");
        } else {
            executorDelegateExecutor = null;
        }
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = 0;
        this.LIZLLL = interfaceC1607100roX;
        this.LJ = executorDelegateExecutor;
    }
}
