package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b25, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962020b25 {
    public boolean LIZ;
    public int LIZIZ;
    public String LIZJ;

    public C962020b25() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C962020b25) {
            return CheckNpe.checkEqual(((C962020b25) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DataPatchServiceV4$SyncIdPatchResult:%s,%s,%s", LIZ());
    }

    public C962020b25(int i) {
        this.LIZ = false;
        this.LIZIZ = 0;
        this.LIZJ = "";
    }
}
