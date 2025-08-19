package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FDp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C390740FDp {
    public final String LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C390740FDp) {
            return CheckNpe.checkEqual(((C390740FDp) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ButtonStateConfig:%s,%s,%s,%s", LIZ());
    }

    public C390740FDp() {
        this("", false, 0, 0);
    }

    public C390740FDp(String text, boolean z, int i, int i2) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZ = text;
        this.LIZIZ = z;
        this.LIZJ = i;
        this.LIZLLL = i2;
    }
}
