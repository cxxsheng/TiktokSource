package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UrW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C789630UrW {
    public final double LIZ;
    public final double LIZIZ;

    public C789630UrW() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Double.valueOf(this.LIZ), Double.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C789630UrW) {
            return CheckNpe.checkEqual(((C789630UrW) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ScoreModel:%s,%s", LIZ());
    }

    public /* synthetic */ C789630UrW(int i) {
        this(1.1d, 0.9d);
    }

    public C789630UrW(double d, double d2) {
        this.LIZ = d;
        this.LIZIZ = d2;
    }
}
