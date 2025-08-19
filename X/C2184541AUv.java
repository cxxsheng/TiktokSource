package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AUv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2184541AUv {
    public final AbstractC2184481AUp LIZ;
    public final View LIZIZ;
    public final View LIZJ;
    public final View LIZLLL;
    public final View LJ;
    public final View LJFF;
    public final View LJI;
    public final List<View> LJII;
    public final List<View> LJIIIIZZ;
    public final View LJIIIZ;

    public C2184541AUv() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2184541AUv)) {
            return false;
        }
        C2184541AUv c2184541AUv = (C2184541AUv) obj;
        return Intrinsics.areEqual(this.LIZ, c2184541AUv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2184541AUv.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2184541AUv.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2184541AUv.LIZLLL) && Intrinsics.areEqual(this.LJ, c2184541AUv.LJ) && Intrinsics.areEqual(this.LJFF, c2184541AUv.LJFF) && Intrinsics.areEqual(this.LJI, c2184541AUv.LJI) && Intrinsics.areEqual(this.LJII, c2184541AUv.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c2184541AUv.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c2184541AUv.LJIIIZ);
    }

    public final int hashCode() {
        AbstractC2184481AUp abstractC2184481AUp = this.LIZ;
        int iHashCode = (((((((((((abstractC2184481AUp == null ? 0 : abstractC2184481AUp.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31;
        View view = this.LJI;
        int iHashCode2 = (iHashCode + (view == null ? 0 : view.hashCode())) * 31;
        List<View> list = this.LJII;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<View> list2 = this.LJIIIIZZ;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        View view2 = this.LJIIIZ;
        return iHashCode4 + (view2 != null ? view2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FromPanelInfo(panel=");
        sb.append(this.LIZ);
        sb.append(", container=");
        sb.append(this.LIZIZ);
        sb.append(", panelLayout=");
        sb.append(this.LIZJ);
        sb.append(", cancelBtn=");
        sb.append(this.LIZLLL);
        sb.append(", topBgView=");
        sb.append(this.LJ);
        sb.append(", bottomBgView=");
        sb.append(this.LJFF);
        sb.append(", deepBgView=");
        sb.append(this.LJI);
        sb.append(", alphaList=");
        sb.append(this.LJII);
        sb.append(", marginList=");
        sb.append(this.LJIIIIZZ);
        sb.append(", maskView=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2184541AUv(AbstractC2184481AUp abstractC2184481AUp, View container, View panelLayout, View cancelBtn, View topBgView, View bottomBgView, List list, List list2, int i) {
        abstractC2184481AUp = (i & 1) != 0 ? null : abstractC2184481AUp;
        list = (i & 128) != 0 ? null : list;
        list2 = (i & 256) != 0 ? null : list2;
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(panelLayout, "panelLayout");
        Intrinsics.checkNotNullParameter(cancelBtn, "cancelBtn");
        Intrinsics.checkNotNullParameter(topBgView, "topBgView");
        Intrinsics.checkNotNullParameter(bottomBgView, "bottomBgView");
        this.LIZ = abstractC2184481AUp;
        this.LIZIZ = container;
        this.LIZJ = panelLayout;
        this.LIZLLL = cancelBtn;
        this.LJ = topBgView;
        this.LJFF = bottomBgView;
        this.LJI = null;
        this.LJII = list;
        this.LJIIIIZZ = list2;
        this.LJIIIZ = null;
    }
}
