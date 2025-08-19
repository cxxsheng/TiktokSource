package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0sni, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1645030sni {
    public long LIZ = 0;
    public long LIZIZ = 0;
    public long LIZJ = 0;
    public long LIZLLL = 0;
    public long LJ = 0;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1645030sni) {
            return CheckNpe.checkEqual(((C1645030sni) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GiftEventTime:%s,%s,%s,%s,%s", LIZ());
    }
}
