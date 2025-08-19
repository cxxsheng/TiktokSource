package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b8Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C966040b8Z {
    public final boolean LIZ = true;
    public final Map<String, Object> LIZIZ;
    public final Map<String, Object> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C966040b8Z)) {
            return false;
        }
        C966040b8Z c966040b8Z = (C966040b8Z) obj;
        return this.LIZ == c966040b8Z.LIZ && Intrinsics.areEqual(this.LIZIZ, c966040b8Z.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c966040b8Z.LIZJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Map<String, Object> map = this.LIZIZ;
        int iHashCode = (i + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, Object> map2 = this.LIZJ;
        return iHashCode + (map2 != null ? map2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CheckerResult(hasError=");
        sb.append(this.LIZ);
        sb.append(", extra=");
        sb.append(this.LIZIZ);
        sb.append(", mobParams=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C966040b8Z(Map map, Map map2) {
        this.LIZIZ = map;
        this.LIZJ = map2;
    }
}
