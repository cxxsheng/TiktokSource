package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b0L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C960940b0L {
    public final float LIZ;
    public final double LIZIZ;
    public final double LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Double.valueOf(this.LIZIZ), Double.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C960940b0L) {
            return CheckNpe.checkEqual(((C960940b0L) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HotRoomInfo:%s,%s,%s", LIZ());
    }

    public C960940b0L(float f, double d, double d2) {
        this.LIZ = f;
        this.LIZIZ = d;
        this.LIZJ = d2;
    }
}
