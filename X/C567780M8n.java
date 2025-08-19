package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0M8n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C567780M8n {
    public final String LIZ = "";
    public final String LIZIZ = "";

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C567780M8n) {
            return CheckNpe.checkEqual(((C567780M8n) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GroupKey:%s,%s", LIZ());
    }
}
