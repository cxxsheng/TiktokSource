package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18C7, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18C7 {
    public final String LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C18C7) {
            return CheckNpe.checkEqual(((C18C7) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DispatchEnsure:%s,%s", LIZ());
    }

    public C18C7(String method) {
        Intrinsics.checkNotNullParameter(method, "method");
        this.LIZ = method;
        this.LIZIZ = 2;
    }
}
