package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zeT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1908380zeT {
    public String LIZ;
    public final Map<String, Object> LIZIZ;
    public final Map<String, Object> LIZJ;
    public final Map<String, Object> LIZLLL;
    public final Map<String, Object> LJ;
    public String LJFF;

    public C1908380zeT() {
        this(null, 31);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1908380zeT) {
            return CheckNpe.checkEqual(((C1908380zeT) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DitoRequestParams:%s,%s,%s,%s,%s", LIZ());
    }

    public C1908380zeT(Map bizParams, int i) {
        String scene;
        LinkedHashMap ditoParams;
        LinkedHashMap apiParams;
        if ((i & 1) != 0) {
            scene = "";
        } else {
            scene = null;
        }
        bizParams = (i & 2) != 0 ? new LinkedHashMap() : bizParams;
        if ((i & 4) != 0) {
            ditoParams = new LinkedHashMap();
        } else {
            ditoParams = null;
        }
        if ((i & 8) != 0) {
            apiParams = new LinkedHashMap();
        } else {
            apiParams = null;
        }
        LinkedHashMap otherParams = (i & 16) != 0 ? new LinkedHashMap() : null;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(bizParams, "bizParams");
        Intrinsics.checkNotNullParameter(ditoParams, "ditoParams");
        Intrinsics.checkNotNullParameter(apiParams, "apiParams");
        Intrinsics.checkNotNullParameter(otherParams, "otherParams");
        this.LIZ = scene;
        this.LIZIZ = bizParams;
        this.LIZJ = ditoParams;
        this.LIZLLL = apiParams;
        this.LJ = otherParams;
        ditoParams.put("service_type", "main");
        this.LJFF = "main";
    }
}
