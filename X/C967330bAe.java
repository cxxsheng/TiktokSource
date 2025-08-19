package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* renamed from: X.0bAe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C967330bAe {
    public final Map<String, Object> LIZ;
    public final Map<String, Object> LIZIZ;
    public final Set<String> LIZJ;
    public final Set<C471680IUx> LIZLLL;

    public C967330bAe() {
        this(null);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C967330bAe) {
            return CheckNpe.checkEqual(((C967330bAe) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EngineLog:%s,%s,%s,%s", LIZ());
    }

    public C967330bAe(Object obj) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        this.LIZ = linkedHashMap;
        this.LIZIZ = linkedHashMap2;
        this.LIZJ = linkedHashSet;
        this.LIZLLL = linkedHashSet2;
    }
}
