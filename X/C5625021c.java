package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/* renamed from: X.021c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5625021c {
    public float LIZ;
    public final int LIZIZ;
    public final Object LIZJ;
    public final Map<String, Object> LIZLLL;
    public final String LJ;

    public C5625021c() {
        this(0.0f, 0, null, null, 31);
    }

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C5625021c) {
            return CheckNpe.checkEqual(((C5625021c) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DataClassifyResult:%s,%s,%s,%s,%s", LIZ());
    }

    public C5625021c(float f, int i, Object obj, Map map, int i2) {
        f = (i2 & 1) != 0 ? 0.0f : f;
        i = (i2 & 2) != 0 ? 4 : i;
        obj = (i2 & 4) != 0 ? null : obj;
        map = (i2 & 8) != 0 ? new LinkedHashMap() : map;
        this.LIZ = f;
        this.LIZIZ = i;
        this.LIZJ = obj;
        this.LIZLLL = map;
        this.LJ = null;
    }
}
