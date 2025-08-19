package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Qaq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C677370Qaq {
    public final int LIZ;
    public final float LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Float.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C677370Qaq) {
            return CheckNpe.checkEqual(((C677370Qaq) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DanmakuVelocityInterpolatorAB$Evaluator:%s,%s", LIZ());
    }

    public C677370Qaq(int i, float f) {
        this.LIZ = i;
        this.LIZIZ = f;
    }
}
