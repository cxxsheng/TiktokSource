package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0g8x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1158480g8x {
    public final boolean LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final int LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, Boolean.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1158480g8x) {
            return CheckNpe.checkEqual(((C1158480g8x) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LuckyCatLynxImpl$Params:%s,%s,%s,%s", LIZ());
    }

    public C1158480g8x() {
        this(false, "default_luckycat", true, 0);
    }

    public C1158480g8x(boolean z, String str, boolean z2, int i) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = z2;
        this.LIZLLL = i;
    }
}
