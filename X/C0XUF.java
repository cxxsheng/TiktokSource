package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XUF, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XUF {
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0XUF) {
            return CheckNpe.checkEqual(((C0XUF) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SLOStatistic$Result:%s,%s,%s", LIZ());
    }

    public C0XUF(int i, int i2, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = message;
    }
}
