package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0uWb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1711300uWb extends C1708580uSD {
    public final boolean b;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.b)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1711300uWb) {
            return CheckNpe.checkEqual(((C1711300uWb) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UnFoldStrangerBoxState:%s", LIZIZ());
    }

    @Override // X.C1708580uSD
    public final boolean LIZ() {
        return this.b;
    }

    public C1711300uWb() {
        this(false);
    }

    public C1711300uWb(boolean z) {
        super(z);
        this.b = z;
    }
}
