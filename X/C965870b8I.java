package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b8I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C965870b8I {
    public final String LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C965870b8I) {
            return CheckNpe.checkEqual(((C965870b8I) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HalfChangeHeightEvent:%s,%s", LIZ());
    }

    public C965870b8I(String openSessionId, int i) {
        Intrinsics.checkNotNullParameter(openSessionId, "openSessionId");
        this.LIZ = openSessionId;
        this.LIZIZ = i;
    }
}
