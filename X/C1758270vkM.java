package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0vkM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1758270vkM {
    public final boolean LIZ = true;
    public final boolean LIZIZ;
    public final long LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1758270vkM) {
            return CheckNpe.checkEqual(((C1758270vkM) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PublishState:%s,%s,%s", LIZ());
    }

    public C1758270vkM(boolean z, long j) {
        this.LIZIZ = z;
        this.LIZJ = j;
    }
}
