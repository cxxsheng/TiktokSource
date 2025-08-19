package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SFQ, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SFQ {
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
        if (obj instanceof C0SFQ) {
            return CheckNpe.checkEqual(((C0SFQ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImageCutBean:%s,%s,%s", LIZ());
    }

    public C0SFQ(int i, int i2, String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = path;
    }
}
