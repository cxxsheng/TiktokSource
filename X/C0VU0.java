package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VU0, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VU0 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0VU0) {
            return CheckNpe.checkEqual(((C0VU0) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LoginGuideParams:%s,%s,%s", LIZ());
    }

    public C0VU0(String enterFrom, String enterMethod) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.LIZ = "like";
        this.LIZIZ = enterFrom;
        this.LIZJ = enterMethod;
    }
}
