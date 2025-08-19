package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Tg1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C757020Tg1 {
    public final int LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C757020Tg1) {
            return CheckNpe.checkEqual(((C757020Tg1) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CutSameVideoResolution:%s,%s", LIZ());
    }

    public C757020Tg1(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
