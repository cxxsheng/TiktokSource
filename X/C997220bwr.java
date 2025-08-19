package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0bwr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C997220bwr {
    public final int LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C997220bwr) {
            return CheckNpe.checkEqual(((C997220bwr) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PreMeasureSpec:%s,%s", LIZ());
    }

    public C997220bwr(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
