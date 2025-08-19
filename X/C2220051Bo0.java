package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1Bo0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2220051Bo0 {
    public float LIZ = C2220061Bo1.LIZ.getDisplayMetrics().density;
    public final float LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2220051Bo0) {
            return CheckNpe.checkEqual(((C2220051Bo0) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TexSize:%s,%s", LIZ());
    }

    public C2220051Bo0(float f, int i) {
        this.LIZIZ = f;
        this.LIZJ = i;
    }
}
