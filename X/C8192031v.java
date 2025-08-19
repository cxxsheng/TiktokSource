package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.031v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8192031v {
    public final String LIZ;
    public final Map<Integer, Long> LIZIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TimestampRecord:%s", this.LIZ);
    }

    public C8192031v(String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        this.LIZ = businessId;
        this.LIZIZ = new LinkedHashMap();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8192031v)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C8192031v) obj).LIZ}, new Object[]{this.LIZ});
    }
}
