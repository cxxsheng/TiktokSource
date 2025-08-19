package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EwX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2301781EwX {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Map<String, Object> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2301781EwX)) {
            return false;
        }
        C2301781EwX c2301781EwX = (C2301781EwX) obj;
        return Intrinsics.areEqual(this.LIZ, c2301781EwX.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2301781EwX.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2301781EwX.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2301781EwX.LIZLLL) && Intrinsics.areEqual(this.LJ, c2301781EwX.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        String str2 = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, Object> map = this.LJ;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InputData(rawQuery=");
        sb.append(this.LIZ);
        sb.append(", queryText=");
        sb.append(this.LIZIZ);
        sb.append(", queryType=");
        sb.append(this.LIZJ);
        sb.append(", queryTextId=");
        sb.append(this.LIZLLL);
        sb.append(", bizExtra=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C2301781EwX(String str, String str2, String str3) {
        this(null, str, str2, str3, null);
    }

    public C2301781EwX(String str, String queryText, String queryType, String str2, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(queryText, "queryText");
        Intrinsics.checkNotNullParameter(queryType, "queryType");
        this.LIZ = str;
        this.LIZIZ = queryText;
        this.LIZJ = queryType;
        this.LIZLLL = str2;
        this.LJ = map;
    }
}
