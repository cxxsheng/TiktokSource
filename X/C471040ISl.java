package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ISl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C471040ISl {
    public final String LIZ;
    public final boolean LIZIZ;

    public /* synthetic */ C471040ISl() {
        throw null;
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C471040ISl) {
            return CheckNpe.checkEqual(((C471040ISl) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Info:%s,%s", LIZ());
    }

    public C471040ISl(String id, boolean z) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ = id;
        this.LIZIZ = z;
    }
}
