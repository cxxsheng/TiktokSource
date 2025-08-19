package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0kPX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1322520kPX {
    public static final /* synthetic */ int LIZLLL = 0;
    public int LIZ;
    public int LIZIZ;
    public final long LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1322520kPX) {
            return CheckNpe.checkEqual(((C1322520kPX) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PreferenceTagShowInfo:%s,%s,%s", LIZ());
    }

    public C1322520kPX(int i, int i2, long j) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = j;
    }
}
