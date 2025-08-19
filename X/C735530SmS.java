package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SmS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C735530SmS {
    public final String LIZ;
    public final AbstractC735560SmV LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C735530SmS) {
            return CheckNpe.checkEqual(((C735530SmS) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RenderBuzBean:%s,%s", LIZ());
    }

    public C735530SmS(String uuid, AbstractC735560SmV buzType) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(buzType, "buzType");
        this.LIZ = uuid;
        this.LIZIZ = buzType;
    }
}
