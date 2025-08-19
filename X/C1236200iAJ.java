package X;

import android.content.Intent;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0iAJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1236200iAJ {
    public final int LIZ;
    public final C1236790iBG LIZIZ;
    public final List<C1236410iAe> LIZJ;
    public final Map<String, ? extends Object> LIZLLL;
    public transient Intent LJ;

    public C1236200iAJ() {
        throw null;
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1236200iAJ) {
            return CheckNpe.checkEqual(((C1236200iAJ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RiskInfo:%s,%s,%s,%s,%s", LIZ());
    }

    public C1236200iAJ(int i, C1236790iBG c1236790iBG, List list, Map map, int i2) {
        c1236790iBG = (i2 & 2) != 0 ? null : c1236790iBG;
        list = (i2 & 4) != 0 ? new ArrayList() : list;
        map = (i2 & 8) != 0 ? MapsKt__MapsKt.emptyMap() : map;
        this.LIZ = i;
        this.LIZIZ = c1236790iBG;
        this.LIZJ = list;
        this.LIZLLL = map;
        this.LJ = null;
    }
}
