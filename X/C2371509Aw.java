package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

/* renamed from: X.09Aw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2371509Aw {
    public final CoroutineScope LIZ;
    public final Deferred<Boolean> LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2371509Aw) {
            return CheckNpe.checkEqual(((C2371509Aw) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LoginResultContinuation:%s,%s", LIZIZ());
    }

    public C2371509Aw(CoroutineScope coroutineScope, Deferred<Boolean> deferred) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(deferred, "deferred");
        this.LIZ = coroutineScope;
        this.LIZIZ = deferred;
    }

    public static C2371509Aw LIZ(C2371509Aw c2371509Aw, Deferred deferred) {
        CoroutineScope coroutineScope = c2371509Aw.LIZ;
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(deferred, "deferred");
        return new C2371509Aw(coroutineScope, deferred);
    }
}
