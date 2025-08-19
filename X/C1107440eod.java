package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0eod, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1107440eod {
    public float LIZ;
    public float LIZIZ;
    public float LIZJ;
    public float LIZLLL;

    public C1107440eod() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1107440eod) {
            return CheckNpe.checkEqual(((C1107440eod) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AdsorptionArea:%s,%s,%s,%s", LIZ());
    }

    public C1107440eod(int i) {
        this.LIZ = 0.0f;
        this.LIZIZ = 300.0f;
        this.LIZJ = 0.0f;
        this.LIZLLL = 300.0f;
    }
}
