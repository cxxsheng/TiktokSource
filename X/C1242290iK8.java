package X;

import com.bytedance.squirtle.security.network.config.FilterRule;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* renamed from: X.0iK8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1242290iK8 {

    @SerializedName("need_break")
    public final Boolean LIZ;

    @SerializedName("exclude")
    public final FilterRule LIZIZ;

    @SerializedName("include")
    public final FilterRule LIZJ;

    @SerializedName("plugin")
    public final Map<String, List<String>> LIZLLL;

    @SerializedName("rule")
    public final C470640IQx LJ;

    @SerializedName("action")
    public final String LJFF;

    @SerializedName("boost")
    public final Boolean LJI;

    @SerializedName("children")
    public final List<String> LJII;

    @SerializedName("cache_key")
    public final String LJIIIIZZ;

    public final Object[] LJII() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1242290iK8) {
            return CheckNpe.checkEqual(((C1242290iK8) obj).LJII(), LJII());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJII());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NetRule:%s,%s,%s,%s,%s,%s,%s,%s,%s", LJII());
    }

    public final String LIZ() {
        return this.LJFF;
    }

    public final Boolean LIZIZ() {
        return this.LJI;
    }

    public final String LIZJ() {
        return this.LJIIIIZZ;
    }

    public final List<String> LIZLLL() {
        return this.LJII;
    }

    public final FilterRule LJ() {
        return this.LIZIZ;
    }

    public final FilterRule LJFF() {
        return this.LIZJ;
    }

    public final Boolean LJI() {
        return this.LIZ;
    }

    public final Map<String, List<String>> LJIIIIZZ() {
        return this.LIZLLL;
    }

    public final C470640IQx LJIIIZ() {
        return this.LJ;
    }

    public C1242290iK8() {
        this(null, null, null, null, null, null, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1242290iK8(Boolean bool, FilterRule filterRule, FilterRule filterRule2, Map<String, ? extends List<String>> map, C470640IQx c470640IQx, String str, Boolean bool2, List<String> list, String str2) {
        this.LIZ = bool;
        this.LIZIZ = filterRule;
        this.LIZJ = filterRule2;
        this.LIZLLL = map;
        this.LJ = c470640IQx;
        this.LJFF = str;
        this.LJI = bool2;
        this.LJII = list;
        this.LJIIIIZZ = str2;
    }
}
