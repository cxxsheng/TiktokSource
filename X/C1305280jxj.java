package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0jxj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1305280jxj {
    public int LIZ;
    public int LIZIZ;

    public C1305280jxj() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1305280jxj) {
            return CheckNpe.checkEqual(((C1305280jxj) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DetailPositionRecord:%s,%s", LIZ());
    }

    public C1305280jxj(int i) {
        this.LIZ = 0;
        this.LIZIZ = 0;
    }
}
