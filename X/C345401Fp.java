package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01Fp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C345401Fp {
    public static Object[] LIZ() {
        return new Object[]{null, null, 0, 0, 0, 0};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C345401Fp)) {
            return false;
        }
        obj.getClass();
        return CheckNpe.checkEqual(LIZ(), LIZ());
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StoryDetailBatchParam:%s,%s,%s,%s,%s,%s", LIZ());
    }
}
