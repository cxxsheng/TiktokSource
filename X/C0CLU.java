package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CLU, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CLU {
    public final C0CLA LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0CLU) {
            return CheckNpe.checkEqual(((C0CLU) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Listener:%s,%s", LIZ());
    }

    public C0CLU(C0CLA listener, boolean z) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = listener;
        this.LIZIZ = z;
    }
}
