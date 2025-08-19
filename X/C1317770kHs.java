package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kHs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1317770kHs {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1317770kHs) {
            return CheckNpe.checkEqual(((C1317770kHs) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IdentifierV2:%s,%s", LIZ());
    }

    public C1317770kHs(String identifier, String timezone) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(timezone, "timezone");
        this.LIZ = identifier;
        this.LIZIZ = timezone;
    }
}
