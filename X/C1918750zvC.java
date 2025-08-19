package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zvC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1918750zvC {
    public final C083F LIZ;
    public final Map<String, String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1918750zvC)) {
            return false;
        }
        C1918750zvC c1918750zvC = (C1918750zvC) obj;
        return Intrinsics.areEqual(this.LIZ, c1918750zvC.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1918750zvC.LIZIZ);
    }

    public final int hashCode() {
        C083F c083f = this.LIZ;
        int iHashCode = (c083f == null ? 0 : c083f.hashCode()) * 31;
        Map<String, String> map = this.LIZIZ;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NetProcessInfo(saveData=");
        sb.append(this.LIZ);
        sb.append(", passThroughParams=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1918750zvC() {
        this(null, null);
    }

    public C1918750zvC(C083F c083f, Map<String, String> map) {
        this.LIZ = c083f;
        this.LIZIZ = map;
    }
}
