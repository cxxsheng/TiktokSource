package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FpF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C406020FpF {
    public final String LIZ;
    public final boolean LIZIZ;
    public final long LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C406020FpF) {
            return CheckNpe.checkEqual(((C406020FpF) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("JSFileCacheModel:%s,%s,%s", LIZ());
    }

    public C406020FpF(String filePath, boolean z, long j) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        this.LIZ = filePath;
        this.LIZIZ = z;
        this.LIZJ = j;
    }
}
