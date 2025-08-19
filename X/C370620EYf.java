package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EYf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C370620EYf {
    public final boolean LIZ;
    public final String LIZIZ;

    public C370620EYf() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C370620EYf) {
            return CheckNpe.checkEqual(((C370620EYf) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ViewState:%s,%s", LIZ());
    }

    public /* synthetic */ C370620EYf(int i) {
        this(false, "");
    }

    public C370620EYf(boolean z, String tipText) {
        Intrinsics.checkNotNullParameter(tipText, "tipText");
        this.LIZ = z;
        this.LIZIZ = tipText;
    }
}
