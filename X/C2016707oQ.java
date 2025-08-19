package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07oQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2016707oQ {
    public final float LIZ;
    public final float LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2016707oQ) {
            return CheckNpe.checkEqual(((C2016707oQ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ScaleResult:%s,%s", LIZ());
    }

    public C2016707oQ(float f, float f2) {
        this.LIZ = f;
        this.LIZIZ = f2;
    }
}
