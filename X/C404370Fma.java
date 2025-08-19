package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fma, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C404370Fma {
    public final long LIZ;
    public final ArrayList<C405560FoV> LIZIZ;
    public final Map<String, Object> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C404370Fma)) {
            return false;
        }
        C404370Fma c404370Fma = (C404370Fma) obj;
        return this.LIZ == c404370Fma.LIZ && Intrinsics.areEqual(this.LIZIZ, c404370Fma.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c404370Fma.LIZJ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int iHashCode = ((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ.hashCode()) * 31;
        Map<String, Object> map = this.LIZJ;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StatModel(startTime=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(", extraMap=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C404370Fma(long j, ArrayList<C405560FoV> data, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = j;
        this.LIZIZ = data;
        this.LIZJ = map;
    }
}
