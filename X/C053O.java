package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.053O, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C053O {
    public final int LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C053O) {
            return CheckNpe.checkEqual(((C053O) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ActionItem:%s,%s", LIZ());
    }

    public C053O(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = 0;
        this.LIZIZ = name;
    }
}
