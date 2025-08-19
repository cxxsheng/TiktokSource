package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.android.cachalot.core.async.Mode;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YrP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C891480YrP {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("native_card_whitelist")
    public final Map<String, String> LIZIZ;

    @SerializedName("lynx_whitelist")
    public final Set<String> LIZJ;

    @SerializedName("lynx_main_whitelist")
    public final Map<String, String> LIZLLL;

    @SerializedName("pre_create_native_card_list")
    public final Map<String, String> LJ;

    @SerializedName("async_time_out")
    public final long LJFF;

    @SerializedName("strategy_version")
    public final int LJI;

    @SerializedName("preload_count")
    public final int LJII;

    @SerializedName("delay")
    public final long LJIIIIZZ;
    public Map<String, String> LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C891480YrP)) {
            return false;
        }
        C891480YrP c891480YrP = (C891480YrP) obj;
        return this.LIZ == c891480YrP.LIZ && Intrinsics.areEqual(this.LIZIZ, c891480YrP.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c891480YrP.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c891480YrP.LIZLLL) && Intrinsics.areEqual(this.LJ, c891480YrP.LJ) && this.LJFF == c891480YrP.LJFF && this.LJI == c891480YrP.LJI && this.LJII == c891480YrP.LJII && this.LJIIIIZZ == c891480YrP.LJIIIIZZ;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Map<String, String> map = this.LIZIZ;
        int iHashCode = (i + (map == null ? 0 : map.hashCode())) * 31;
        Set<String> set = this.LIZJ;
        int iHashCode2 = (iHashCode + (set == null ? 0 : set.hashCode())) * 31;
        Map<String, String> map2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, String> map3 = this.LJ;
        int iHashCode4 = (iHashCode3 + (map3 != null ? map3.hashCode() : 0)) * 31;
        long j = this.LJFF;
        int i2 = (((((iHashCode4 + ((int) (j ^ (j >>> 32)))) * 31) + this.LJI) * 31) + this.LJII) * 31;
        long j2 = this.LJIIIIZZ;
        return i2 + ((int) (j2 ^ (j2 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AsyncConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", nativeCardWhitelist=");
        sb.append(this.LIZIZ);
        sb.append(", lynxWhitelist=");
        sb.append(this.LIZJ);
        sb.append(", lynxMainWhitelist=");
        sb.append(this.LIZLLL);
        sb.append(", preCreateNativeCardList=");
        sb.append(this.LJ);
        sb.append(", timeOut=");
        sb.append(this.LJFF);
        sb.append(", strategyVersion=");
        sb.append(this.LJI);
        sb.append(", preloadCount=");
        sb.append(this.LJII);
        sb.append(", preloadDelay=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final int LJ() {
        return this.LJII;
    }

    public final long LJFF() {
        return this.LJIIIIZZ;
    }

    public final int LJI() {
        return this.LJI;
    }

    public final long LJII() {
        return this.LJFF;
    }

    public final Map<String, String> LIZLLL() {
        if (this.LJIIIZ == null) {
            Map<String, String> map = this.LIZLLL;
            if (map == null) {
                if (this.LIZJ != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    this.LJIIIZ = linkedHashMap;
                    Iterator<T> it = this.LIZJ.iterator();
                    while (it.hasNext()) {
                        linkedHashMap.put(it.next(), "async");
                    }
                }
            } else {
                this.LJIIIZ = map;
            }
        }
        Map<String, String> map2 = this.LJIIIZ;
        if (map2 == null) {
            Map<String, String> mapEmptyMap = Collections.emptyMap();
            Intrinsics.checkNotNullExpressionValue(mapEmptyMap, "emptyMap(...)");
            return mapEmptyMap;
        }
        return map2;
    }

    public C891480YrP() {
        this(true, MapsKt__MapsKt.mapOf(new Pair("140160", "main"), new Pair("997632", "main"), new Pair("2534528", "main"), new Pair("3265536", "main"), new Pair("5392000", "main"), new Pair("6462592", "main"), new Pair("6892416", "main"), new Pair("7082624", "main"), new Pair("7925760", "main"), new Pair("9308544", "main")), null, null, MapsKt__MapsKt.mapOf(new Pair("140160", "async"), new Pair("997632", "async"), new Pair("2534528", "async"), new Pair("3265536", "async"), new Pair("5392000", "async"), new Pair("6462592", "async"), new Pair("6892416", "async"), new Pair("7082624", "async"), new Pair("7925760", "async"), new Pair("9308544", "async")), 50L, 3, 3, 0L);
    }

    public final Mode LIZ(String type) {
        String str;
        Intrinsics.checkNotNullParameter(type, "type");
        Map<String, String> map = this.LIZIZ;
        if (map != null && (str = map.get(type)) != null) {
            Mode.Companion.getClass();
            return C892560Yt9.LIZ(str);
        }
        return null;
    }

    public final Mode LIZIZ(String type) {
        String str;
        Intrinsics.checkNotNullParameter(type, "type");
        Map<String, String> map = this.LJ;
        if (map != null && (str = map.get(type)) != null) {
            Mode.Companion.getClass();
            return C892560Yt9.LIZ(str);
        }
        return null;
    }

    public C891480YrP(boolean z, Map<String, String> map, Set<String> set, Map<String, String> map2, Map<String, String> map3, long j, int i, int i2, long j2) {
        this.LIZ = z;
        this.LIZIZ = map;
        this.LIZJ = set;
        this.LIZLLL = map2;
        this.LJ = map3;
        this.LJFF = j;
        this.LJI = i;
        this.LJII = i2;
        this.LJIIIIZZ = j2;
    }
}
