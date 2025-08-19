package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B3e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2202831B3e {
    public final Map<String, String> LIZ;
    public Map<String, String> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2202831B3e) {
            return CheckNpe.checkEqual(((C2202831B3e) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MLViewChanelFeedRequestParams:%s,%s", LIZ());
    }

    public C2202831B3e(Map<String, String> queryMap, Map<String, String> fieldMap) {
        Intrinsics.checkNotNullParameter(queryMap, "queryMap");
        Intrinsics.checkNotNullParameter(fieldMap, "fieldMap");
        this.LIZ = queryMap;
        this.LIZIZ = fieldMap;
    }
}
