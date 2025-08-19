package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sv3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1649580sv3 {
    public final Object LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1649580sv3) {
            return CheckNpe.checkEqual(((C1649580sv3) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EventMember$InterceptorSet$InterceptorData:%s,%s", LIZ());
    }

    public C1649580sv3(Object obj, boolean z) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        this.LIZ = obj;
        this.LIZIZ = z;
    }
}
