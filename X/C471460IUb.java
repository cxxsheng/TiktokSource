package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;

/* renamed from: X.0IUb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C471460IUb {
    public final int LIZ;
    public final int LIZIZ;
    public final Set<String> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C471460IUb) {
            return CheckNpe.checkEqual(((C471460IUb) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FloatingViewEvent:%s,%s,%s", LIZ());
    }

    public C471460IUb(int i, int i2) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = linkedHashSet;
    }
}
