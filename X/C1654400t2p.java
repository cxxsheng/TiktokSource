package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0t2p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1654400t2p {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final String LJ;

    public C1654400t2p() {
        this(false, false, false, 31);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1654400t2p) {
            return CheckNpe.checkEqual(((C1654400t2p) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HorizonSlidesRootConfig:%s,%s,%s,%s,%s", LIZ());
    }

    public C1654400t2p(boolean z, boolean z2, boolean z3, int i) {
        String eventType;
        z = (i & 1) != 0 ? false : z;
        z2 = (i & 2) != 0 ? false : z2;
        z3 = (i & 4) != 0 ? false : z3;
        if ((i & 16) != 0) {
            eventType = "";
        } else {
            eventType = null;
        }
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = false;
        this.LJ = eventType;
    }
}
