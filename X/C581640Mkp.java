package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mkp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C581640Mkp {
    public final boolean LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C581640Mkp) {
            return CheckNpe.checkEqual(((C581640Mkp) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("XPlanLottieResManager$LottieRes:%s,%s,%s", LIZ());
    }

    public C581640Mkp(String fileName) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        this.LIZ = false;
        this.LIZIZ = "images";
        this.LIZJ = fileName;
    }
}
