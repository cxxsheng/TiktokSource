package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0awW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C958570awW {
    public final long LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C958570awW) {
            return CheckNpe.checkEqual(((C958570awW) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DirectModel:%s,%s", LIZ());
    }

    public C958570awW(String toast) {
        Intrinsics.checkNotNullParameter(toast, "toast");
        this.LIZ = 2000L;
        this.LIZIZ = toast;
    }
}
