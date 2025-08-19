package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11Jk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19522511Jk {
    public final Throwable LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19522511Jk) {
            return CheckNpe.checkEqual(((C19522511Jk) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PopViewExceptionMessage:%s,%s", LIZ());
    }

    public C19522511Jk(Throwable throwable, String errorMsg) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        this.LIZ = throwable;
        this.LIZIZ = errorMsg;
    }
}
