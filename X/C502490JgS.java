package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.HashMap;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JgS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C502490JgS {
    public final Runnable LIZ;
    public final HashMap<String, String> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C502490JgS) {
            return CheckNpe.checkEqual(((C502490JgS) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DelayMsg:%s,%s", LIZ());
    }

    public C502490JgS(RunnableC786560UmZ runnable, HashMap msg) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZ = runnable;
        this.LIZIZ = msg;
    }
}
