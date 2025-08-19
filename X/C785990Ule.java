package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ule, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C785990Ule {
    public final String LIZ;
    public final int LIZIZ;
    public final long LIZJ;
    public final C13RA LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C785990Ule) {
            return CheckNpe.checkEqual(((C785990Ule) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StreamInfo:%s,%s,%s,%s", LIZ());
    }

    public C785990Ule(String fileHash, int i, long j, C13RA type) {
        Intrinsics.checkNotNullParameter(fileHash, "fileHash");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = fileHash;
        this.LIZIZ = i;
        this.LIZJ = j;
        this.LIZLLL = type;
    }
}
