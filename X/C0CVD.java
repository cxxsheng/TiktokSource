package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CVD, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CVD {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CVD)) {
            return false;
        }
        C0CVD c0cvd = (C0CVD) obj;
        return Intrinsics.areEqual(this.LIZ, c0cvd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0cvd.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoadResult(loadTag=");
        sb.append(this.LIZ);
        sb.append(", errorMsg=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0CVD(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
