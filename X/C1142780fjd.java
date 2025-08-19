package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0fjd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1142780fjd {
    public final int LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1142780fjd) {
            return CheckNpe.checkEqual(((C1142780fjd) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BizErrorMonitorHandler$BizResult:%s,%s", LIZ());
    }

    public C1142780fjd() {
        this(0, null);
    }

    public C1142780fjd(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
