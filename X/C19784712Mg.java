package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Mg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19784712Mg {
    public final long LIZ;
    public final C12Z6 LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19784712Mg) {
            return CheckNpe.checkEqual(((C19784712Mg) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ByteLinkApiRequest:%s,%s", LIZ());
    }

    public C19784712Mg(long j, C12Z6 request) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.LIZ = j;
        this.LIZIZ = request;
    }
}
