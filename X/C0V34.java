package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V34, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V34 {
    public final String LIZ;
    public final String LIZIZ;
    public final Map<String, String> LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0V34)) {
            return false;
        }
        C0V34 c0v34 = (C0V34) obj;
        return Intrinsics.areEqual(this.LIZ, c0v34.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0v34.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0v34.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0v34.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Map<String, String> map = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LastLoginParams(url=");
        sb.append(this.LIZ);
        sb.append(", response=");
        sb.append(this.LIZIZ);
        sb.append(", postParams=");
        sb.append(this.LIZJ);
        sb.append(", ticket=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0V34(String url, String str, String str2, Map map) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = url;
        this.LIZIZ = str;
        this.LIZJ = map;
        this.LIZLLL = str2;
    }
}
