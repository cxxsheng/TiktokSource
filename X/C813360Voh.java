package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Voh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C813360Voh {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final AbstractC813420Von LIZLLL;
    public final boolean LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C813360Voh) {
            return CheckNpe.checkEqual(((C813360Voh) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AttestationInfo:%s,%s,%s,%s,%s", LIZ());
    }

    public C813360Voh(String str, String str2, String str3, AbstractC813420Von abstractC813420Von, boolean z) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = abstractC813420Von;
        this.LJ = z;
    }
}
