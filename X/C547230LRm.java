package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LRm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C547230LRm {
    public final boolean LIZ;
    public final C0LS7 LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C547230LRm) {
            return CheckNpe.checkEqual(((C547230LRm) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FRPostscriptEvent:%s,%s", LIZ());
    }

    public C547230LRm(boolean z, C0LS7 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = z;
        this.LIZIZ = params;
    }
}
