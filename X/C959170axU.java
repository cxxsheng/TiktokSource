package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;

/* renamed from: X.0axU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959170axU {
    public final Object LIZ;
    public final Map<String, Object> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C959170axU) {
            return CheckNpe.checkEqual(((C959170axU) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SensitiveCachedContent:%s,%s", LIZ());
    }

    public C959170axU(Object obj, Map<String, ? extends Object> map) {
        this.LIZ = obj;
        this.LIZIZ = map;
    }
}
