package X;

import android.os.Handler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uor, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C787980Uor {
    public final C0USP LIZ;
    public final Handler LIZIZ;
    public RunnableC788010Uou LIZJ;
    public long LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Long.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C787980Uor) {
            return CheckNpe.checkEqual(((C787980Uor) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NetRequestTypeData:%s,%s,%s,%s", LIZ());
    }

    public C787980Uor(C0USP netRequestConfig, TransmitHandler handler, RunnableC788010Uou requestRunnable) {
        Intrinsics.checkNotNullParameter(netRequestConfig, "netRequestConfig");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(requestRunnable, "requestRunnable");
        this.LIZ = netRequestConfig;
        this.LIZIZ = handler;
        this.LIZJ = requestRunnable;
        this.LIZLLL = 0L;
    }
}
