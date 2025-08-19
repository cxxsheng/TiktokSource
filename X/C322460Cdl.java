package X;

import android.view.View;
import com.bytedance.android.ec.model.ECUrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cdl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C322460Cdl {
    public final View LIZ;
    public final ECUrlModel LIZIZ;
    public final String LIZJ;
    public final InterfaceC331340Cs5 LIZLLL;
    public final int LJ;
    public final String LJFF;
    public final String LJI;
    public final boolean LJII;
    public final Float LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C322460Cdl() {
        this(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, false, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 2047);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C322460Cdl)) {
            return false;
        }
        C322460Cdl c322460Cdl = (C322460Cdl) obj;
        return Intrinsics.areEqual(this.LIZ, c322460Cdl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c322460Cdl.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c322460Cdl.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c322460Cdl.LIZLLL) && this.LJ == c322460Cdl.LJ && Intrinsics.areEqual(this.LJFF, c322460Cdl.LJFF) && Intrinsics.areEqual(this.LJI, c322460Cdl.LJI) && this.LJII == c322460Cdl.LJII && Intrinsics.areEqual((Object) this.LJIIIIZZ, (Object) c322460Cdl.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c322460Cdl.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c322460Cdl.LJIIJ);
    }

    public final int hashCode() {
        View view = this.LIZ;
        int iHashCode = (view == null ? 0 : view.hashCode()) * 31;
        ECUrlModel eCUrlModel = this.LIZIZ;
        int iHashCode2 = (iHashCode + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        InterfaceC331340Cs5 interfaceC331340Cs5 = this.LIZLLL;
        int iHashCode4 = (((iHashCode3 + (interfaceC331340Cs5 == null ? 0 : interfaceC331340Cs5.hashCode())) * 31) + this.LJ) * 31;
        String str2 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJI;
        int iHashCode6 = (((iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31) + (this.LJII ? 1231 : 1237)) * 31;
        Float f = this.LJIIIIZZ;
        int iHashCode7 = (iHashCode6 + (f == null ? 0 : f.hashCode())) * 31;
        String str4 = this.LJIIIZ;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIJ;
        return iHashCode8 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        return "BrowseNode(customView=" + this.LIZ + ", remoteImage=" + this.LIZIZ + ", skuImageTitle=" + this.LIZJ + ", videoInfo=" + this.LIZLLL + ", itemViewType=" + this.LJ + ", findSameGoodsSchema=" + this.LJFF + ", contentDescription=" + this.LJI + ", injectKolFeedFragment=" + this.LJII + ", commentVideoProgress=" + this.LJIIIIZZ + ", videoItemId=" + this.LJIIIZ + ", tabTypeName=" + this.LJIIJ + ')';
    }

    public static C322460Cdl LIZ(C322460Cdl c322460Cdl, int i, String str) {
        View view = c322460Cdl.LIZ;
        ECUrlModel eCUrlModel = c322460Cdl.LIZIZ;
        String str2 = c322460Cdl.LIZJ;
        InterfaceC331340Cs5 interfaceC331340Cs5 = c322460Cdl.LIZLLL;
        String str3 = c322460Cdl.LJFF;
        String str4 = c322460Cdl.LJI;
        boolean z = c322460Cdl.LJII;
        Float f = c322460Cdl.LJIIIIZZ;
        String str5 = c322460Cdl.LJIIIZ;
        c322460Cdl.getClass();
        return new C322460Cdl(view, eCUrlModel, str2, interfaceC331340Cs5, i, str3, str4, z, f, str5, str);
    }

    public C322460Cdl(View view, ECUrlModel eCUrlModel, String str, InterfaceC331340Cs5 interfaceC331340Cs5, int i, String str2, String str3, boolean z, Float f, String str4, String str5) {
        this.LIZ = view;
        this.LIZIZ = eCUrlModel;
        this.LIZJ = str;
        this.LIZLLL = interfaceC331340Cs5;
        this.LJ = i;
        this.LJFF = str2;
        this.LJI = str3;
        this.LJII = z;
        this.LJIIIIZZ = f;
        this.LJIIIZ = str4;
        this.LJIIJ = str5;
    }
}
