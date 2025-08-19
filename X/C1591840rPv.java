package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rPv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1591840rPv {
    public final String LIZ;
    public String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1591840rPv) {
            return CheckNpe.checkEqual(((C1591840rPv) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DescField:%s,%s", LIZ());
    }

    public C1591840rPv(String fieldName, String fieldValue) {
        Intrinsics.checkNotNullParameter(fieldName, "fieldName");
        Intrinsics.checkNotNullParameter(fieldValue, "fieldValue");
        this.LIZ = fieldName;
        this.LIZIZ = fieldValue;
    }
}
