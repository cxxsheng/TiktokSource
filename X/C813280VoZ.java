package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0VoZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C813280VoZ {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final C813270VoY LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C813280VoZ) {
            return CheckNpe.checkEqual(((C813280VoZ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AttestationRequest:%s,%s,%s,%s,%s", LIZ());
    }

    public C813280VoZ() {
        this("", "", "", "", null);
    }

    public C813280VoZ(String str, String str2, String str3, String str4, C813270VoY c813270VoY) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = c813270VoY;
    }
}
