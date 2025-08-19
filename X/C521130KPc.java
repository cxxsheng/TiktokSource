package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KPc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C521130KPc {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C521130KPc) {
            return CheckNpe.checkEqual(((C521130KPc) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FileInfo:%s,%s,%s", LIZ());
    }

    public C521130KPc(String filePath, String debugInfo, String hash) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(debugInfo, "debugInfo");
        Intrinsics.checkNotNullParameter(hash, "hash");
        this.LIZ = filePath;
        this.LIZIZ = debugInfo;
        this.LIZJ = hash;
    }
}
