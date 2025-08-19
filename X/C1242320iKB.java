package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;

/* renamed from: X.0iKB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1242320iKB {
    public Map<String, String> LIZ;
    public Map<String, String> LIZIZ;
    public Map<String, String> LIZJ;
    public Map<String, String> LIZLLL;

    public C1242320iKB() {
        this(null);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1242320iKB) {
            return CheckNpe.checkEqual(((C1242320iKB) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TrafficExtraInfo:%s,%s,%s,%s", LIZ());
    }

    public C1242320iKB(Object obj) {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
    }
}
