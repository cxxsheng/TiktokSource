package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NZP, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NZP {
    public final Map<String, String> LIZ;
    public final String LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0NZP) {
            return CheckNpe.checkEqual(((C0NZP) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ECWindowInnerFlowParam:%s,%s,%s", LIZ());
    }

    public C0NZP(int i, String secAuthorId, Map schemaParams) {
        Intrinsics.checkNotNullParameter(schemaParams, "schemaParams");
        Intrinsics.checkNotNullParameter(secAuthorId, "secAuthorId");
        this.LIZ = schemaParams;
        this.LIZIZ = secAuthorId;
        this.LIZJ = i;
    }
}
