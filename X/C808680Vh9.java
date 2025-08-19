package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vh9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C808680Vh9 {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C808680Vh9) {
            return CheckNpe.checkEqual(((C808680Vh9) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VcdGuideResult:%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C808680Vh9(boolean z, boolean z2) {
        this(z, z2, 0, "");
    }

    public C808680Vh9(boolean z, boolean z2, int i, String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = i;
        this.LIZLLL = errorMessage;
    }
}
