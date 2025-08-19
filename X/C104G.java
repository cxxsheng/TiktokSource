package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.104G, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C104G extends C104I {
    public final boolean LIZIZ;
    public final Throwable LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C104G) {
            return CheckNpe.checkEqual(((C104G) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RecUserState$Error:%s,%s", LIZ());
    }

    public C104G(Throwable throwable, boolean z) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        this.LIZIZ = z;
        this.LIZJ = throwable;
    }
}
