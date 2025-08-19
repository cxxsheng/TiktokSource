package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FFR, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FFR {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0FFR) {
            return CheckNpe.checkEqual(((C0FFR) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PageParams:%s,%s,%s,%s", LIZ());
    }

    public C0FFR(String enterFrom, String enterMethod, int i) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.LIZ = enterFrom;
        this.LIZIZ = enterMethod;
        this.LIZJ = i;
        this.LIZLLL = "homepage_familiar";
    }
}
