package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0eOT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1091220eOT {
    public String LIZ = "";
    public boolean LIZIZ = false;
    public boolean LIZJ = false;
    public boolean LIZLLL = false;
    public long LJ = 0;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Long.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1091220eOT) {
            return CheckNpe.checkEqual(((C1091220eOT) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LPPConfigTipsRepo$LPPTipsModel:%s,%s,%s,%s,%s", LIZ());
    }
}
