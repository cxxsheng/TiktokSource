package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0IRE, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IRE {
    public final long LIZ = 5000;
    public final int LIZIZ = 30;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0IRE) {
            return CheckNpe.checkEqual(((C0IRE) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DanmakuStateHelper$Companion$CommentMessageStateConfig:%s,%s", LIZ());
    }
}
