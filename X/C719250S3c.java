package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0S3c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C719250S3c {
    public final boolean LIZ;
    public boolean LIZIZ;

    public C719250S3c() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C719250S3c) {
            return CheckNpe.checkEqual(((C719250S3c) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InfiniSubtitleStates:%s,%s", LIZ());
    }

    public C719250S3c(int i) {
        this.LIZ = false;
        this.LIZIZ = false;
    }
}
