package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pTL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1517080pTL {
    public final Function1<String, Unit> LIZ;
    public boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1517080pTL) {
            return CheckNpe.checkEqual(((C1517080pTL) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ECTransferInterceptorParams:%s,%s", LIZ());
    }

    public C1517080pTL(Function1 fallback) {
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        this.LIZ = fallback;
        this.LIZIZ = false;
    }
}
