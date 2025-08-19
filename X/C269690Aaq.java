package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Aaq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C269690Aaq {
    public final boolean LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final C04YE<Boolean> LJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C269690Aaq) {
            return CheckNpe.checkEqual(((C269690Aaq) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VideoChorusToggleModel:%s,%s,%s,%s,%s", LIZ());
    }

    public C269690Aaq(boolean z, int i, int i2, String source, C04YE<Boolean> callback) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = source;
        this.LJ = callback;
    }
}
