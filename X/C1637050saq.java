package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0saq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1637050saq {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1637050saq) {
            return CheckNpe.checkEqual(((C1637050saq) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TipContent:%s,%s", LIZ());
    }

    public C1637050saq(String textLine1, String textLine2) {
        Intrinsics.checkNotNullParameter(textLine1, "textLine1");
        Intrinsics.checkNotNullParameter(textLine2, "textLine2");
        this.LIZ = textLine1;
        this.LIZIZ = textLine2;
    }
}
