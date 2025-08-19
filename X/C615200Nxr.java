package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nxr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C615200Nxr {
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ, Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C615200Nxr) {
            return CheckNpe.checkEqual(((C615200Nxr) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("WindowUIConfig$TextExtra:%s,%s,%s,%s", LIZ());
    }

    public C615200Nxr(int i, int i2, String text, boolean z) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = text;
        this.LIZLLL = z;
    }
}
