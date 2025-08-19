package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11lK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19635911lK implements InterfaceC19675511ri {
    public final String LIZ;

    @Override // X.InterfaceC19675511ri
    public final boolean isGlobal() {
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TeamPlayEntranceClickIntent:%s", this.LIZ);
    }

    public C19635911lK(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.LIZ = schema;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19635911lK)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C19635911lK) obj).LIZ}, new Object[]{this.LIZ});
    }
}
