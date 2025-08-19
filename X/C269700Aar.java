package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Aar, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C269700Aar {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public C269700Aar() {
        this(0, 7);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C269700Aar) {
            return CheckNpe.checkEqual(((C269700Aar) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiveLinkConfigurationData:%s,%s,%s", LIZ());
    }

    public /* synthetic */ C269700Aar(int i, int i2) {
        this((i2 & 1) != 0 ? 0 : i, 0, 0);
    }

    public C269700Aar(int i, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
    }
}
