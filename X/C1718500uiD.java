package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0uiD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1718500uiD {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1718500uiD) {
            return CheckNpe.checkEqual(((C1718500uiD) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BaseInputBarChannel$CustomLayoutParams:%s,%s,%s", LIZ());
    }

    public C1718500uiD(int i, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
    }
}
