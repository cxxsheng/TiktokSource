package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.101u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192219101u {
    public ConcurrentHashMap<String, String> LIZ;
    public int LIZIZ;
    public int LIZJ;
    public boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C192219101u)) {
            return false;
        }
        C192219101u c192219101u = (C192219101u) obj;
        return Intrinsics.areEqual(this.LIZ, c192219101u.LIZ) && this.LIZIZ == c192219101u.LIZIZ && this.LIZJ == c192219101u.LIZJ && this.LIZLLL == c192219101u.LIZLLL;
    }

    public final int hashCode() {
        ConcurrentHashMap<String, String> concurrentHashMap = this.LIZ;
        return ((((((concurrentHashMap == null ? 0 : concurrentHashMap.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MemoryCacheItem(portraits=");
        sb.append(this.LIZ);
        sb.append(", fetchServiceCnt=");
        sb.append(this.LIZIZ);
        sb.append(", fetchKVCnt=");
        sb.append(this.LIZJ);
        sb.append(", fromService=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C192219101u(ConcurrentHashMap<String, String> concurrentHashMap, int i, int i2, boolean z) {
        this.LIZ = concurrentHashMap;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = z;
    }
}
