package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NwJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C614240NwJ {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final long LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Long.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C614240NwJ) {
            return CheckNpe.checkEqual(((C614240NwJ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("WindowExitInterceptorEntity:%s,%s,%s,%s", LIZ());
    }

    public C614240NwJ(String userId, String secAuthorId, String componentName, long j) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(secAuthorId, "secAuthorId");
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        this.LIZ = userId;
        this.LIZIZ = secAuthorId;
        this.LIZJ = componentName;
        this.LIZLLL = j;
    }
}
