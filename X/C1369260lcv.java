package X;

import com.ss.android.ugc.aweme.tools.infini.filter.feature.model.FilterConfig;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lcv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1369260lcv {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final List<String> LJII;
    public final List<String> LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final FilterConfig LJIIL;

    public final int hashCode() {
        int iHashCode = ((((((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31;
        String str = this.LJFF;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJI;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.LJII;
        int iHashCode4 = (((iHashCode3 + (list == null ? 0 : list.hashCode())) * 31) + this.LJIIIIZZ.hashCode()) * 31;
        String str3 = this.LJIIIZ;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJIIJ;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIJJI;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        FilterConfig filterConfig = this.LJIIL;
        return iHashCode7 + (filterConfig != null ? filterConfig.hashCode() : 0);
    }

    public final String toString() {
        return "FilterNetData(id=" + this.LIZ + ", resId=" + this.LIZIZ + ", name=" + this.LIZJ + ", category=" + this.LIZLLL + ", categoryId=" + this.LJ + ", enName=" + this.LJFF + ", uri=" + this.LJI + ", urlList=" + this.LJII + ", tags=" + this.LJIIIIZZ + ", tagsUpdatedAt=" + this.LJIIIZ + ", extra=" + this.LJIIJ + ", thumbnail=" + this.LJIIJJI + ", config=" + this.LJIIL + ')';
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1369260lcv)) {
            return false;
        }
        C1369260lcv c1369260lcv = (C1369260lcv) obj;
        if (this.LIZ == c1369260lcv.LIZ && Intrinsics.areEqual(this.LIZLLL, c1369260lcv.LIZLLL)) {
            return true;
        }
        return false;
    }

    public C1369260lcv(int i, String resId, String name, String category, String categoryId, String str, String str2, List<String> list, List<String> tags, String str3, String str4, String str5, FilterConfig filterConfig) {
        Intrinsics.checkNotNullParameter(resId, "resId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        Intrinsics.checkNotNullParameter(tags, "tags");
        this.LIZ = i;
        this.LIZIZ = resId;
        this.LIZJ = name;
        this.LIZLLL = category;
        this.LJ = categoryId;
        this.LJFF = str;
        this.LJI = str2;
        this.LJII = list;
        this.LJIIIIZZ = tags;
        this.LJIIIZ = str3;
        this.LJIIJ = str4;
        this.LJIIJJI = str5;
        this.LJIIL = filterConfig;
    }
}
