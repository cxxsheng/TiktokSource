package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ckg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2243471Ckg {
    public static final /* synthetic */ int LJFF = 0;

    @SerializedName("business_id")
    public final String LIZ;

    @SerializedName("business_data")
    public final Map<String, Object> LIZIZ;

    @SerializedName("show_timeout")
    public final Integer LIZJ;

    @SerializedName("native")
    public final C2243311CkQ LIZLLL;

    @SerializedName("lynx")
    public final C192203101e LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2243471Ckg)) {
            return false;
        }
        C2243471Ckg c2243471Ckg = (C2243471Ckg) obj;
        return Intrinsics.areEqual(this.LIZ, c2243471Ckg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2243471Ckg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2243471Ckg.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2243471Ckg.LIZLLL) && Intrinsics.areEqual(this.LJ, c2243471Ckg.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map<String, Object> map = this.LIZIZ;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        C2243311CkQ c2243311CkQ = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c2243311CkQ == null ? 0 : c2243311CkQ.hashCode())) * 31;
        C192203101e c192203101e = this.LJ;
        return iHashCode4 + (c192203101e != null ? c192203101e.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DynamicPopViewConfig(businessId=");
        sb.append(this.LIZ);
        sb.append(", businessData=");
        sb.append(this.LIZIZ);
        sb.append(", showTimeout=");
        sb.append(this.LIZJ);
        sb.append(", nativeConfig=");
        sb.append(this.LIZLLL);
        sb.append(", lynxModel=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final C192203101e LIZIZ() {
        return this.LJ;
    }

    public final C2243311CkQ LIZJ() {
        return this.LIZLLL;
    }

    public final Integer LIZLLL() {
        return this.LIZJ;
    }

    public C2243471Ckg() {
        this("", null, null, null, null);
    }

    public final boolean LJ() {
        C192203101e c192203101e;
        String str = this.LIZ;
        if (str == null || str.length() == 0) {
            return false;
        }
        C2243311CkQ c2243311CkQ = this.LIZLLL;
        if ((c2243311CkQ == null || !c2243311CkQ.LJIILIIL()) && ((c192203101e = this.LJ) == null || !c192203101e.LJ())) {
            return false;
        }
        return true;
    }

    public C2243471Ckg(String str, Map<String, ? extends Object> map, Integer num, C2243311CkQ c2243311CkQ, C192203101e c192203101e) {
        this.LIZ = str;
        this.LIZIZ = map;
        this.LIZJ = num;
        this.LIZLLL = c2243311CkQ;
        this.LJ = c192203101e;
    }
}
