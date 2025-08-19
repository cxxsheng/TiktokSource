package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12oi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19911712oi {
    public final int LIZ;
    public final Object LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19911712oi) {
            return CheckNpe.checkEqual(((C19911712oi) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PoiMapGridAdapter$PoiMapData:%s,%s", LIZ());
    }

    public C19911712oi(int i, Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = i;
        this.LIZIZ = data;
    }
}
