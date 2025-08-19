package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0CbU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C321050CbU {
    public final float LIZ = 2.0f;
    public final float LIZIZ = 0.0f;
    public final float LIZJ = 2.0f;
    public final int LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C321050CbU) {
            return CheckNpe.checkEqual(((C321050CbU) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PriceBuilder$Shadow:%s,%s,%s,%s", LIZ());
    }

    public C321050CbU(int i) {
        this.LIZLLL = i;
    }
}
