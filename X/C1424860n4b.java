package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0n4b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1424860n4b {
    public final boolean LIZ;
    public final String LIZIZ;

    public C1424860n4b() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1424860n4b) {
            return CheckNpe.checkEqual(((C1424860n4b) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InteractToolDebugConfig:%s,%s", LIZ());
    }

    public /* synthetic */ C1424860n4b(int i) {
        this(false, "");
    }

    public C1424860n4b(boolean z, String debugSchema) {
        Intrinsics.checkNotNullParameter(debugSchema, "debugSchema");
        this.LIZ = z;
        this.LIZIZ = debugSchema;
    }
}
