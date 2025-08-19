package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fsz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C408340Fsz {
    public final int LIZ;
    public final int LIZIZ;
    public final Map<Integer, List<Integer>> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C408340Fsz)) {
            return false;
        }
        C408340Fsz c408340Fsz = (C408340Fsz) obj;
        return this.LIZ == c408340Fsz.LIZ && this.LIZIZ == c408340Fsz.LIZIZ && Intrinsics.areEqual(this.LIZJ, c408340Fsz.LIZJ);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        Map<Integer, List<Integer>> map = this.LIZJ;
        return i + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{modifiedUILayout = ");
        sb.append(this.LIZ);
        sb.append(", modifiedOrientation = ");
        sb.append(this.LIZIZ);
        sb.append("}, modifyUIFeatureConfigOffsetMapSize = ");
        Map<Integer, List<Integer>> map = this.LIZJ;
        if (map != null) {
            numValueOf = Integer.valueOf(map.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C408340Fsz(int i, int i2, Map<Integer, ? extends List<Integer>> map) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = map;
    }
}
