package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.sku.SkuStatusDetail;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Df2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C348730Df2 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final ECUrlModel LJ;
    public final Map<String, String> LJFF;
    public final Map<String, String> LJI;
    public boolean LJII;
    public SkuStatusDetail LJIIIIZZ;

    public final C348730Df2 LIZ() {
        C348730Df2 c348730Df2 = new C348730Df2(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI);
        c348730Df2.LJII = this.LJII;
        c348730Df2.LJIIIIZZ = this.LJIIIIZZ;
        return c348730Df2;
    }

    public final int hashCode() {
        int iHashCode;
        int i;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5 = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        int iHashCode6 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i2 = (iHashCode5 + iHashCode) * 31;
        int i3 = 1231;
        if (this.LIZLLL) {
            i = 1231;
        } else {
            i = 1237;
        }
        int i4 = (i2 + i) * 31;
        ECUrlModel eCUrlModel = this.LJ;
        if (eCUrlModel != null) {
            iHashCode2 = eCUrlModel.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i5 = (i4 + iHashCode2) * 31;
        if (!this.LJII) {
            i3 = 1237;
        }
        int i6 = (i5 + i3) * 31;
        Map<String, String> map = this.LJFF;
        if (map != null) {
            iHashCode3 = map.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i7 = (i6 + iHashCode3) * 31;
        Map<String, String> map2 = this.LJI;
        if (map2 != null) {
            iHashCode4 = map2.hashCode();
        } else {
            iHashCode4 = 0;
        }
        int i8 = (i7 + iHashCode4) * 31;
        SkuStatusDetail skuStatusDetail = this.LJIIIIZZ;
        if (skuStatusDetail != null) {
            iHashCode6 = skuStatusDetail.hashCode();
        }
        return i8 + iHashCode6;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C348730Df2.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.ec.common.impl.sku.view.SpecItemOptimizeLayout.ItemViewInfoOptimize");
        C348730Df2 c348730Df2 = (C348730Df2) obj;
        if (Intrinsics.areEqual(this.LIZ, c348730Df2.LIZ) && this.LJII == c348730Df2.LJII && Intrinsics.areEqual(this.LIZIZ, c348730Df2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c348730Df2.LIZJ) && this.LIZLLL == c348730Df2.LIZLLL && Intrinsics.areEqual(this.LJ, c348730Df2.LJ) && Intrinsics.areEqual(this.LJFF, c348730Df2.LJFF) && Intrinsics.areEqual(this.LJI, c348730Df2.LJI) && Intrinsics.areEqual(this.LJIIIIZZ, c348730Df2.LJIIIIZZ)) {
            return true;
        }
        return false;
    }

    public C348730Df2(String itemId, String text, String str, boolean z, ECUrlModel eCUrlModel, Map<String, String> map, Map<String, String> map2) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZ = itemId;
        this.LIZIZ = text;
        this.LIZJ = str;
        this.LIZLLL = z;
        this.LJ = eCUrlModel;
        this.LJFF = map;
        this.LJI = map2;
        this.LJII = true;
    }
}
