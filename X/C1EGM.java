package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EGM, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EGM extends C2282651EGe {
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Map<String, String> LJ;
    public final Map<String, String> LJFF;
    public final Map<String, String> LJI;
    public final Map<String, Object> LJII;
    public final String LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1EGM)) {
            return false;
        }
        C1EGM c1egm = (C1EGM) obj;
        return Intrinsics.areEqual(this.LIZIZ, c1egm.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1egm.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1egm.LIZLLL) && Intrinsics.areEqual(this.LJ, c1egm.LJ) && Intrinsics.areEqual(this.LJFF, c1egm.LJFF) && Intrinsics.areEqual(this.LJI, c1egm.LJI) && Intrinsics.areEqual(this.LJII, c1egm.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1egm.LJIIIIZZ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZIZ.hashCode() * 31) + this.LIZJ.hashCode()) * 31;
        String str = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Map<String, String> map = this.LJ;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, String> map2 = this.LJFF;
        int iHashCode4 = (iHashCode3 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, String> map3 = this.LJI;
        int iHashCode5 = (iHashCode4 + (map3 == null ? 0 : map3.hashCode())) * 31;
        Map<String, Object> map4 = this.LJII;
        int iHashCode6 = (iHashCode5 + (map4 == null ? 0 : map4.hashCode())) * 31;
        String str2 = this.LJIIIIZZ;
        return iHashCode6 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RequestApiConfig(key=");
        sb.append(this.LIZIZ);
        sb.append(", url=");
        sb.append(this.LIZJ);
        sb.append(", method=");
        sb.append(this.LIZLLL);
        sb.append(", data=");
        sb.append(this.LJ);
        sb.append(", headers=");
        sb.append(this.LJFF);
        sb.append(", params=");
        sb.append(this.LJI);
        sb.append(", options=");
        sb.append(this.LJII);
        sb.append(", version=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1EGM(String key, String url, String str, Map<String, String> map, Map<String, String> map2, Map<String, String> map3, Map<String, ? extends Object> map4, String str2) {
        super(key);
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZIZ = key;
        this.LIZJ = url;
        this.LIZLLL = str;
        this.LJ = map;
        this.LJFF = map2;
        this.LJI = map3;
        this.LJII = map4;
        this.LJIIIIZZ = str2;
    }

    public /* synthetic */ C1EGM(String str, String str2, String str3, Map map, Map map2, Map map3, Map map4, int i) {
        this(str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (Map<String, String>) ((i & 8) != 0 ? null : map), (Map<String, String>) ((i & 16) != 0 ? null : map2), (Map<String, String>) ((i & 32) != 0 ? null : map3), (Map<String, ? extends Object>) ((i & 64) != 0 ? null : map4), (i & 128) == 0 ? null : "");
    }
}
