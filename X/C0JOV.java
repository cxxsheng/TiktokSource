package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0JOV, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JOV {
    public boolean LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;

    public C0JOV() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0JOV) {
            return CheckNpe.checkEqual(((C0JOV) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SensitiveServiceImpl$UpdateCorpusChainStateRecord:%s,%s,%s", LIZ());
    }

    public C0JOV(int i) {
        this.LIZ = false;
        this.LIZIZ = false;
        this.LIZJ = false;
    }
}
