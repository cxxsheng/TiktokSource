package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ayo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959990ayo {
    public final int LIZ;
    public final int LIZIZ = 12;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C959990ayo) {
            return CheckNpe.checkEqual(((C959990ayo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CollectListRequestParams:%s,%s", LIZ());
    }

    public C959990ayo(int i) {
        this.LIZ = i;
    }
}
