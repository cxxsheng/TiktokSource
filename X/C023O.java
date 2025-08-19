package X;

import android.os.Handler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.023O, reason: invalid class name */
/* loaded from: classes.dex */
public final class C023O {
    public final Handler LIZ;
    public final Runnable LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C023O) {
            return CheckNpe.checkEqual(((C023O) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PostDelayTask:%s,%s", LIZ());
    }

    public C023O(TransmitHandler handler, Runnable runnable) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        this.LIZ = handler;
        this.LIZIZ = runnable;
    }
}
