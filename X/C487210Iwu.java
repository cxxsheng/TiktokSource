package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Iwu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C487210Iwu {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C487210Iwu) {
            return CheckNpe.checkEqual(((C487210Iwu) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IPhoneNumberManager$LocalPhoneNumberToken:%s,%s,%s", LIZ());
    }

    public C487210Iwu(String verifyToken, String from, int i) {
        Intrinsics.checkNotNullParameter(verifyToken, "verifyToken");
        Intrinsics.checkNotNullParameter(from, "from");
        this.LIZ = verifyToken;
        this.LIZIZ = from;
        this.LIZJ = i;
    }
}
