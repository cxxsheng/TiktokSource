package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LI8, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LI8 {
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
        if (obj instanceof C0LI8) {
            return CheckNpe.checkEqual(((C0LI8) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OpenExtraUtils$OneStageDuration:%s,%s,%s", LIZ());
    }

    public C0LI8(String paramKey, String start, String end) {
        Intrinsics.checkNotNullParameter(paramKey, "paramKey");
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        this.LIZ = paramKey;
        this.LIZIZ = start;
        this.LIZJ = end;
    }
}
