package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0zbx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1906820zbx {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public C1906820zbx() {
        this(null, 31);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1906820zbx) {
            return CheckNpe.checkEqual(((C1906820zbx) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ViewInfo:%s,%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C1906820zbx(String str, int i) {
        this((i & 1) != 0 ? null : str, null, null, null, null);
    }

    public C1906820zbx(String str, String str2, String str3, String str4, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
    }
}
