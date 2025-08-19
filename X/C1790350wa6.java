package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.agilelogger.ALog;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wa6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1790350wa6 {

    @SerializedName("name")
    public final String LIZ;

    @SerializedName("components")
    public final List<C1790490waK> LIZIZ;

    @SerializedName("strategies")
    public final List<C1790480waJ> LIZJ;

    @SerializedName("max_record_count")
    public final int LIZLLL;

    @SerializedName("max_record_time")
    public final long LJ;

    @SerializedName("data_hash")
    public final String LJFF;

    @SerializedName("domain_status")
    public final int LJI;
    public volatile transient Map<String, C1790490waK> LJII;
    public volatile transient Map<String, C1790480waJ> LJIIIIZZ;
    public transient int LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1790350wa6)) {
            return false;
        }
        C1790350wa6 c1790350wa6 = (C1790350wa6) obj;
        return Intrinsics.areEqual(this.LIZ, c1790350wa6.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1790350wa6.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1790350wa6.LIZJ) && this.LIZLLL == c1790350wa6.LIZLLL && this.LJ == c1790350wa6.LJ && Intrinsics.areEqual(this.LJFF, c1790350wa6.LJFF) && this.LJI == c1790350wa6.LJI;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<C1790490waK> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<C1790480waJ> list2 = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31) + this.LIZLLL) * 31;
        long j = this.LJ;
        int i = (iHashCode3 + ((int) (j ^ (j >>> 32)))) * 31;
        String str2 = this.LJFF;
        return ((i + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LJI;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PzDomainModel(name=");
        sb.append(this.LIZ);
        sb.append(", components=");
        sb.append(this.LIZIZ);
        sb.append(", strategies=");
        sb.append(this.LIZJ);
        sb.append(", maxRecordCount=");
        sb.append(this.LIZLLL);
        sb.append(", maxRecordTime=");
        sb.append(this.LJ);
        sb.append(", dataHash=");
        sb.append(this.LJFF);
        sb.append(", status=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C1790490waK> LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LJFF;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public final long LJ() {
        return this.LJ;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    public final List<C1790480waJ> LJI() {
        return this.LIZJ;
    }

    public C1790350wa6() {
        this("", null, null, 1000, 1296000L, "", 0);
    }

    public final void LJIIIIZZ() {
        if (this.LJII == null) {
            this.LJII = new LinkedHashMap();
            List<C1790490waK> list = this.LIZIZ;
            if (list != null) {
                for (C1790490waK c1790490waK : list) {
                    Map<String, C1790490waK> map = this.LJII;
                    if (map != null) {
                        String strLIZIZ = c1790490waK.LIZIZ();
                        if (strLIZIZ == null) {
                            strLIZIZ = "";
                        }
                        map.put(strLIZIZ, c1790490waK);
                    }
                }
            }
        }
    }

    public final C1790490waK LIZ(String componentId) {
        C1790490waK c1790490waK;
        boolean z;
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        LJIIIIZZ();
        Map<String, C1790490waK> map = this.LJII;
        if (map != null) {
            c1790490waK = (C1790490waK) ((LinkedHashMap) map).get(componentId);
            if (c1790490waK == null) {
            }
            return c1790490waK;
        }
        c1790490waK = null;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dataSource ");
        sb.append(this.LJIIIZ);
        sb.append(" null. ");
        List<C1790490waK> list = this.LIZIZ;
        boolean z2 = false;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        sb.append(z);
        sb.append(' ');
        Map<String, C1790490waK> map2 = this.LJII;
        if (map2 == null || map2.isEmpty()) {
            z2 = true;
        }
        sb.append(z2);
        sb.append(' ');
        sb.append(this.LJFF);
        ALog.i("LoggerPizzaConfig", StringBuilderCache.release(sb));
        return c1790490waK;
    }

    public final C1790480waJ LJII(String strategyId) {
        String strLIZJ;
        Intrinsics.checkNotNullParameter(strategyId, "strategyId");
        if (this.LJIIIIZZ == null) {
            this.LJIIIIZZ = new LinkedHashMap();
            List<C1790480waJ> list = this.LIZJ;
            if (list != null) {
                int i = 0;
                for (Object obj : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    C1790480waJ c1790480waJ = (C1790480waJ) obj;
                    if (c1790480waJ != null) {
                        c1790480waJ.LJFF = i;
                    }
                    Map<String, C1790480waJ> map = this.LJIIIIZZ;
                    if (map != null) {
                        if (c1790480waJ == null || (strLIZJ = c1790480waJ.LIZJ()) == null) {
                            strLIZJ = "";
                        }
                        map.put(strLIZJ, c1790480waJ);
                    }
                    i = i2;
                }
            }
        }
        Map<String, C1790480waJ> map2 = this.LJIIIIZZ;
        if (map2 != null) {
            return (C1790480waJ) ((LinkedHashMap) map2).get(strategyId);
        }
        return null;
    }

    public C1790350wa6(String str, List<C1790490waK> list, List<C1790480waJ> list2, int i, long j, String str2, int i2) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = list2;
        this.LIZLLL = i;
        this.LJ = j;
        this.LJFF = str2;
        this.LJI = i2;
    }
}
