package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Kds, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C526370Kds {
    public final String LIZ;
    public final Long LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C526370Kds) {
            return CheckNpe.checkEqual(((C526370Kds) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GeckoBuildInManager$GeckoBuildInPath:%s,%s,%s", LIZ());
    }

    public C526370Kds(String str, Long l, String str2) {
        this.LIZ = str;
        this.LIZIZ = l;
        this.LIZJ = str2;
    }
}
