package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nzb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C616280Nzb {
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
        if (obj instanceof C616280Nzb) {
            return CheckNpe.checkEqual(((C616280Nzb) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UIConfig$TextExtra:%s,%s,%s,%s", LIZ());
    }

    public C616280Nzb(int i, int i2, String text, boolean z) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = text;
        this.LIZLLL = z;
    }
}
