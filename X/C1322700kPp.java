package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kPp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1322700kPp {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1322700kPp) {
            return CheckNpe.checkEqual(((C1322700kPp) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OptionValueModel:%s,%s,%s,%s", LIZ());
    }

    public C1322700kPp(int i, String textValue, String unitValue, String toastValue) {
        Intrinsics.checkNotNullParameter(textValue, "textValue");
        Intrinsics.checkNotNullParameter(unitValue, "unitValue");
        Intrinsics.checkNotNullParameter(toastValue, "toastValue");
        this.LIZ = i;
        this.LIZIZ = textValue;
        this.LIZJ = unitValue;
        this.LIZLLL = toastValue;
    }
}
