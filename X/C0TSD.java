package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TSD, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TSD {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Map<String, String> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0TSD)) {
            return false;
        }
        C0TSD c0tsd = (C0TSD) obj;
        return this.LIZ == c0tsd.LIZ && Intrinsics.areEqual(this.LIZIZ, c0tsd.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0tsd.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0tsd.LIZLLL) && Intrinsics.areEqual(this.LJ, c0tsd.LJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Map<String, String> map = this.LJ;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("code: ");
        sb.append(this.LIZ);
        sb.append(", errorModule: ");
        sb.append(this.LIZIZ);
        sb.append(", errorSubModule: ");
        sb.append(this.LIZJ);
        sb.append(", errorPath: ");
        sb.append(this.LIZLLL);
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C0TSD(String str, int i, String str2, String str3) {
        this(i, str, str2, str3, null);
    }

    public C0TSD(int i, String str, String str2, String str3, Map<String, String> map) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = map;
    }
}
