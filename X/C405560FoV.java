package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FoV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C405560FoV {
    public final String LIZ;
    public final long LIZIZ;
    public final Map<String, Object> LIZJ;

    public /* synthetic */ C405560FoV() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C405560FoV)) {
            return false;
        }
        C405560FoV c405560FoV = (C405560FoV) obj;
        return Intrinsics.areEqual(this.LIZ, c405560FoV.LIZ) && this.LIZIZ == c405560FoV.LIZIZ && Intrinsics.areEqual(this.LIZJ, c405560FoV.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        long j = this.LIZIZ;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        Map<String, Object> map = this.LIZJ;
        return i + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StatItem(splitName=");
        sb.append(this.LIZ);
        sb.append(", curTime=");
        sb.append(this.LIZIZ);
        sb.append(", extraMap=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C405560FoV(String splitName, long j, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(splitName, "splitName");
        this.LIZ = splitName;
        this.LIZIZ = j;
        this.LIZJ = map;
    }
}
