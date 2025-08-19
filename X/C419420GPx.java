package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GPx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C419420GPx {
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C419420GPx) {
            return CheckNpe.checkEqual(((C419420GPx) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BachDetectResult:%s,%s,%s", LIZ());
    }

    public C419420GPx(int i, int i2, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = msg;
    }
}
