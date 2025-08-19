package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xtc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C867370Xtc {
    public final int LIZ;
    public final Map<?, ?> LIZIZ;
    public final Map<?, ?> LIZJ;
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C867370Xtc)) {
            return false;
        }
        C867370Xtc c867370Xtc = (C867370Xtc) obj;
        return this.LIZ == c867370Xtc.LIZ && Intrinsics.areEqual(this.LIZIZ, c867370Xtc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c867370Xtc.LIZJ) && this.LIZLLL == c867370Xtc.LIZLLL;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Map<?, ?> map = this.LIZIZ;
        int iHashCode = (i + (map == null ? 0 : map.hashCode())) * 31;
        Map<?, ?> map2 = this.LIZJ;
        return ((iHashCode + (map2 != null ? map2.hashCode() : 0)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShowRecommendExpandByPositionInfo(position=");
        sb.append(this.LIZ);
        sb.append(", requestParams=");
        sb.append(this.LIZIZ);
        sb.append(", logParams=");
        sb.append(this.LIZJ);
        sb.append(", fromBulletContainer=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C867370Xtc(int i, int i2) {
        this(i, null, null, false);
    }

    public C867370Xtc(int i, Map<?, ?> map, Map<?, ?> map2, boolean z) {
        this.LIZ = i;
        this.LIZIZ = map;
        this.LIZJ = map2;
        this.LIZLLL = z;
    }
}
