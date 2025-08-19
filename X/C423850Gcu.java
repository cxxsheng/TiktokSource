package X;

import com.ss.android.ugc.aweme.inspire.model.MaterialDetail;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gcu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C423850Gcu {
    public final boolean LIZ;
    public final ArrayList<MaterialDetail> LIZIZ;

    public C423850Gcu() {
        this(false, 3);
    }

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C423850Gcu) {
            return CheckNpe.checkEqual(((C423850Gcu) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InspireRVAdapter$InspireRVData:%s,%s", LIZIZ());
    }

    public final int LIZJ() {
        boolean z = this.LIZ;
        return (z ? 1 : 0) + this.LIZIZ.size();
    }

    public final MaterialDetail LIZ(int i) {
        ArrayList<MaterialDetail> arrayList;
        if (this.LIZ) {
            arrayList = this.LIZIZ;
            i--;
        } else {
            arrayList = this.LIZIZ;
        }
        MaterialDetail materialDetail = arrayList.get(i);
        Intrinsics.checkNotNullExpressionValue(materialDetail, "get(...)");
        return materialDetail;
    }

    public C423850Gcu(boolean z, int i) {
        ArrayList<MaterialDetail> materials;
        z = (i & 1) != 0 ? false : z;
        if ((i & 2) != 0) {
            materials = new ArrayList<>();
        } else {
            materials = null;
        }
        Intrinsics.checkNotNullParameter(materials, "materials");
        this.LIZ = z;
        this.LIZIZ = materials;
    }
}
