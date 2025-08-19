package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0iMd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1243840iMd {
    public final int LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1243840iMd) {
            return CheckNpe.checkEqual(((C1243840iMd) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CallInterceptor$ApiControlResult:%s,%s", LIZ());
    }

    public final boolean LIZIZ() {
        if (this.LIZ != 0) {
            return true;
        }
        return false;
    }

    public C1243840iMd(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
