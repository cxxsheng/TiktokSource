package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YE1, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YE1 {
    public final Number LIZ;
    public final Number LIZIZ;
    public final Number LIZJ;
    public final Number LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0YE1) {
            return CheckNpe.checkEqual(((C0YE1) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("XOpenSchemaWithSearchAnchorMethod$SearchExtraAnchor:%s,%s,%s,%s", LIZ());
    }

    public C0YE1(Number left, Number top, Number width, Number height) {
        Intrinsics.checkNotNullParameter(left, "left");
        Intrinsics.checkNotNullParameter(top, "top");
        Intrinsics.checkNotNullParameter(width, "width");
        Intrinsics.checkNotNullParameter(height, "height");
        this.LIZ = left;
        this.LIZIZ = top;
        this.LIZJ = width;
        this.LIZLLL = height;
    }
}
