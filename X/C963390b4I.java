package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.HashSet;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b4I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963390b4I {
    public final String LIZ;
    public final HashSet<String> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C963390b4I) {
            return CheckNpe.checkEqual(((C963390b4I) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PreHandleConfig:%s,%s", LIZ());
    }

    public C963390b4I(HashSet preHandleMethodsWithOutParam, String optSchema) {
        Intrinsics.checkNotNullParameter(optSchema, "optSchema");
        Intrinsics.checkNotNullParameter(preHandleMethodsWithOutParam, "preHandleMethodsWithOutParam");
        this.LIZ = optSchema;
        this.LIZIZ = preHandleMethodsWithOutParam;
    }
}
