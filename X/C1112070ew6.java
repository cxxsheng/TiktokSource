package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ew6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1112070ew6 {

    @SerializedName("main_tab_slide_width")
    public final int LIZ;

    @SerializedName("edge_slide_width")
    public final int LIZIZ;

    @SerializedName("guide_config")
    public final C8223033a LIZJ;

    @SerializedName("support_tabs")
    public final Map<String, C392201Xp> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1112070ew6)) {
            return false;
        }
        C1112070ew6 c1112070ew6 = (C1112070ew6) obj;
        return this.LIZ == c1112070ew6.LIZ && this.LIZIZ == c1112070ew6.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1112070ew6.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1112070ew6.LIZLLL);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        C8223033a c8223033a = this.LIZJ;
        int iHashCode = (i + (c8223033a == null ? 0 : c8223033a.hashCode())) * 31;
        Map<String, C392201Xp> map = this.LIZLLL;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HomeLeftSlideConfig(mainTabSlideWidth=");
        sb.append(this.LIZ);
        sb.append(", normalEdgeSlideWidth=");
        sb.append(this.LIZIZ);
        sb.append(", guideConfig=");
        sb.append(this.LIZJ);
        sb.append(", supportTabs=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C8223033a LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public final Map<String, C392201Xp> LJ() {
        return this.LIZLLL;
    }

    public final boolean LJFF() {
        if (this.LIZ > 0 && this.LIZIZ > 0) {
            return true;
        }
        return false;
    }

    public C1112070ew6() {
        this(99999, 76, null, MapsKt__MapsKt.mapOf(TuplesKt.to("homepage_hot", null), TuplesKt.to("homepage_follow", null), TuplesKt.to("homepage_familiar", null)));
    }

    public static C1112070ew6 LIZ(C1112070ew6 c1112070ew6, Map map) {
        int i = c1112070ew6.LIZ;
        int i2 = c1112070ew6.LIZIZ;
        C8223033a c8223033a = c1112070ew6.LIZJ;
        c1112070ew6.getClass();
        return new C1112070ew6(i, i2, c8223033a, map);
    }

    public C1112070ew6(int i, int i2, C8223033a c8223033a, Map<String, C392201Xp> map) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = c8223033a;
        this.LIZLLL = map;
    }
}
