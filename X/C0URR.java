package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0URR, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0URR {
    public int LIZ;
    public int LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;

    public C0URR() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0URR) {
            return CheckNpe.checkEqual(((C0URR) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Stroke:%s,%s,%s,%s", LIZ());
    }

    public C0URR(int i) {
        this.LIZ = -1;
        this.LIZIZ = -1;
        this.LIZJ = 0.0f;
        this.LIZLLL = 0.0f;
    }
}
