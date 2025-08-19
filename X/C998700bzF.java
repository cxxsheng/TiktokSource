package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0bzF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C998700bzF {
    public int LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;

    public C998700bzF() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C998700bzF) {
            return CheckNpe.checkEqual(((C998700bzF) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NearbyC2Diamond$AnimUpdateInfo:%s,%s,%s", LIZ());
    }

    public C998700bzF(int i) {
        this.LIZ = 0;
        this.LIZIZ = false;
        this.LIZJ = false;
    }
}
