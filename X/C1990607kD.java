package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07kD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1990607kD {
    public String LIZ;
    public float LIZIZ;

    public C1990607kD() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Float.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1990607kD) {
            return CheckNpe.checkEqual(((C1990607kD) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TextSubLine:%s,%s", LIZ());
    }

    public C1990607kD(int i) {
        this.LIZ = "";
        this.LIZIZ = 0.0f;
    }
}
