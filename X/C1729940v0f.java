package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v0f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1729940v0f {
    public final String LIZ;
    public final C1730280v1D LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1729940v0f) {
            return CheckNpe.checkEqual(((C1729940v0f) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BottomCardVisibilityNotifyEvent:%s,%s,%s", LIZ());
    }

    public C1729940v0f(C1730280v1D cardState, boolean z) {
        Intrinsics.checkNotNullParameter(cardState, "cardState");
        this.LIZ = "show";
        this.LIZIZ = cardState;
        this.LIZJ = z;
    }
}
