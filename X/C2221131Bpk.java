package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1Bpk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2221131Bpk {
    public static final C2221131Bpk LIZIZ = new C2221131Bpk(-1);
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2221131Bpk) {
            return CheckNpe.checkEqual(((C2221131Bpk) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BlockIdentifier:%s", LIZ());
    }

    public C2221131Bpk(int i) {
        this.LIZ = i;
    }
}
