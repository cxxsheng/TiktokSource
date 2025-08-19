package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UR1, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UR1 {
    public final int LIZ;
    public final float LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Float.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0UR1) {
            return CheckNpe.checkEqual(((C0UR1) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SmartClientLLMServiceImpl$UsageData:%s,%s", LIZ());
    }

    public C0UR1(int i, float f) {
        this.LIZ = i;
        this.LIZIZ = f;
    }
}
