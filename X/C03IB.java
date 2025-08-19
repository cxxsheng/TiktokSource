package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03IB, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03IB {
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final long LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C03IB) {
            return CheckNpe.checkEqual(((C03IB) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StreamInfo:%s,%s,%s", LIZ());
    }

    public C03IB(int i, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZ = 0;
        this.LIZIZ = i;
        this.LIZJ = msg;
        this.LIZLLL = System.currentTimeMillis();
    }
}
