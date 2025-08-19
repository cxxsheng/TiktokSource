package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/* renamed from: X.02xl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C800602xl {
    public final Map<String, Map<String, Object>> LIZ;

    public C800602xl() {
        this(null);
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MallReportOptData:%s", this.LIZ);
    }

    public C800602xl(Object obj) {
        this.LIZ = new LinkedHashMap();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C800602xl)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C800602xl) obj).LIZ}, new Object[]{this.LIZ});
    }
}
