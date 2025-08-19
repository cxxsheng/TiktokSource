package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.181t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C212602181t {
    public final String LIZ;
    public final List<C1708310uRm> LIZIZ;
    public final String LIZJ;
    public final Map<String, C2324531Fs8> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C212602181t)) {
            return false;
        }
        C212602181t c212602181t = (C212602181t) obj;
        return Intrinsics.areEqual(this.LIZ, c212602181t.LIZ) && Intrinsics.areEqual(this.LIZIZ, c212602181t.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c212602181t.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c212602181t.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, C2324531Fs8> map = this.LIZLLL;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NetTryAsking(title=");
        sb.append(this.LIZ);
        sb.append(", list=");
        sb.append(this.LIZIZ);
        sb.append(", bottomText=");
        sb.append(this.LIZJ);
        sb.append(", uiConfig=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C212602181t(String str, List<C1708310uRm> list, String str2, Map<String, C2324531Fs8> map) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = str2;
        this.LIZLLL = map;
    }
}
