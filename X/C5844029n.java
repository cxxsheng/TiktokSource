package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.029n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5844029n {
    public final String LIZ;
    public final float LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Float.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C5844029n) {
            return CheckNpe.checkEqual(((C5844029n) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EvaluateResult:%s,%s", LIZ());
    }

    public C5844029n(String label, float f) {
        Intrinsics.checkNotNullParameter(label, "label");
        this.LIZ = label;
        this.LIZIZ = f;
    }
}
