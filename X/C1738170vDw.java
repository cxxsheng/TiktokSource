package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.im.fps.ActionType;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vDw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1738170vDw {
    public final ActionType LIZ;
    public int LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public final Map<String, Set<String>> LJ;

    public C1738170vDw() {
        throw null;
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1738170vDw) {
            return CheckNpe.checkEqual(((C1738170vDw) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ActionMetrics:%s,%s,%s,%s,%s", LIZ());
    }

    public C1738170vDw(ActionType name, long j, int i) {
        LinkedHashMap extra;
        j = (i & 8) != 0 ? 0L : j;
        if ((i & 16) != 0) {
            extra = new LinkedHashMap();
        } else {
            extra = null;
        }
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ = name;
        this.LIZIZ = 0;
        this.LIZJ = 0L;
        this.LIZLLL = j;
        this.LJ = extra;
    }
}
