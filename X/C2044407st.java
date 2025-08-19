package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.07st, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2044407st {
    public final Map<String, String> LIZ;
    public final Map<String, String> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2044407st) {
            return CheckNpe.checkEqual(((C2044407st) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("WorkUnitActResult:%s,%s", LIZ());
    }

    public C2044407st() {
        this(MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap());
    }

    public C2044407st(Map<String, String> map, Map<String, String> map2) {
        this.LIZ = map;
        this.LIZIZ = map2;
    }
}
