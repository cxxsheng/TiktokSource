package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/* renamed from: X.07rH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2034407rH {
    public final Map<String, Object> LIZ;

    public C2034407rH() {
        this(null);
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChainLogParams:%s", this.LIZ);
    }

    public C2034407rH(Object obj) {
        this.LIZ = new LinkedHashMap();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2034407rH)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C2034407rH) obj).LIZ}, new Object[]{this.LIZ});
    }
}
