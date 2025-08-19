package X;

import com.bytedance.android.ec.model.ECUrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Df7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C348780Df7 {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final ECUrlModel LIZLLL;
    public boolean LJ;

    public final int hashCode() {
        int i;
        int iHashCode;
        int iHashCode2 = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        int i2 = 1231;
        if (this.LIZJ) {
            i = 1231;
        } else {
            i = 1237;
        }
        int i3 = (iHashCode2 + i) * 31;
        ECUrlModel eCUrlModel = this.LIZLLL;
        if (eCUrlModel != null) {
            iHashCode = eCUrlModel.hashCode();
        } else {
            iHashCode = 0;
        }
        int i4 = (i3 + iHashCode) * 31;
        if (!this.LJ) {
            i2 = 1237;
        }
        return i4 + i2;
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
        if (!Intrinsics.areEqual(C348780Df7.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.ec.common.impl.sku.view.SpecItemLayout.ItemViewInfo");
        C348780Df7 c348780Df7 = (C348780Df7) obj;
        if (Intrinsics.areEqual(this.LIZ, c348780Df7.LIZ) && this.LJ == c348780Df7.LJ && Intrinsics.areEqual(this.LIZIZ, c348780Df7.LIZIZ) && this.LIZJ == c348780Df7.LIZJ && Intrinsics.areEqual(this.LIZLLL, c348780Df7.LIZLLL)) {
            return true;
        }
        return false;
    }

    public C348780Df7(ECUrlModel eCUrlModel, boolean z, String itemId, String text) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZ = itemId;
        this.LIZIZ = text;
        this.LIZJ = z;
        this.LIZLLL = eCUrlModel;
        this.LJ = true;
    }
}
