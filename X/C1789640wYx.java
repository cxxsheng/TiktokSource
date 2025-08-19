package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/* renamed from: X.0wYx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1789640wYx {
    public boolean LIZ;
    public final Map<String, String> LIZIZ;

    public C1789640wYx() {
        this(null);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1789640wYx) {
            return CheckNpe.checkEqual(((C1789640wYx) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PzDbMonitor$PzDbMonitorContext:%s,%s", LIZ());
    }

    public C1789640wYx(Object obj) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.LIZ = false;
        this.LIZIZ = linkedHashMap;
    }
}
