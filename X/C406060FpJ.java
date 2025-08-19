package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/* renamed from: X.0FpJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C406060FpJ {
    public final Map<String, C2341081Gdj> LIZ;

    public C406060FpJ() {
        this(null);
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LocalLifeAtmosphereInfo:%s", this.LIZ);
    }

    public C406060FpJ(Object obj) {
        this.LIZ = new LinkedHashMap();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C406060FpJ)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C406060FpJ) obj).LIZ}, new Object[]{this.LIZ});
    }
}
