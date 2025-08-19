package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01HI, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01HI {
    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01HI) {
            return CheckNpe.checkEqual(((C01HI) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FrameMonitorComponent$FrameMatchData:%s,%s,%s", LIZ());
    }
}
