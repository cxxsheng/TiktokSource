package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JCW, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JCW {
    public static final C0JCW LIZJ = new C0JCW(0, "");
    public final int LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0JCW) {
            return CheckNpe.checkEqual(((C0JCW) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ApiCheckResult:%s,%s", LIZ());
    }

    public C0JCW(int i, String resultMsg) {
        Intrinsics.checkNotNullParameter(resultMsg, "resultMsg");
        this.LIZ = i;
        this.LIZIZ = resultMsg;
    }
}
