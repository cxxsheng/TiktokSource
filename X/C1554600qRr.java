package X;

import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.ss.android.ugc.aweme.feed.model.OpenUrlModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qRr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1554600qRr {
    public String LIZ;
    public List<OpenUrlModel> LIZIZ;
    public boolean LIZJ;
    public final String LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public int LJI;
    public Object LJII;
    public C1550150qKg LJIIIIZZ;
    public final String LJIIIZ;
    public final KitType LJIIJ;

    public C1554600qRr() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1554600qRr)) {
            return false;
        }
        C1554600qRr c1554600qRr = (C1554600qRr) obj;
        return Intrinsics.areEqual(this.LIZ, c1554600qRr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1554600qRr.LIZIZ) && this.LIZJ == c1554600qRr.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1554600qRr.LIZLLL) && this.LJ == c1554600qRr.LJ && this.LJFF == c1554600qRr.LJFF && this.LJI == c1554600qRr.LJI && Intrinsics.areEqual(this.LJII, c1554600qRr.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1554600qRr.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1554600qRr.LJIIIZ) && this.LJIIJ == c1554600qRr.LJIIJ;
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL.hashCode()) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + this.LJI) * 31;
        Object obj = this.LJII;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        C1550150qKg c1550150qKg = this.LJIIIIZZ;
        int iHashCode3 = (iHashCode2 + (c1550150qKg == null ? 0 : c1550150qKg.hashCode())) * 31;
        String str = this.LJIIIZ;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        KitType kitType = this.LJIIJ;
        return iHashCode4 + (kitType != null ? kitType.hashCode() : 0);
    }

    public final String toString() {
        return "OpenUrlData(openUrl=" + this.LIZ + ", openUrls=" + this.LIZIZ + ", forbiddenOpen3rdApp=" + this.LIZJ + ", backUrlTag=" + this.LIZLLL + ", useAdxDeepLink=" + this.LJ + ", searchCardAllowDspAutoJump=" + this.LJFF + ", requestFeedBottomSearchBarScene=" + this.LJI + ", brandCoupon=" + this.LJII + ", appLinkModel=" + this.LJIIIIZZ + ", bdpSourcePageUrl=" + this.LJIIIZ + ", bdpKitType=" + this.LJIIJ + ')';
    }

    public final void LIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZ = str;
    }

    public C1554600qRr(Object obj) {
        ArrayList arrayList = new ArrayList();
        this.LIZ = "";
        this.LIZIZ = arrayList;
        this.LIZJ = false;
        this.LIZLLL = "";
        this.LJ = false;
        this.LJFF = true;
        this.LJI = 0;
        this.LJII = null;
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
        this.LJIIJ = null;
    }
}
