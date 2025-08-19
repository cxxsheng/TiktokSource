package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0iMb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1243820iMb {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1243820iMb) {
            return CheckNpe.checkEqual(((C1243820iMb) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BPEASpace:%s,%s", LIZ());
    }

    public C1243820iMb(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
