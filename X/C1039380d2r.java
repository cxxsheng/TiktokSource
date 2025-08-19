package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d2r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1039380d2r implements InterfaceC961310b0w {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1039380d2r) {
            return CheckNpe.checkEqual(((C1039380d2r) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TimeState:%s,%s,%s", LIZ());
    }

    public C1039380d2r(String timeText, int i, int i2) {
        Intrinsics.checkNotNullParameter(timeText, "timeText");
        this.LIZ = timeText;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
