package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/* renamed from: X.0zed, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1908480zed {
    public String LIZ;
    public final Map<String, Object> LIZIZ;
    public final Map<String, Object> LIZJ;
    public final Map<String, Object> LIZLLL;
    public final Map<String, Object> LJ;
    public String LJFF;

    public C1908480zed() {
        this(null);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1908480zed) {
            return CheckNpe.checkEqual(((C1908480zed) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DitoRequestParams:%s,%s,%s,%s,%s", LIZ());
    }

    public C1908480zed(Object obj) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        this.LIZ = "";
        this.LIZIZ = linkedHashMap;
        this.LIZJ = linkedHashMap2;
        this.LIZLLL = linkedHashMap3;
        this.LJ = linkedHashMap4;
        linkedHashMap2.put("service_type", "main");
        this.LJFF = "main";
    }
}
