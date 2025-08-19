package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iW3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1249680iW3 {
    public boolean LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1249680iW3) {
            return CheckNpe.checkEqual(((C1249680iW3) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RecordsCache$Record:%s,%s", LIZ());
    }

    public C1249680iW3(boolean z, String result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.LIZ = z;
        this.LIZIZ = result;
    }
}
